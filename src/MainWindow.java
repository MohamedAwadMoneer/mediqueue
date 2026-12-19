/*
 * MediQueue - Data Structures Project
 * --------------------------------------------
 * PART 5 : Recent Calls (Stack) + Main Window      Owner: Person 5
 * File   : MainWindow.java
 *
 * The program starts with the login screen. After login the window shows
 * a side menu with ONLY the screens of the user's role:
 *   Reception : Reception, Take a ticket, Waiting hall
 *   Doctor    : Doctor's room (his/her clinic only)
 *   Patient   : My turn, Waiting hall (only the clinics where he/she has a ticket)
 *
 *   Screen          Part   Class
 *   Reception       1      ReceptionPanel
 *   Take a ticket   3      QueuePanel
 *   Doctor's room   4      DoctorPanel
 *   My turn         3      PatientPanel
 *   Waiting hall    2      HallScreenPanel
 *   (login)         1      LoginPanel
 *
 * Dark / light and Arabic / English: the switches change Theme / Lang,
 * then buildScreens() makes all the screens again. The data (Hospital)
 * is not touched, and the user stays logged in.
 *
 * Run:  cd src   then   javac *.java   then   java MainWindow
 */
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainWindow extends JFrame {

    static final int RECEPTION = 0, TICKET = 1, DOCTOR = 2, MY_TURN = 3, HALL = 4;

    Hospital hospital = new Hospital();

    // all the screens of the program (ARRAYS, same index)
    String[] names = {"Reception", "Take a ticket", "Doctor's room", "My turn", "Waiting hall"};
    int[] icons = {Icons.PERSON, Icons.TICKET, Icons.DOCTOR, Icons.CLOCK, Icons.SCREEN};
    JPanel[] screens;

    int[] visible = new int[0];            // the screens the user can open (depends on the role)
    int selected = -1;

    CardLayout rootCards;
    JPanel root;                           // "login" or "app"
    CardLayout cards;
    JPanel content;
    JPanel menu;
    JLabel userName;
    JLabel userRole;
    SideAvatar userAvatar;
    LoginPanel loginPanel;

    String role = "";
    Account staff;                         // who logged in (staff) ...
    Patient patient;                       // ... or (patient)

    public MainWindow() {
        hospital.loadSampleData();
        buildScreens();
        setSize(1240, 780);
        setMinimumSize(new Dimension(1120, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setAppIcon();
    }

    // The window icon: the same mark as the top bar, drawn at every size the frame,
    // the dock and the task switcher ask for. Each size is drawn from scratch rather
    // than scaled down, so 16 px gets the simplified pulse and stays a heartbeat.
    void setAppIcon() {
        java.util.List<Image> sizes = new java.util.ArrayList<>();
        for (int size : new int[] {16, 24, 32, 48, 64, 128, 256}) {
            java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(size, size,
                    java.awt.image.BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = img.createGraphics();
            Icons.paintMark(g2, 0, 0, size, Theme.PRIMARY, Color.WHITE);
            g2.dispose();
            sizes.add(img);
        }
        setIconImages(sizes);
    }

    // Make all the screens with the current colors and language
    void buildScreens() {
        setTitle(Lang.tr("MediQueue"));
        screens = new JPanel[] {
            new ReceptionPanel(hospital),
            new QueuePanel(hospital),
            new DoctorPanel(hospital),
            new PatientPanel(hospital),
            new HallScreenPanel(hospital)
        };
        cards = new CardLayout();
        content = new JPanel(cards);
        content.setBackground(Theme.BG);
        for (int i = 0; i < screens.length; i++) {
            content.add(screens[i], names[i]);
        }

        menu = new JPanel();
        userName = Theme.label(" ", Font.BOLD, 14, Theme.TOPBAR_TEXT);
        userRole = Theme.label(" ", Font.PLAIN, 11, Theme.TOPBAR_MUTED);
        userAvatar = new SideAvatar();
        JPanel app = new JPanel(new BorderLayout());
        app.add(topBar(), BorderLayout.PAGE_START);         // brand, the screens of the role, the session controls
        app.add(content, BorderLayout.CENTER);

        loginPanel = new LoginPanel(hospital, this);
        rootCards = new CardLayout();
        root = new JPanel(rootCards);
        root.add(loginPanel, "login");
        root.add(app, "app");
        root.applyComponentOrientation(Lang.orientation());
        setContentPane(root);
        rootCards.show(root, "login");
        root.revalidate();
        root.repaint();
    }

    // ----- dark / light and Arabic / English -----
    void switchTheme() {
        Theme.setDark(!Theme.dark);
        rebuild();
    }

    void switchLanguage() {
        Lang.arabic = !Lang.arabic;
        rebuild();
    }

    void rebuild() {
        JPanel[] oldScreens = screens;
        LoginPanel oldLogin = loginPanel;
        int wasOpen = selected;
        ((HallScreenPanel) oldScreens[HALL]).timer.stop();       // the old screens stop updating
        ((PatientPanel) oldScreens[MY_TURN]).timer.stop();

        buildScreens();
        loginPanel.copyFrom(oldLogin);
        if (staff != null) {
            loginStaff(staff);
        } else if (patient != null) {
            loginPatient(patient);
        } else {
            return;                                               // still on the login screen
        }
        // the patient who is in the doctor's room stays in the room
        ((DoctorPanel) screens[DOCTOR]).takeRoomFrom((DoctorPanel) oldScreens[DOCTOR]);
        for (int i = 0; i < visible.length; i++) {
            if (visible[i] == wasOpen) {
                open(wasOpen);
            }
        }
    }

    // ----- after login -----
    void loginStaff(Account a) {
        staff = a;
        patient = null;
        role = a.role;
        ((HallScreenPanel) screens[HALL]).setPatient(null);            // reception sees all the clinics
        if (a.role.equals("Doctor")) {
            ((DoctorPanel) screens[DOCTOR]).setDoctorClinic(hospital.clinics.search(a.clinicId));
            showApp(new int[] {DOCTOR}, Lang.tr(a.name), Lang.tr("Doctor"));     // his/her clinic only
        } else {
            showApp(new int[] {RECEPTION, TICKET, HALL}, Lang.tr(a.name), Lang.tr("Reception"));
        }
    }

    void loginPatient(Patient p) {
        patient = p;
        staff = null;
        role = "Patient";
        ((PatientPanel) screens[MY_TURN]).setPatient(p);
        ((HallScreenPanel) screens[HALL]).setPatient(p);               // only the clinics of his/her tickets
        showApp(new int[] {MY_TURN, HALL}, p.name, Lang.f("Patient  -  File {0}", p.fileNo));
    }

    void showApp(int[] screensOfRole, String name, String roleText) {
        visible = screensOfRole;
        userName.setText(name);
        userRole.setText(roleText);
        userAvatar.setName(name);
        buildMenu();
        rootCards.show(root, "app");
        open(visible[0]);
    }

    void logout() {
        DoctorPanel doctor = (DoctorPanel) screens[DOCTOR];
        if (role.equals("Doctor") && doctor.current != null) {
            JOptionPane.showMessageDialog(this, Lang.tr("Finish with the patient in the room first."));
            return;
        }
        role = "";
        staff = null;
        patient = null;
        ((HallScreenPanel) screens[HALL]).setPatient(null);
        visible = new int[0];
        loginPanel.reset();
        rootCards.show(root, "login");
    }

    // ----- the top bar: brand, the screens of this role, the session controls -----
    JPanel topBar() {
        JPanel bar = new JPanel(new BorderLayout(18, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Theme.TOPBAR_LINE);
                g.fillRect(0, getHeight() - 1, getWidth(), 1);
            }
        };
        bar.setBackground(Theme.TOPBAR);
        bar.setBorder(new EmptyBorder(0, 22, 0, 22));
        bar.setPreferredSize(new Dimension(0, 82));

        // ----- brand, at the start edge -----
        JLabel logo = new JLabel(Icons.mark(40, Theme.PRIMARY, Color.WHITE));
        logo.setPreferredSize(new Dimension(40, 40));
        JPanel brandText = new JPanel(new GridLayout(2, 1, 0, 0));
        brandText.setOpaque(false);
        brandText.add(Theme.label("MediQueue", Font.BOLD, 19, Theme.TOPBAR_TEXT));
        brandText.add(Theme.label("Queue system", Font.PLAIN, 11, Theme.TOPBAR_MUTED));
        JPanel brand = new JPanel(new FlowLayout(FlowLayout.LEADING, 11, 0));
        brand.setOpaque(false);
        brand.add(logo);
        brand.add(brandText);
        bar.add(brand, BorderLayout.LINE_START);

        // ----- the screens of this role, as tabs -----
        menu.setOpaque(false);
        bar.add(menu, BorderLayout.CENTER);

        // ----- who is logged in + the two switches + log out, at the far end -----
        JPanel who = new JPanel(new FlowLayout(FlowLayout.LEADING, 9, 0));
        who.setOpaque(false);
        JPanel whoText = new JPanel(new GridLayout(2, 1, 0, 1));
        whoText.setOpaque(false);
        whoText.add(userName);
        whoText.add(userRole);
        who.add(userAvatar);
        who.add(whoText);

        JButton themeButton = Theme.chipButton(Lang.tr(Theme.dark ? "Light" : "Dark"),
                Theme.dark ? Icons.SUN : Icons.MOON, Theme.TOPBAR_HOVER, Theme.TOPBAR_LINE, Theme.TOPBAR_TEXT);
        JButton languageButton = Theme.chipButton(Lang.otherLanguage(),
                Icons.GLOBE, Theme.TOPBAR_HOVER, Theme.TOPBAR_LINE, Theme.TOPBAR_TEXT);
        JButton logoutButton = Theme.chipButton(Lang.tr("Log out"), -1, Theme.TOPBAR, Theme.TOPBAR_LINE, Theme.TOPBAR_TEXT);

        JPanel cluster = new JPanel(new FlowLayout(FlowLayout.LEADING, 10, 0));
        cluster.setOpaque(false);
        cluster.add(who);
        cluster.add(themeButton);
        cluster.add(languageButton);
        cluster.add(logoutButton);
        bar.add(cluster, BorderLayout.LINE_END);

        logoutButton.addActionListener(e -> logout());
        themeButton.addActionListener(e -> switchTheme());
        languageButton.addActionListener(e -> switchLanguage());
        return bar;
    }

    void buildMenu() {
        menu.removeAll();
        menu.setLayout(new FlowLayout(FlowLayout.LEADING, 6, 19));
        for (int i = 0; i < visible.length; i++) {
            menu.add(new MenuItem(visible[i]));
        }
        menu.revalidate();
        menu.repaint();
    }

    // One tab of the top bar: icon + name, solid teal when it is the screen on show
    class MenuItem extends JComponent {
        int index;
        boolean hover;

        MenuItem(final int index) {
            this.index = index;
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            int tw = getFontMetrics(Theme.font(Font.BOLD, 14)).stringWidth(Lang.tr(names[index]));
            setPreferredSize(new Dimension(tw + 60, 42));
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    open(index);
                }

                @Override
                public void mouseEntered(MouseEvent e) {
                    hover = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hover = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            Theme.smooth(g2);
            int w = getWidth(), h = getHeight();
            boolean on = (index == selected);
            if (on) {
                g2.setColor(Theme.PRIMARY);
                g2.fillRoundRect(0, 0, w, h, 12, 12);
            } else if (hover) {
                g2.setColor(Theme.TOPBAR_HOVER);
                g2.fillRoundRect(0, 0, w, h, 12, 12);
            }
            new Icons(icons[index], on ? Color.WHITE : Theme.TOPBAR_MUTED, 18)
                    .paintIcon(this, g2, Theme.startX(15, 18, w), (h - 18) / 2);
            String text = Lang.tr(names[index]);
            g2.setColor(on ? Color.WHITE : Theme.TOPBAR_TEXT);
            g2.setFont(Theme.font(on ? Font.BOLD : Font.PLAIN, 14));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(text, Theme.startX(42, fm.stringWidth(text), w),
                    (h - fm.getHeight()) / 2 + fm.getAscent());
            g2.dispose();
        }
    }

    // A circle with the initials of the user who is logged in
    static class SideAvatar extends JComponent {
        String initials = "-";

        SideAvatar() {
            setPreferredSize(new Dimension(30, 30));
        }

        @Override
        public void setName(String name) {
            if (name == null || name.trim().isEmpty()) {
                initials = "-";
            } else {
                String[] parts = name.trim().split("\\s+");
                initials = parts[0].substring(0, 1).toUpperCase();
                if (parts.length > 1) {
                    initials += parts[parts.length - 1].substring(0, 1).toUpperCase();
                }
            }
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            Theme.smooth(g2);
            int d = Math.min(getWidth(), getHeight()) - 1;
            g2.setColor(Theme.PRIMARY_SOFT);
            g2.fillOval(0, 0, d, d);
            g2.setColor(Theme.PRIMARY_TEXT);
            g2.setFont(Theme.font(Font.BOLD, 11));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(initials, (d - fm.stringWidth(initials)) / 2, (d - fm.getHeight()) / 2 + fm.getAscent());
            g2.dispose();
        }
    }

    // Show screen number i and tell it to reload its data
    void open(int i) {
        selected = i;
        menu.repaint();
        cards.show(content, names[i]);
        ((Refreshable) screens[i]).refresh();
    }

    public static void main(String[] args) {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> new MainWindow().setVisible(true));
    }
}
