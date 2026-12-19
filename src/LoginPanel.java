/*
 * MediQueue - Data Structures Project
 * --------------------------------------------
 * PART 1 : Reception + Login (Linked List + Array)        Owner: Person 1
 * File   : LoginPanel.java
 *
 * The login screen. The user chooses who he/she is:
 *   Patient   -> file number + last 4 digits of the phone   (search in the PatientList)
 *   Reception -> staff ID + password                         (search in the AccountList)
 *   Doctor    -> staff ID + password                         (search in the AccountList)
 * Then the main window shows only the screens of that role.
 *
 * The role is chosen with a segmented control (three joined buttons), which is
 * still the same ButtonGroup of radio buttons: the program works exactly as before.
 *
 * At the top there are two switches: dark / light look, and Arabic / English.
 */
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class LoginPanel extends JPanel {

    Hospital hospital;
    MainWindow window;

    JTextField idField = Theme.field(14, "e.g. 100");
    Theme.HintPassword passwordField = Theme.passwordField("Last 4 digits of your phone");
    Segment patientRadio = new Segment("Patient");
    Segment receptionRadio = new Segment("Reception");
    Segment doctorRadio = new Segment("Doctor");
    JLabel idLabel = Theme.label("File number", Font.BOLD, 12, Theme.MUTED);
    JLabel status = Theme.status();

    public LoginPanel(Hospital hospital, MainWindow window) {
        this.hospital = hospital;
        this.window = window;
        setLayout(new GridLayout(1, 2));

        add(new BrandSide());

        // ----- the login card -----
        Theme.RoundPanel card = new Theme.RoundPanel(new GridBagLayout(), Theme.CARD, 22, true);
        card.setBorder(new EmptyBorder(34, 34, 30, 34));
        card.setPreferredSize(new Dimension(420, 480));

        ButtonGroup group = new ButtonGroup();
        group.add(patientRadio);
        group.add(receptionRadio);
        group.add(doctorRadio);
        patientRadio.setSelected(true);

        // three joined buttons in one soft track
        JPanel segments = new JPanel(new GridLayout(1, 3, 0, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                Theme.smooth(g2);
                g2.setColor(Theme.GRAY_SOFT);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
            }
        };
        segments.setOpaque(false);
        segments.setBorder(new EmptyBorder(4, 4, 4, 4));
        segments.add(patientRadio);
        segments.add(receptionRadio);
        segments.add(doctorRadio);
        segments.setPreferredSize(new Dimension(0, 44));

        JLabel forgot = Theme.label("Forgot your password?", Font.PLAIN, 12, Theme.MUTED);
        forgot.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        forgot.setHorizontalAlignment(SwingConstants.TRAILING);
        forgot.setBorder(new EmptyBorder(2, 0, 4, 0));

        JButton loginButton = Theme.button("Login", Theme.PRIMARY);
        loginButton.setPreferredSize(new Dimension(0, 46));

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.LINE_START;
        int y = 0;
        c.gridy = y++;
        card.add(Theme.label("Welcome back", Font.BOLD, 26, Theme.TEXT), c);
        c.gridy = y++;
        c.insets = new Insets(3, 0, 24, 0);
        card.add(Theme.label("Sign in to continue", Font.PLAIN, 13, Theme.MUTED), c);
        c.gridy = y++;
        c.insets = new Insets(0, 0, 8, 0);
        card.add(Theme.label("I am a", Font.BOLD, 12, Theme.MUTED), c);
        c.gridy = y++;
        c.insets = new Insets(0, 0, 20, 0);
        card.add(segments, c);
        c.gridy = y++;
        c.insets = new Insets(0, 0, 6, 0);
        card.add(idLabel, c);
        c.gridy = y++;
        c.insets = new Insets(0, 0, 14, 0);
        JPanel idBox = Theme.iconField(idField, Icons.PERSON);
        idBox.setPreferredSize(new Dimension(0, 46));
        card.add(idBox, c);
        c.gridy = y++;
        c.insets = new Insets(0, 0, 6, 0);
        card.add(Theme.label("Password", Font.BOLD, 12, Theme.MUTED), c);
        c.gridy = y++;
        c.insets = new Insets(0, 0, 4, 0);
        JPanel passwordBox = Theme.iconField(passwordField, Icons.LOCK);
        passwordBox.setPreferredSize(new Dimension(0, 46));
        card.add(passwordBox, c);
        c.gridy = y++;
        c.insets = new Insets(0, 0, 18, 0);
        card.add(forgot, c);
        c.gridy = y++;
        c.insets = new Insets(0, 0, 12, 0);
        card.add(loginButton, c);
        c.gridy = y++;
        c.insets = new Insets(0, 0, 0, 0);
        card.add(status, c);

        // ----- the two switches at the top: language + dark / light -----
        JButton languageButton = Theme.chipButton(Lang.otherLanguage(),
                Icons.GLOBE, Theme.CARD, Theme.BORDER, Theme.TEXT);           // "English" or the word "Arabic" in Arabic
        JButton themeButton = Theme.chipButton(Lang.tr(Theme.dark ? "Light" : "Dark"),
                Theme.dark ? Icons.SUN : Icons.MOON, Theme.CARD, Theme.BORDER, Theme.TEXT);
        JPanel switches = new JPanel(new FlowLayout(FlowLayout.TRAILING, 8, 0));
        switches.setOpaque(false);
        switches.setBorder(new EmptyBorder(22, 22, 0, 22));
        switches.add(languageButton);
        switches.add(themeButton);

        JPanel cardHolder = new JPanel(new GridBagLayout());
        cardHolder.setOpaque(false);
        cardHolder.add(card);

        // the demo logins, small, under the card - so nobody has to guess them in a demo.
        // the patient password is read from the patient herself, so the line can never go stale
        JLabel demo = Theme.label(Lang.tr("Demo logins   reception 100 / 1234   ·   doctor 201 / 1234   ·   patient 1 / ")
                + demoPatientPassword(), Font.PLAIN, 12, Theme.HINT);
        demo.setHorizontalAlignment(SwingConstants.CENTER);
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(new EmptyBorder(0, 22, 26, 22));
        footer.add(demo);

        JPanel right = new JPanel(new BorderLayout());
        right.setBackground(Theme.BG);
        right.add(switches, BorderLayout.NORTH);
        right.add(cardHolder, BorderLayout.CENTER);
        right.add(footer, BorderLayout.SOUTH);
        add(right);

        // ----- actions -----
        patientRadio.addActionListener(e -> roleChanged());
        receptionRadio.addActionListener(e -> roleChanged());
        doctorRadio.addActionListener(e -> roleChanged());
        loginButton.addActionListener(e -> login());
        passwordField.addActionListener(e -> login());
        idField.addActionListener(e -> passwordField.requestFocusInWindow());
        languageButton.addActionListener(e -> window.switchLanguage());
        themeButton.addActionListener(e -> window.switchTheme());
        forgot.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (patientRadio.isSelected()) {
                    Theme.ok(status, "Your password is the last 4 digits of your phone.");
                } else {
                    Theme.ok(status, "Please ask the hospital IT office.");
                }
            }
        });
    }

    void roleChanged() {
        boolean patient = patientRadio.isSelected();
        idLabel.setText(Lang.tr(patient ? "File number" : "Staff ID"));
        ((Theme.HintField) idField).hint = Lang.tr(patient ? "File number" : "Staff ID");
        passwordField.hint = Lang.tr(patient ? "Last 4 digits of your phone" : "Password");
        status.setText(" ");
        idField.repaint();
        passwordField.repaint();
    }

    void login() {
        int id = Theme.readInt(idField);
        String password = new String(passwordField.getPassword());

        if (id <= 0 || password.isEmpty()) {
            Theme.error(status, "Write your ID and password.");
            return;
        }

        if (patientRadio.isSelected()) {
            Patient p = hospital.patientLogin(id, password);          // search in the PatientList
            if (p == null) {
                Theme.error(status, "Wrong file number or password.");
                return;
            }
            window.loginPatient(p);
        } else {
            String role = receptionRadio.isSelected() ? "Reception" : "Doctor";
            Account a = hospital.accounts.login(id, password, role);  // search in the AccountList
            if (a == null) {
                Theme.error(status, "Wrong ID or password.");
                return;
            }
            window.loginStaff(a);
        }
        reset();
    }

    void reset() {
        idField.setText("");
        passwordField.setText("");
        status.setText(" ");
    }

    // After the language or the look changes, the new login screen keeps what was written
    void copyFrom(LoginPanel old) {
        if (old == null) {
            return;
        }
        receptionRadio.setSelected(old.receptionRadio.isSelected());
        doctorRadio.setSelected(old.doctorRadio.isSelected());
        patientRadio.setSelected(old.patientRadio.isSelected());
        roleChanged();
        idField.setText(old.idField.getText());
        passwordField.setText(new String(old.passwordField.getPassword()));
    }

    // One part of the segmented control. It is a radio button, so the ButtonGroup
    // and the code around it work exactly as before; only the painting is new.
    static class Segment extends JRadioButton {
        Segment(String text) {
            super(Lang.tr(text));
            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setRolloverEnabled(true);
            setFont(Theme.font(Font.BOLD, 13));
            setHorizontalAlignment(SwingConstants.CENTER);
            setIcon(new EmptyIcon());
            setSelectedIcon(new EmptyIcon());
            setIconTextGap(0);
            setBorder(new EmptyBorder(0, 2, 0, 2));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            Theme.smooth(g2);
            int w = getWidth() - 1;
            int h = getHeight() - 1;
            if (isSelected()) {
                g2.setColor(Theme.dark ? Theme.mix(Theme.CARD, Color.WHITE, 0.10f) : Theme.CARD);
                g2.fillRoundRect(0, 0, w, h, 10, 10);
                g2.setColor(Theme.dark ? Theme.mix(Theme.BORDER, Color.WHITE, 0.10f) : Theme.BORDER);
                g2.drawRoundRect(0, 0, w, h, 10, 10);
            } else if (getModel().isRollover()) {
                g2.setColor(Theme.mix(Theme.GRAY_SOFT, Theme.CARD, 0.55f));
                g2.fillRoundRect(0, 0, w, h, 10, 10);
            }
            g2.setColor(isSelected() ? Theme.PRIMARY_TEXT : Theme.MUTED);
            g2.setFont(getFont());
            String s = getText();
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(s, (getWidth() - fm.stringWidth(s)) / 2, (getHeight() - fm.getHeight()) / 2 + fm.getAscent());
            g2.dispose();
        }
    }

    static class EmptyIcon implements Icon {
        public int getIconWidth() {
            return 0;
        }

        public int getIconHeight() {
            return 0;
        }

        public void paintIcon(Component c, Graphics g, int x, int y) {
        }
    }

    // The other half: a deep brand panel with the logo and the name
    // The left half of the login screen: a photo of a real clinic desk, turned into the
    // brand's two teal colours, with the product name and one sentence over it.
    // If the photo file is not there the panel falls back to the plain brand colour.
    static class BrandSide extends JPanel {
        private static Image photo;
        private static boolean looked;

        BrandSide() {
            super(new BorderLayout());
            setBackground(Theme.PRIMARY_DARK);
            setBorder(new EmptyBorder(38, 42, 42, 42));

            // brand lockup, at the top
            JPanel lockup = new JPanel(new FlowLayout(FlowLayout.LEADING, 11, 0));
            lockup.setOpaque(false);
            // the same mark, reversed: white square, teal pulse, so it holds against the photo
            lockup.add(new JLabel(Icons.mark(36, Color.WHITE, Theme.PRIMARY)));
            lockup.add(Theme.label("MediQueue", Font.BOLD, 16, Color.WHITE));
            add(lockup, BorderLayout.PAGE_START);

            // the sentence that says what the product is for, at the bottom
            JPanel words = new JPanel(new GridLayout(2, 1, 0, 10));
            words.setOpaque(false);
            words.add(Theme.label("No more guessing your turn.", Font.BOLD, 30, Color.WHITE));
            words.add(Theme.label("Tickets, priority queues and a live hall screen for every clinic in the building.",
                    Font.PLAIN, 14, new Color(0xD5E9EE)));
            JPanel bottom = new JPanel(new BorderLayout());
            bottom.setOpaque(false);
            bottom.add(words, BorderLayout.PAGE_START);
            add(bottom, BorderLayout.PAGE_END);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            Theme.smooth(g2);
            Image img = photo();
            if (img == null) {                                  // no photo: the plain brand colour and two soft rings
                g2.setPaint(new GradientPaint(0, 0, Theme.PRIMARY_DARK, getWidth(), getHeight(), Theme.INK));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(new Color(255, 255, 255, 16));
                g2.fillOval(-140, -160, 420, 420);
                g2.fillOval(getWidth() - 230, getHeight() - 210, 380, 380);
                g2.dispose();
                return;
            }
            cover(g2, img, getWidth(), getHeight(), 0.62f);
            g2.setPaint(new GradientPaint(0, 0, new Color(3, 20, 26, 55), 0, getHeight(), new Color(3, 20, 26, 215)));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
        }

        // draw the photo so it fills the panel without stretching it
        static void cover(Graphics2D g2, Image img, int w, int h, float across) {
            int iw = img.getWidth(null);
            int ih = img.getHeight(null);
            if (iw <= 0 || ih <= 0) {
                return;
            }
            double scale = Math.max((double) w / iw, (double) h / ih);
            int dw = (int) Math.ceil(iw * scale);
            int dh = (int) Math.ceil(ih * scale);
            g2.drawImage(img, Math.round((w - dw) * across), (h - dh) / 2, dw, dh, null);
        }

        static Image photo() {
            if (!looked) {
                looked = true;
                java.awt.image.BufferedImage raw = readPhoto();
                if (raw != null) {
                    photo = duotone(raw);
                }
            }
            return photo;
        }

        // resources/reception.jpg next to the program, or inside the class path
        static java.awt.image.BufferedImage readPhoto() {
            try {
                java.io.File file = new java.io.File("resources/reception.jpg");
                if (!file.exists()) {
                    file = new java.io.File("src/resources/reception.jpg");
                }
                if (file.exists()) {
                    return javax.imageio.ImageIO.read(file);
                }
                java.io.InputStream in = BrandSide.class.getResourceAsStream("/resources/reception.jpg");
                return in == null ? null : javax.imageio.ImageIO.read(in);
            } catch (Exception e) {
                return null;                                   // a missing photo must never stop the program
            }
        }

        // the photo in the brand's two colours: dark teal in the shadows, pale teal in the light
        static java.awt.image.BufferedImage duotone(java.awt.image.BufferedImage raw) {
            int w = Math.min(raw.getWidth(), 880);
            int h = Math.max(1, raw.getHeight() * w / raw.getWidth());
            java.awt.image.BufferedImage small = new java.awt.image.BufferedImage(w, h,
                    java.awt.image.BufferedImage.TYPE_INT_RGB);
            Graphics2D g2 = small.createGraphics();
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g2.drawImage(raw, 0, 0, w, h, null);
            g2.dispose();

            Color shadow = new Color(0x06323E);
            Color mid = new Color(0x0E7490);
            Color light = new Color(0xC7ECF2);
            java.awt.image.BufferedImage out = new java.awt.image.BufferedImage(w, h,
                    java.awt.image.BufferedImage.TYPE_INT_RGB);
            for (int y = 0; y < h; y++) {
                for (int x = 0; x < w; x++) {
                    int rgb = small.getRGB(x, y);
                    float l = (0.299f * ((rgb >> 16) & 255) + 0.587f * ((rgb >> 8) & 255)
                            + 0.114f * (rgb & 255)) / 255f;
                    l = l * l * (3 - 2 * l);                   // a little more contrast in the middle
                    Color c = l < 0.5f ? Theme.mix(shadow, mid, l * 2f) : Theme.mix(mid, light, (l - 0.5f) * 2f);
                    out.setRGB(x, y, c.getRGB());
                }
            }
            return out;
        }
    }

    // last 4 digits of the first patient's phone - the password the demo line promises
    String demoPatientPassword() {
        Patient first = hospital.patients.search(1);
        if (first == null || first.phone.length() < 4) {
            return "----";
        }
        return first.phone.substring(first.phone.length() - 4);
    }
}
