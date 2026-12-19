/*
 * MediQueue - Data Structures Project
 * --------------------------------------------
 * PART 3 : The Clinic Queue (Queue)                Owner: Person 3
 * File   : QueuePanel.java
 *
 * The "Take a ticket" screen:
 *   - new ticket: the patient joins the right queue of the clinic (enqueue)
 *   - the printed ticket (position + expected wait)
 *   - the queue of a clinic, in the order of service (the queue comes as an ARRAY)
 *   - "Where is my turn?" by ticket number, and "Leave" the queue (delete by key)
 */
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class QueuePanel extends JPanel implements Refreshable {

    Hospital hospital;
    Clinic[] clinicArray = new Clinic[0];      // the clinics as an ARRAY, same order as the drop-downs

    JTextField fileField = Theme.field(6, "e.g. 9");
    JComboBox<String> clinicBox = Theme.combo();
    JLabel issueStatus = Theme.status();
    TicketView ticket = new TicketView();

    JComboBox<String> viewBox = Theme.combo();
    DefaultTableModel model = Theme.model("#", "Ticket", "Patient", "Queue");
    JTable table = Theme.table(model);

    JTextField ticketField = Theme.field(7, "Ticket #");
    JLabel turnStatus = Theme.status();

    public QueuePanel(Hospital hospital) {
        this.hospital = hospital;
        setLayout(new BorderLayout());
        setBackground(Theme.BG);
        setBorder(new EmptyBorder(26, 26, 22, 26));

        add(Theme.pageHeader("Take a ticket",
                "Priority patients (65+, pregnant, disabled) go first. Then first come, first served."),
                BorderLayout.NORTH);

        // ----- left: new ticket + the printed ticket -----
        Theme.RoundPanel issueCard = Theme.card("New ticket");
        JPanel fields = new JPanel(new GridBagLayout());
        fields.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.LINE_START;
        c.gridy = 0;
        c.gridx = 0;
        c.weightx = 0.35;
        c.insets = new Insets(0, 0, 6, 12);
        fields.add(Theme.label("File number", Font.BOLD, 13, Theme.MUTED), c);
        c.gridx = 1;
        c.weightx = 0.65;
        c.insets = new Insets(0, 0, 6, 0);
        fields.add(Theme.label("Clinic", Font.BOLD, 13, Theme.MUTED), c);
        c.gridy = 1;
        c.gridx = 0;
        c.insets = new Insets(0, 0, 0, 12);
        fileField.setPreferredSize(new Dimension(100, 44));
        fields.add(fileField, c);
        c.gridx = 1;
        c.insets = new Insets(0, 0, 0, 0);
        clinicBox.setPreferredSize(new Dimension(180, 44));
        fields.add(clinicBox, c);
        issueCard.add(fields, BorderLayout.CENTER);

        JButton issueButton = Theme.button("Get ticket", Theme.PRIMARY);
        JPanel issueBottom = new JPanel(new GridLayout(2, 1, 0, 10));
        issueBottom.setOpaque(false);
        issueBottom.add(issueButton);
        issueBottom.add(issueStatus);
        issueCard.add(issueBottom, BorderLayout.SOUTH);

        // ----- the queue of the clinic, full width under the band -----
        Theme.RoundPanel queueCard = Theme.card(null);
        JPanel queueTop = new JPanel(new BorderLayout());
        queueTop.setOpaque(false);
        queueTop.add(Theme.label("Queue", Font.BOLD, 17, Theme.TEXT), BorderLayout.LINE_START);
        viewBox.setPreferredSize(new Dimension(230, 44));
        queueTop.add(viewBox, BorderLayout.LINE_END);
        queueCard.add(queueTop, BorderLayout.NORTH);
        queueCard.add(Theme.scroll(table, "Nobody is waiting in this clinic yet."), BorderLayout.CENTER);
        table.getColumnModel().getColumn(0).setMaxWidth(56);
        table.getColumnModel().getColumn(1).setMaxWidth(110);
        table.getColumnModel().getColumn(3).setPreferredWidth(220);
        Theme.pillColumn(table, 3);

        // ----- the band across the top: new ticket, the printed ticket, "where is my turn?" -----
        Theme.RoundPanel turnCard = Theme.card("Where is my turn?");
        JButton checkButton = Theme.button("Check", Theme.PRIMARY);
        JButton leaveButton = Theme.outlineButton("Leave queue", Theme.AMBER);
        ticketField.setPreferredSize(new Dimension(130, 46));
        JPanel turnRow = Theme.row(ticketField, checkButton, leaveButton);
        ((FlowLayout) turnRow.getLayout()).setHgap(10);
        JPanel turnBody = new JPanel(new GridBagLayout());
        turnBody.setOpaque(false);
        GridBagConstraints tg = new GridBagConstraints();
        tg.gridx = 0;
        tg.gridy = 0;
        tg.weightx = 1;
        tg.fill = GridBagConstraints.HORIZONTAL;
        tg.anchor = GridBagConstraints.LINE_START;
        turnBody.add(turnRow, tg);
        tg.gridy = 1;
        tg.insets = new Insets(10, 0, 0, 0);
        turnBody.add(turnStatus, tg);
        tg.gridy = 2;
        tg.weighty = 1;
        tg.fill = GridBagConstraints.BOTH;
        turnBody.add(Box.createVerticalGlue(), tg);
        turnCard.add(turnBody, BorderLayout.CENTER);

        JPanel band = new JPanel(new GridBagLayout());
        band.setOpaque(false);
        issueCard.setPreferredSize(new Dimension(350, 0));
        issueCard.setMinimumSize(new Dimension(320, 200));
        ticket.setMinimumSize(new Dimension(330, 220));
        turnCard.setMinimumSize(new Dimension(300, 190));
        GridBagConstraints bg = new GridBagConstraints();
        bg.fill = GridBagConstraints.BOTH;
        bg.weighty = 1;
        bg.insets = new Insets(0, 0, 0, 18);
        band.add(issueCard, bg);
        band.add(ticket, bg);
        bg.weightx = 1;
        bg.insets = new Insets(0, 0, 0, 0);
        band.add(turnCard, bg);

        JPanel center = new JPanel(new BorderLayout(0, 18));
        center.setOpaque(false);
        center.add(band, BorderLayout.NORTH);
        center.add(queueCard, BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        issueButton.addActionListener(e -> issueTicket());
        fileField.addActionListener(e -> issueTicket());
        checkButton.addActionListener(e -> whereIsMyTurn());
        ticketField.addActionListener(e -> whereIsMyTurn());
        leaveButton.addActionListener(e -> leaveQueue());
        viewBox.addActionListener(e -> fillTable());
    }

    Clinic selected(JComboBox<String> box) {
        int i = box.getSelectedIndex();
        return (i >= 0 && i < clinicArray.length) ? clinicArray[i] : null;
    }

    void issueTicket() {
        Patient p = hospital.patients.search(Theme.readInt(fileField));
        Clinic c = selected(clinicBox);
        if (p == null) {
            Theme.error(issueStatus, "No patient with this file number.");
            return;
        }
        if (c == null) {
            Theme.error(issueStatus, "Choose a clinic.");
            return;
        }
        if (c.nowPatient == p) {                       // already called: he/she is in the doctor's room
            Theme.error(issueStatus, Lang.f("{0} already has ticket #{1} here.", p.name, c.nowCalling));
            return;
        }
        QueueNode old = c.findByFile(p.fileNo);
        if (old != null) {
            Theme.error(issueStatus, Lang.f("{0} already has ticket #{1} here.", p.name, old.ticketNo));
            return;
        }

        QueueNode node = c.join(p);                    // enqueue in the right queue
        int position = c.positionOf(node.ticketNo);
        ticket.show(node.ticketNo, p.name, c.name,
                node.priority ? "Priority" : "Normal",
                String.valueOf(position),
                position == 1 ? Lang.tr("You are next") : Lang.f("~{0} min", c.expectedWaitOf(node.ticketNo)));
        Theme.ok(issueStatus, Lang.f("Ticket #{0} is ready.", node.ticketNo));
        fileField.setText("");

        viewBox.setSelectedIndex(clinicBox.getSelectedIndex());
        fillTable();
    }

    void whereIsMyTurn() {
        int t = Theme.readInt(ticketField);
        Clinic c = (t > 0) ? hospital.clinicOfTicket(t) : null;
        int position = (c == null) ? -1 : c.positionOf(t);

        if (c != null && c.nowCalling == t) {
            Theme.ok(turnStatus, "Your number is being called NOW.");
        } else if (position == -1) {
            Theme.error(turnStatus, "This ticket is not waiting.");
        } else if (position == 1) {
            Theme.ok(turnStatus, Lang.f("You are next in {0}.", Lang.tr(c.name)));
        } else {
            Theme.ok(turnStatus, Lang.f("{0} before you - about {1} min.", position - 1, c.expectedWaitOf(t)));
        }
    }

    void leaveQueue() {
        int t = Theme.readInt(ticketField);
        QueueNode removed = (t > 0) ? hospital.leaveQueue(t) : null;   // delete by key
        if (removed == null) {
            Theme.error(turnStatus, "This ticket is not waiting.");
            return;
        }
        Theme.ok(turnStatus, Lang.f("{0} left the queue.", removed.patient.name));
        fillTable();
    }

    // Fill the table from the clinic's waiting list ARRAY (priority first, then normal)
    void fillTable() {
        Clinic c = selected(viewBox);
        model.setRowCount(0);
        if (c == null) {
            return;
        }
        QueueNode[] list = c.waitingList();
        for (int i = 0; i < list.length; i++) {
            QueueNode n = list[i];
            String type = n.priority ? "Priority" : "Normal";
            if (n.missed > 0) {
                type = type + " (2nd chance)";
            }
            model.addRow(new Object[] {i + 1, Lang.hash() + n.ticketNo, n.patient.name, type});
        }
    }

    // Fill the two drop-downs from the clinics ARRAY, keeping what was selected
    @Override
    public void refresh() {
        Clinic issueSel = selected(clinicBox);
        Clinic viewSel = selected(viewBox);

        clinicArray = hospital.clinics.toArray();
        clinicBox.removeAllItems();
        viewBox.removeAllItems();
        for (int i = 0; i < clinicArray.length; i++) {
            clinicBox.addItem(clinicArray[i].name);
            viewBox.addItem(clinicArray[i].name);
            if (clinicArray[i] == issueSel) {
                clinicBox.setSelectedIndex(i);
            }
            if (clinicArray[i] == viewSel) {
                viewBox.setSelectedIndex(i);
            }
        }
        fillTable();
    }

    // ------------------------------------------------------------------
    // The printed ticket, drawn like a real paper ticket
    // ------------------------------------------------------------------
    // ------------------------------------------------------------------
    // The printed ticket: a paper ticket with a colored band on top, the
    // number, and the position / expected wait under a perforation line.
    // ------------------------------------------------------------------
    static class TicketView extends JComponent {
        boolean empty = true;
        String number, name, clinic, type, position, wait;

        TicketView() {
            setPreferredSize(new Dimension(370, 248));
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 248));
        }

        void show(int ticketNo, String name, String clinic, String type, String position, String wait) {
            this.empty = false;
            this.number = Lang.hash() + ticketNo;
            this.name = name;
            this.clinic = Lang.tr(clinic);
            this.type = type;
            this.position = position;
            this.wait = wait;
            repaint();
        }

        // write 's' starting 'x' pixels from the start (from the right side in Arabic)
        void text(Graphics2D g2, String s, int x, int y) {
            g2.drawString(s, Theme.startX(x, g2.getFontMetrics().stringWidth(s), getWidth()), y);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            Theme.smooth(g2);
            int m = 4;
            int w = getWidth() - 2 * m;
            int h = getHeight() - 2 * m - 2;

            for (int i = 3; i >= 0; i--) {                      // soft shadow
                g2.setColor(Theme.dark ? new Color(0, 0, 0, 26 - i * 6) : new Color(15, 23, 42, 8 - i * 2));
                g2.fillRoundRect(m - i, m - i + 3, w + 2 * i, h + 2 * i, 18 + 2 * i, 18 + 2 * i);
            }
            g2.setColor(Theme.CARD);
            g2.fillRoundRect(m, m, w, h, 18, 18);

            if (empty) {
                g2.setColor(Theme.dark ? Theme.BORDER : new Color(0xD8E0E8));
                g2.setStroke(new BasicStroke(1.4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 1,
                        new float[] {6, 6}, 0));
                g2.drawRoundRect(m + 1, m + 1, w - 2, h - 2, 18, 18);
                g2.setColor(Theme.MUTED);
                g2.setFont(Theme.font(Font.PLAIN, 14));
                String s = Lang.tr("No ticket yet");
                int sw = g2.getFontMetrics().stringWidth(s);
                g2.drawString(s, m + (w - sw) / 2, m + h / 2 + 5);
                g2.dispose();
                return;
            }

            // colored band on top, cut to the rounded corners
            Shape old = g2.getClip();
            g2.clip(new java.awt.geom.RoundRectangle2D.Double(m, m, w, h, 18, 18));
            g2.setPaint(new GradientPaint(m, m, Theme.PRIMARY, m + w, m + 46, Theme.PRIMARY_DARK));
            g2.fillRect(m, m, w, 46);
            g2.setClip(old);

            g2.setColor(Color.WHITE);
            g2.setFont(Theme.font(Font.BOLD, 11));
            text(g2, Lang.tr("YOUR TICKET"), m + 22, m + 29);
            g2.setFont(Theme.font(Font.PLAIN, 12));
            int cw = g2.getFontMetrics().stringWidth(clinic);
            text(g2, clinic, m + w - 22 - cw, m + 29);

            // number + name
            g2.setColor(Theme.TEXT);
            g2.setFont(Theme.font(Font.BOLD, 40));
            text(g2, number, m + 20, m + 106);
            g2.setColor(Theme.MUTED);
            g2.setFont(Theme.font(Font.BOLD, 14));
            text(g2, name, m + 22, m + 130);

            // type pill on the other side
            Color[] pc = Theme.pillColors(type);                // color from the English word
            String typeText = Lang.tr(type);
            g2.setFont(Theme.font(Font.BOLD, 11));
            int pw = g2.getFontMetrics().stringWidth(typeText) + 22;
            g2.setColor(pc[0]);
            g2.fillRoundRect(Theme.startX(m + w - 22 - pw, pw, getWidth()), m + 76, pw, 24, 24, 24);
            g2.setColor(pc[1]);
            text(g2, typeText, m + w - 22 - pw + 11, m + 92);

            // perforation: dashed line + two half circles cut out
            int y = m + 152;
            g2.setColor(Theme.BG);
            g2.fillOval(m - 9, y - 9, 18, 18);
            g2.fillOval(m + w - 9, y - 9, 18, 18);
            g2.setColor(Theme.dark ? Theme.BORDER : new Color(0xD8E0E8));
            g2.setStroke(new BasicStroke(1.4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 1, new float[] {5, 5}, 0));
            g2.drawLine(m + 18, y, m + w - 18, y);

            // position + wait
            g2.setColor(Theme.MUTED);
            g2.setFont(Theme.font(Font.BOLD, 10));
            text(g2, Lang.tr("POSITION"), m + 22, y + 28);
            text(g2, Lang.tr("EXPECTED WAIT"), m + w / 2, y + 28);
            g2.setColor(Theme.TEXT);
            g2.setFont(Theme.font(Font.BOLD, 20));
            text(g2, position, m + 22, y + 56);
            text(g2, wait, m + w / 2, y + 56);
            g2.dispose();
        }
    }
}
