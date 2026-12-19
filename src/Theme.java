/*
 * MediQueue - Data Structures Project
 * --------------------------------------------
 * PART 5 : Recent Calls (Stack) + Main Window      Owner: Person 5
 * File   : Theme.java
 *
 * The design of the program in one place: colors, fonts, and ready-made
 * components (rounded cards, buttons, text fields, drop-downs, tables, pills).
 * Every screen uses these helpers, so all screens look the same.
 *
 * The look is a calm clinical one: a white surface, a soft grey page, one
 * teal-blue brand color (#0E7490) and a small set of status colors
 * (amber = now serving / priority, green = done, red = error, blue = information).
 *
 * Two looks: light and dark. setDark(true/false) changes all the colors,
 * then the main window builds the screens again with the new colors.
 * Every text that goes through these helpers is translated with Lang.tr().
 */
import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Theme {

    static boolean dark = false;

    // ----- colors (filled by setDark) -----
    static Color SIDEBAR, SIDEBAR_ITEM, SIDEBAR_HOVER, SIDEBAR_TEXT, SIDEBAR_LINE;
    static Color TOPBAR, TOPBAR_TEXT, TOPBAR_MUTED, TOPBAR_HOVER, TOPBAR_LINE;
    static Color PRIMARY, PRIMARY_DARK, PRIMARY_SOFT, PRIMARY_TEXT, BRAND;
    static Color BLUE, BLUE_SOFT, BLUE_TEXT, LINK;
    static Color AMBER, AMBER_SOFT, PURPLE, PURPLE_SOFT, RED, RED_SOFT;
    static Color GRAY_SOFT, GRAY_TEXT;
    static Color BG, CARD, HEADER_BG, BORDER, GRID, ROW_HOVER;
    static Color TEXT, MUTED, HINT, CONTROL_LINE, DISABLED;
    static Color OK_TEXT, ERR_TEXT;

    // the brand colors, the same in both looks
    static final Color TEAL = new Color(0x0E7490);         // primary
    static final Color TEAL_DEEP = new Color(0x155E75);    // primary, darker (hover)
    static final Color TEAL_TINT = new Color(0xE0F2F5);    // primary, very light
    static final Color INK = new Color(0x0F172A);
    static final Color BODY = new Color(0x334155);
    static final Color MUTED_GREY = new Color(0x64748B);
    static final Color LINE = new Color(0xE2E8F0);
    static final Color PAPER = new Color(0xF6F7F9);
    static final Color NOW_AMBER = new Color(0xF59E0B);    // the number being called
    static final Color AMBER_TINT = new Color(0xFFF7E6);
    static final Color GREEN = new Color(0x16A34A);
    static final Color ORANGE = new Color(0xD97706);
    static final Color CRIMSON = new Color(0xDC2626);
    static final Color INFO_BLUE = new Color(0x2563EB);

    static {
        setDark(false);
    }

    static void setDark(boolean on) {
        dark = on;
        PRIMARY = TEAL;
        PRIMARY_DARK = TEAL_DEEP;
        PRIMARY_SOFT = TEAL_TINT;
        BRAND = TEAL;
        if (!on) {                                         // ----- light -----
            SIDEBAR = Color.WHITE;
            SIDEBAR_ITEM = TEAL_TINT;
            SIDEBAR_HOVER = new Color(0xF1F5F9);
            SIDEBAR_TEXT = BODY;
            SIDEBAR_LINE = LINE;
            TOPBAR = INK;
            TOPBAR_TEXT = Color.WHITE;
            TOPBAR_MUTED = new Color(0x94A3B8);
            TOPBAR_HOVER = new Color(0x1E293B);
            TOPBAR_LINE = new Color(0x1E293B);
            PRIMARY_TEXT = TEAL_DEEP;
            BLUE = INFO_BLUE;
            BLUE_SOFT = new Color(0xEFF6FF);
            BLUE_TEXT = new Color(0x1D4ED8);
            LINK = INFO_BLUE;
            AMBER = ORANGE;
            AMBER_SOFT = AMBER_TINT;
            PURPLE = new Color(0x1D4ED8);                  // "pregnant / disabled" pill
            PURPLE_SOFT = new Color(0xEFF6FF);
            RED = CRIMSON;
            RED_SOFT = new Color(0xFEF2F2);
            GRAY_SOFT = new Color(0xF1F5F9);
            GRAY_TEXT = new Color(0x475569);
            BG = PAPER;
            CARD = Color.WHITE;
            HEADER_BG = new Color(0xF8FAFC);
            BORDER = LINE;
            GRID = new Color(0xEEF2F6);
            ROW_HOVER = new Color(0xF8FAFC);
            TEXT = INK;
            MUTED = MUTED_GREY;
            HINT = new Color(0x94A3B8);
            CONTROL_LINE = new Color(0xCBD5E1);
            DISABLED = new Color(0xCBD5E1);
            OK_TEXT = new Color(0x15803D);
            ERR_TEXT = new Color(0xB91C1C);
        } else {                                           // ----- dark -----
            SIDEBAR = new Color(0x070D17);
            SIDEBAR_ITEM = new Color(0x0E3440);
            SIDEBAR_HOVER = new Color(0x101D2C);
            SIDEBAR_TEXT = new Color(0x9FB0C4);
            SIDEBAR_LINE = new Color(0x1B2A3D);
            TOPBAR = new Color(0x060C15);
            TOPBAR_TEXT = new Color(0xE6EDF6);
            TOPBAR_MUTED = new Color(0x94A3B8);
            TOPBAR_HOVER = new Color(0x16233A);
            TOPBAR_LINE = new Color(0x1F2E45);
            PRIMARY_TEXT = new Color(0x67E8F9);
            BLUE = new Color(0x3B82F6);
            BLUE_SOFT = new Color(0x14243D);
            BLUE_TEXT = new Color(0x93C5FD);
            LINK = new Color(0x60A5FA);
            AMBER = new Color(0xFBBF24);
            AMBER_SOFT = new Color(0x39290A);
            PURPLE = new Color(0x93C5FD);
            PURPLE_SOFT = new Color(0x14243D);
            RED = new Color(0xF87171);
            RED_SOFT = new Color(0x3B1517);
            GRAY_SOFT = new Color(0x1B2839);
            GRAY_TEXT = new Color(0xCBD5E1);
            BG = new Color(0x0B1220);
            CARD = new Color(0x111C2E);
            HEADER_BG = new Color(0x16233A);
            BORDER = new Color(0x1F2E45);
            GRID = new Color(0x1B2839);
            ROW_HOVER = new Color(0x16233A);
            TEXT = new Color(0xE6EDF6);
            MUTED = new Color(0x94A3B8);
            HINT = new Color(0x64748B);
            CONTROL_LINE = new Color(0x334155);
            DISABLED = new Color(0x263449);
            OK_TEXT = new Color(0x4ADE80);
            ERR_TEXT = new Color(0xF87171);
        }
        // drop-downs that are switched off keep the card color with grey text
        UIManager.put("ComboBox.disabledBackground", CARD);
        UIManager.put("ComboBox.disabledForeground", HINT);
        UIManager.put("ComboBox.selectionBackground", PRIMARY_SOFT);
        UIManager.put("ComboBox.selectionForeground", TEXT);
        // the small message window (for example when logging out)
        UIManager.put("OptionPane.background", CARD);
        UIManager.put("Panel.background", CARD);
        UIManager.put("OptionPane.messageForeground", TEXT);
        UIManager.put("OptionPane.messageFont", font(Font.PLAIN, 14));
        UIManager.put("Button.font", font(Font.PLAIN, 13));
        UIManager.put("ToolTip.background", dark ? new Color(0x1B2839) : INK);
        UIManager.put("ToolTip.foreground", Color.WHITE);
        UIManager.put("ToolTip.font", font(Font.PLAIN, 12));
    }

    // ----- fonts -----
    // The first family that this computer really has. "Noto Sans" and
    // "Noto Sans Arabic" are the ones we design on; Segoe UI is the Windows
    // favourite; the last name always exists.
    static String family(String... names) {
        java.util.List<String> have = java.util.Arrays.asList(
                GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames());
        for (String n : names) {
            if (have.contains(n)) {
                return n;
            }
        }
        return Font.DIALOG;
    }

    static final String FAMILY_LATIN = family("Noto Sans", "Segoe UI", "Inter", "DejaVu Sans", "Dialog");
    // Arabic screens also show Latin names, digits and symbols (#, ~, +, parentheses),
    // so the Arabic font must cover everything: Segoe UI / Tahoma on Windows,
    // DejaVu Sans on Linux. (Noto Sans Arabic has no Latin letters and no punctuation.)
    static final String FAMILY_ARABIC = family("Segoe UI", "Tahoma", "DejaVu Sans", "Dialog");

    static String family() {
        return Lang.arabic ? FAMILY_ARABIC : FAMILY_LATIN;
    }

    static Font font(int style, int size) {
        return new Font(family(), style, size);
    }

    // true when the text has at least one Arabic letter
    static boolean hasArabic(String text) {
        if (text == null) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            Character.UnicodeBlock b = Character.UnicodeBlock.of(text.charAt(i));
            if (b == Character.UnicodeBlock.ARABIC || b == Character.UnicodeBlock.ARABIC_PRESENTATION_FORMS_A
                    || b == Character.UnicodeBlock.ARABIC_PRESENTATION_FORMS_B) {
                return true;
            }
        }
        return false;
    }

    // the font for one piece of text: Arabic text gets the Arabic family even in the English look
    static Font fontFor(String text, int style, int size) {
        if (!Lang.arabic && hasArabic(text)) {
            return new Font(FAMILY_ARABIC, style, size);
        }
        return font(style, size);
    }

    static void smooth(Graphics2D g2) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
    }

    // x position of a text of width 'w' that starts 'x' pixels from the start of a box of width 'total'
    // (left-to-right in English, right-to-left in Arabic)
    static int startX(int x, int w, int total) {
        return Lang.arabic ? total - x - w : x;
    }

    // ----- labels -----
    static JLabel label(String text, int style, int size, Color color) {
        JLabel l = new JLabel(Lang.tr(text));
        l.setFont(font(style, size));
        l.setForeground(color);
        return l;
    }

    // Page title + one line under it, with a short brand bar in front of the title
    static JPanel pageHeader(String title, String subtitle) {
        return pageHeader(label(title, Font.BOLD, 29, TEXT), label(subtitle, Font.PLAIN, 14, MUTED));
    }

    // the same header, for a screen that writes its own title (it changes while the program runs)
    static JPanel pageHeader(JLabel title, JLabel subtitle) {
        JPanel text = new JPanel(new GridLayout(2, 1, 0, 5));
        text.setOpaque(false);
        text.add(title);
        text.add(subtitle);

        JPanel bar = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                smooth(g2);
                g2.setColor(PRIMARY);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 4, 4);
                g2.dispose();
            }
        };
        bar.setOpaque(false);
        bar.setPreferredSize(new Dimension(5, 56));

        JPanel p = new JPanel(new BorderLayout(16, 0));
        p.setOpaque(false);
        p.setBorder(new EmptyBorder(4, 2, 20, 2));
        p.add(bar, BorderLayout.LINE_START);
        p.add(text, BorderLayout.CENTER);
        return p;
    }

    // ----- rounded panel (with an optional soft shadow and a hair line) -----
    static class RoundPanel extends JPanel {
        Color fill;
        int radius;
        boolean shadow;
        boolean outline = true;
        Color line;                    // null = the border color of the look

        RoundPanel(LayoutManager layout, Color fill, int radius, boolean shadow) {
            super(layout);
            this.fill = fill;
            this.radius = radius;
            this.shadow = shadow;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            smooth(g2);
            int m = shadow ? 4 : 0;
            int w = getWidth() - 2 * m;
            int h = getHeight() - 2 * m - (shadow ? 2 : 0);
            if (shadow) {
                for (int i = 3; i >= 0; i--) {
                    g2.setColor(dark ? new Color(0, 0, 0, 26 - i * 6) : new Color(15, 23, 42, 8 - i * 2));
                    g2.fillRoundRect(m - i, m - i + 3, w + 2 * i, h + 2 * i, radius + 2 * i, radius + 2 * i);
                }
            }
            g2.setColor(fill);
            g2.fillRoundRect(m, m, w, h, radius, radius);
            if (outline) {                                    // a 1px hair line makes a white card stand out
                g2.setColor(line != null ? line : (dark ? BORDER : new Color(0xE9EDF2)));
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(m, m, w - 1, h - 1, radius, radius);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // A card with a title. Put the content in BorderLayout.CENTER / SOUTH.
    static RoundPanel card(String title) {
        RoundPanel p = new RoundPanel(new BorderLayout(0, 14), CARD, 18, true);
        p.setBorder(new EmptyBorder(18, 20, 20, 20));
        if (title != null) {
            JPanel head = new JPanel(new BorderLayout());
            head.setOpaque(false);
            head.add(label(title, Font.BOLD, 15, TEXT), BorderLayout.LINE_START);
            p.add(head, BorderLayout.NORTH);
        }
        return p;
    }

    // a thin line to separate two parts of a card
    static JComponent divider() {
        JPanel line = new JPanel();
        line.setBackground(dark ? BORDER : new Color(0xEDF1F5));
        line.setPreferredSize(new Dimension(0, 1));
        return line;
    }

    // ----- buttons -----
    static JButton button(String text, Color color) {
        return new RoundButton(Lang.tr(text), color, false);
    }

    // a button with a colored border and colored text
    static JButton outlineButton(String text, Color color) {
        return new RoundButton(Lang.tr(text), color, true);
    }

    static class RoundButton extends JButton {
        Color color;
        boolean outline;

        RoundButton(String text, Color color, boolean outline) {
            super(text);
            this.color = color;
            this.outline = outline;
            setForeground(outline ? color : Color.WHITE);
            setFont(font(Font.BOLD, 14));
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setOpaque(false);
            setBorder(new EmptyBorder(12, 20, 12, 20));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            smooth(g2);
            Color c = color;
            boolean over = isEnabled() && getModel().isRollover();
            if (!isEnabled()) {
                c = DISABLED;
            } else if (getModel().isPressed()) {
                c = mix(color, Color.BLACK, 0.22f);
            } else if (over) {
                c = mix(color, Color.BLACK, 0.12f);
            }
            if (outline) {
                g2.setColor(over ? mix(color, CARD, 0.90f) : CARD);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                g2.setColor(c);
                g2.setStroke(new BasicStroke(1.3f));
                g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 12, 12);
                setForeground(isEnabled() ? c : DISABLED);
            } else {
                g2.setColor(c);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // A small rounded button with an icon (dark / light and language switches)
    static JButton chipButton(String text, int iconType, Color fill, Color line, Color textColor) {
        final Color f = fill, l = line;
        JButton b = new JButton(text, iconType < 0 ? null : new Icons(iconType, textColor, 15)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                smooth(g2);
                g2.setColor(getModel().isRollover() ? mix(f, PRIMARY, 0.10f) : f);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                if (l != null) {
                    g2.setColor(getModel().isRollover() ? mix(l, PRIMARY, 0.55f) : l);
                    g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                }
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setFont(fontFor(text, Font.BOLD, 12));
        b.setForeground(textColor);
        b.setIconTextGap(7);
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setOpaque(false);
        b.setBorder(new EmptyBorder(8, 11, 8, 11));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    static Color mix(Color a, Color b, float t) {
        return new Color(
                (int) (a.getRed() + (b.getRed() - a.getRed()) * t),
                (int) (a.getGreen() + (b.getGreen() - a.getGreen()) * t),
                (int) (a.getBlue() + (b.getBlue() - a.getBlue()) * t));
    }

    // ----- rounded border that turns teal when the field is focused -----
    static class RoundBorder extends AbstractBorder {
        Color color;
        int radius;
        Insets insets;

        RoundBorder(Color color, int radius, Insets insets) {
            this.color = color;
            this.radius = radius;
            this.insets = insets;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g.create();
            smooth(g2);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(color == PRIMARY ? 1.6f : 1.1f));
            g2.drawRoundRect(x + 1, y + 1, w - 3, h - 3, radius, radius);
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return insets;
        }
    }

    static void focusColor(final JComponent c, final RoundBorder border) {
        c.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                border.color = PRIMARY;
                c.repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                border.color = BORDER;
                c.repaint();
            }
        });
    }

    // draw the grey hint inside an empty field (on the right side in Arabic)
    static void paintHint(JTextField f, String hint, Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        smooth(g2);
        g2.setColor(HINT);
        g2.setFont(f.getFont());
        Insets in = f.getInsets();
        FontMetrics fm = g2.getFontMetrics();
        int x = f.getComponentOrientation().isLeftToRight() ? in.left
                : f.getWidth() - in.right - fm.stringWidth(hint);
        g2.drawString(hint, x, (f.getHeight() - fm.getHeight()) / 2 + fm.getAscent());
        g2.dispose();
    }

    // colors of a text field / text area
    static void fieldColors(javax.swing.text.JTextComponent f) {
        f.setFont(font(Font.PLAIN, 14));
        f.setBackground(CARD);
        f.setForeground(TEXT);
        f.setCaretColor(PRIMARY_TEXT);
        f.setSelectionColor(PRIMARY_SOFT);
        f.setSelectedTextColor(dark ? TEXT : INK);
        f.setDisabledTextColor(HINT);
    }

    // A text field with a grey hint inside when it is empty
    static class HintField extends JTextField {
        String hint;

        HintField(int columns, String hint) {
            super(columns);
            this.hint = hint;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (getText().isEmpty() && hint != null) {
                paintHint(this, hint, g);
            }
        }
    }

    static JTextField field(int columns) {
        return field(columns, null);
    }

    static JTextField field(int columns, String hint) {
        HintField f = new HintField(columns, Lang.tr(hint));
        fieldColors(f);
        RoundBorder border = new RoundBorder(BORDER, 12, new Insets(10, 12, 10, 12));
        f.setBorder(border);
        focusColor(f, border);
        return f;
    }

    // ----- drop-down list -----
    static <T> JComboBox<T> combo() {
        JComboBox<T> c = new JComboBox<T>();
        c.setFont(font(Font.PLAIN, 14));
        c.setBackground(CARD);
        c.setForeground(TEXT);
        c.setBorder(new RoundBorder(BORDER, 12, Lang.arabic ? new Insets(6, 4, 6, 10) : new Insets(6, 10, 6, 4)));
        c.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton b = new JButton(new ChevronIcon());
                b.setBorder(new EmptyBorder(0, 6, 0, 8));
                b.setContentAreaFilled(false);
                b.setFocusPainted(false);
                b.setOpaque(false);
                return b;
            }

            @Override
            public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
                g.setColor(CARD);
                g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
            }

            @Override
            public void paintCurrentValue(Graphics g, Rectangle bounds, boolean hasFocus) {
                Object value = comboBox.getSelectedItem();
                String text = value == null ? "" : Lang.tr(value.toString());
                Insets in = comboBox.getInsets();
                Graphics2D g2 = (Graphics2D) g.create();
                smooth(g2);
                g2.setFont(fontFor(text, Font.PLAIN, 14));
                g2.setColor(comboBox.isEnabled() ? TEXT : MUTED);
                FontMetrics fm = g2.getFontMetrics();
                int x = comboBox.getComponentOrientation().isLeftToRight()
                        ? bounds.x + in.left
                        : bounds.x + bounds.width - in.right - fm.stringWidth(text);
                g2.drawString(text, x, bounds.y + (bounds.height - fm.getHeight()) / 2 + fm.getAscent());
                g2.dispose();
            }
        });
        c.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean selected, boolean focus) {
                JLabel l = (JLabel) super.getListCellRendererComponent(list, value, index, selected, focus);
                l.setText(value == null ? "" : Lang.tr(value.toString()));   // clinic names in Arabic too
                l.setComponentOrientation(list.getComponentOrientation());
                l.setBorder(new EmptyBorder(7, 9, 7, 9));
                l.setFont(font(Font.PLAIN, 14));
                if (selected && index >= 0) {
                    l.setBackground(PRIMARY_SOFT);
                    l.setForeground(TEXT);
                }
                return l;
            }
        });
        c.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return c;
    }

    static class ChevronIcon implements Icon {
        public int getIconWidth() {
            return 12;
        }

        public int getIconHeight() {
            return 8;
        }

        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            smooth(g2);
            g2.setColor(MUTED);
            g2.setStroke(new BasicStroke(1.7f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.drawLine(x + 2, y + 2, x + 6, y + 6);
            g2.drawLine(x + 6, y + 6, x + 10, y + 2);
            g2.dispose();
        }
    }

    // ----- password field with a grey hint inside when it is empty -----
    static class HintPassword extends JPasswordField {
        String hint;

        HintPassword(int columns, String hint) {
            super(columns);
            this.hint = hint;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (getPassword().length == 0 && hint != null) {
                paintHint(this, hint, g);
            }
        }
    }

    static HintPassword passwordField(String hint) {
        HintPassword f = new HintPassword(14, Lang.tr(hint));
        fieldColors(f);
        f.setEchoChar((char) 0x2022);           // a round dot
        return f;
    }

    // A field inside a rounded box with an icon at the start (like a login page)
    static JPanel iconField(final JTextField field, int iconType) {
        final RoundBorder border = new RoundBorder(BORDER, 12, new Insets(1, 1, 1, 1));
        final JPanel box = new JPanel(new BorderLayout());
        box.setBackground(CARD);
        box.setBorder(border);

        JLabel icon = new JLabel(new Icons(iconType, MUTED, 17));
        icon.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(10, 0, 10, 0),
                BorderFactory.createCompoundBorder(
                        Lang.arabic ? BorderFactory.createMatteBorder(0, 1, 0, 0, BORDER)      // line between icon and text
                                    : BorderFactory.createMatteBorder(0, 0, 0, 1, BORDER),
                        Lang.arabic ? new EmptyBorder(0, 12, 0, 13) : new EmptyBorder(0, 13, 0, 12))));
        field.setBorder(new EmptyBorder(11, 12, 11, 12));
        field.setOpaque(false);
        box.add(icon, BorderLayout.LINE_START);
        box.add(field, BorderLayout.CENTER);

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                border.color = PRIMARY;
                box.repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                border.color = BORDER;
                box.repaint();
            }
        });
        return box;
    }

    // ----- radio button: a circle, teal with a white check when chosen -----
    static JRadioButton radio(String text) {
        JRadioButton r = new JRadioButton(Lang.tr(text));
        r.setOpaque(false);
        r.setFont(font(Font.PLAIN, 14));
        r.setForeground(TEXT);
        r.setFocusPainted(false);
        r.setIconTextGap(8);
        r.setIcon(new RadioIcon(false));
        r.setSelectedIcon(new RadioIcon(true));
        r.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return r;
    }

    static class RadioIcon implements Icon {
        boolean on;

        RadioIcon(boolean on) {
            this.on = on;
        }

        public int getIconWidth() {
            return 18;
        }

        public int getIconHeight() {
            return 18;
        }

        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            smooth(g2);
            if (on) {
                g2.setColor(PRIMARY);
                g2.fillOval(x + 1, y + 1, 16, 16);
                g2.setColor(Color.WHITE);
                g2.fillOval(x + 5, y + 5, 8, 8);
            } else {
                g2.setColor(dark ? CARD : Color.WHITE);
                g2.fillOval(x + 1, y + 1, 16, 16);
                g2.setColor(CONTROL_LINE);
                g2.setStroke(new BasicStroke(1.3f));
                g2.drawOval(x + 1, y + 1, 16, 16);
            }
            g2.dispose();
        }
    }

    // ----- check box with a rounded teal box -----
    static JCheckBox checkbox(String text) {
        JCheckBox b = new JCheckBox(Lang.tr(text));
        b.setOpaque(false);
        b.setFont(font(Font.PLAIN, 14));
        b.setForeground(TEXT);
        b.setFocusPainted(false);
        b.setIconTextGap(9);
        b.setIcon(new CheckIcon(false));
        b.setSelectedIcon(new CheckIcon(true));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    static class CheckIcon implements Icon {
        boolean on;

        CheckIcon(boolean on) {
            this.on = on;
        }

        public int getIconWidth() {
            return 18;
        }

        public int getIconHeight() {
            return 18;
        }

        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            smooth(g2);
            if (on) {
                g2.setColor(PRIMARY);
                g2.fillRoundRect(x + 1, y + 1, 16, 16, 6, 6);
                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(2.1f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.drawLine(x + 4, y + 9, x + 8, y + 13);
                g2.drawLine(x + 8, y + 13, x + 14, y + 6);
            } else {
                g2.setColor(dark ? CARD : Color.WHITE);
                g2.fillRoundRect(x + 1, y + 1, 16, 16, 6, 6);
                g2.setColor(CONTROL_LINE);
                g2.setStroke(new BasicStroke(1.3f));
                g2.drawRoundRect(x + 1, y + 1, 16, 16, 6, 6);
            }
            g2.dispose();
        }
    }

    // ----- pills (small rounded tags like "Priority" or "Normal") -----
    // returns {background, text color} for an ENGLISH word
    static Color[] pillColors(String text) {
        if (text == null) {
            return new Color[] {GRAY_SOFT, GRAY_TEXT};
        }
        if (text.contains("2nd chance")) {
            return new Color[] {RED_SOFT, RED};
        }
        if (text.startsWith("Priority") || text.startsWith("Elderly")) {
            return new Color[] {AMBER_SOFT, AMBER};
        }
        if (text.startsWith("Pregnant")) {
            return new Color[] {PURPLE_SOFT, PURPLE};
        }
        if (text.startsWith("#") || text.startsWith("File") || text.startsWith("Called") || text.equals("Next")) {
            return new Color[] {PRIMARY_SOFT, PRIMARY_TEXT};
        }
        return new Color[] {GRAY_SOFT, GRAY_TEXT};
    }

    // A pill remembers the English word (for the color) and shows the translated word
    static class Pill extends JLabel {
        String key;

        Pill(String text) {
            setFont(font(Font.BOLD, 11));
            setBorder(new EmptyBorder(4, 10, 4, 10));
            setText(text);
        }

        @Override
        public void setText(String text) {
            show(text, Lang.tr(text));
        }

        // color from the English 'key', 'text' is what the user sees
        void show(String key, String text) {
            this.key = key;
            super.setText(text);
            setForeground(pillColors(key)[1]);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            smooth(g2);
            g2.setColor(pillColors(key)[0]);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());
            g2.dispose();
            super.paintComponent(g);
        }
    }

    static Pill pill(String text) {
        return new Pill(text);
    }

    // Table cell that shows its text as a pill
    static class PillRenderer extends JPanel implements TableCellRenderer {
        Pill pill = new Pill(" ");

        PillRenderer() {
            super(new FlowLayout(FlowLayout.LEADING, 8, 0));
            add(pill);
        }

        public Component getTableCellRendererComponent(JTable table, Object value, boolean selected,
                                                       boolean focus, int row, int column) {
            pill.setText(value == null ? "" : value.toString());
            setComponentOrientation(table.getComponentOrientation());
            setBackground(selected ? table.getSelectionBackground() : CARD);
            return this;
        }
    }

    // ----- layout helpers -----
    // labels ABOVE the fields
    static JPanel form(String[] labels, JComponent[] fields) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.LINE_START;
        int y = 0;
        for (int i = 0; i < labels.length; i++) {
            c.gridy = y++;
            c.insets = new Insets(i == 0 ? 0 : 13, 0, 6, 0);
            p.add(label(labels[i], Font.BOLD, 12, MUTED), c);
            c.gridy = y++;
            c.insets = new Insets(0, 0, 0, 0);
            p.add(fields[i], c);
        }
        return p;
    }

    // components in a row from the start (left in English, right in Arabic)
    static JPanel row(JComponent... items) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEADING, 8, 0));
        p.setOpaque(false);
        for (JComponent item : items) {
            p.add(item);
        }
        return p;
    }

    // ----- status line under a form: green = done, red = error -----
    static JLabel status() {
        return label(" ", Font.PLAIN, 13, MUTED);
    }

    static void ok(JLabel status, String text) {
        status.setForeground(OK_TEXT);
        status.setText(Lang.tr(text));
    }

    static void error(JLabel status, String text) {
        status.setForeground(ERR_TEXT);
        status.setText(Lang.tr(text));
    }

    // ----- tables -----
    static DefaultTableModel model(String... columns) {
        String[] names = new String[columns.length];       // column names in the chosen language
        for (int i = 0; i < columns.length; i++) {
            names[i] = Lang.tr(columns[i]);
        }
        return new DefaultTableModel(names, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    static JTable table(DefaultTableModel model) {
        final JTable t = new JTable(model) {
            // show the full text when the mouse is on a cell that is cut
            @Override
            public String getToolTipText(java.awt.event.MouseEvent e) {
                int row = rowAtPoint(e.getPoint());
                int column = columnAtPoint(e.getPoint());
                if (row < 0 || column < 0) {
                    return null;
                }
                Object v = getValueAt(row, column);
                return v == null ? null : Lang.tr(v.toString());
            }
        };
        t.setRowHeight(44);
        t.setFont(font(Font.PLAIN, 14));
        t.setForeground(TEXT);
        t.setBackground(CARD);
        t.setShowVerticalLines(false);
        t.setShowHorizontalLines(true);
        t.setGridColor(GRID);
        t.setIntercellSpacing(new Dimension(0, 1));
        t.setSelectionBackground(PRIMARY_SOFT);
        t.setSelectionForeground(dark ? TEXT : INK);
        t.setFillsViewportHeight(true);
        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        t.setFocusable(true);

        // the row under the mouse is tinted, so the eye can follow a long line
        final int[] hoverRow = {-1};
        t.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int r = t.rowAtPoint(e.getPoint());
                if (r != hoverRow[0]) {
                    hoverRow[0] = r;
                    t.repaint();
                }
            }
        });
        t.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseExited(MouseEvent e) {
                if (hoverRow[0] != -1) {
                    hoverRow[0] = -1;
                    t.repaint();
                }
            }
        });

        // every cell is translated (clinic names, categories ...); names of people stay as they are
        DefaultTableCellRenderer cell = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean sel,
                                                           boolean focus, int row, int column) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(table, value, sel, focus, row, column);
                l.setText(value == null ? "" : Lang.tr(value.toString()));
                l.setComponentOrientation(table.getComponentOrientation());
                if (sel) {
                    l.setBackground(table.getSelectionBackground());
                } else if (row == hoverRow[0]) {
                    l.setBackground(ROW_HOVER);
                } else {
                    l.setBackground(CARD);
                }
                l.setForeground(TEXT);
                return l;
            }
        };
        cell.setBorder(new EmptyBorder(0, 14, 0, 14));
        cell.setHorizontalAlignment(SwingConstants.LEADING);
        t.setDefaultRenderer(Object.class, cell);

        JTableHeader header = t.getTableHeader();
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(0, 42));
        header.setBackground(HEADER_BG);
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean sel,
                                                           boolean focus, int row, int column) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(table, value, sel, focus, row, column);
                l.setComponentOrientation(table.getComponentOrientation());
                l.setHorizontalAlignment(SwingConstants.LEADING);
                l.setBackground(HEADER_BG);
                l.setForeground(MUTED);
                l.setFont(font(Font.BOLD, 12));
                l.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER), new EmptyBorder(0, 14, 0, 14)));
                return l;
            }
        });
        return t;
    }

    // show column 'column' of the table as pills
    static void pillColumn(JTable t, int column) {
        t.getColumnModel().getColumn(column).setCellRenderer(new PillRenderer());
    }

    static JScrollPane scroll(JComponent c) {
        JScrollPane s = new JScrollPane(c);
        styleScroll(s);
        return s;
    }

    static void styleScroll(JScrollPane s) {
        s.setBorder(BorderFactory.createEmptyBorder());
        s.setBackground(CARD);
        s.getViewport().setBackground(CARD);
        s.getVerticalScrollBar().setUI(new ThinScrollBar());
        s.getHorizontalScrollBar().setUI(new ThinScrollBar());
        s.getVerticalScrollBar().setPreferredSize(new Dimension(8, 0));
        s.getHorizontalScrollBar().setPreferredSize(new Dimension(0, 8));
        s.getVerticalScrollBar().setUnitIncrement(16);
        JPanel corner = new JPanel();
        corner.setBackground(CARD);
        s.setCorner(JScrollPane.UPPER_TRAILING_CORNER, corner);
    }

    // A table in a scroll pane that says what is missing while it has no rows,
    // so an empty screen never looks like a broken one.
    static JScrollPane scroll(JTable table, String emptyText) {
        JScrollPane sp = new EmptyScroll(table, emptyText);
        styleScroll(sp);
        return sp;
    }

    static class EmptyScroll extends JScrollPane {
        String emptyText;

        EmptyScroll(JTable table, String emptyText) {
            super(table);
            this.emptyText = emptyText;
            setOpaque(false);
            getViewport().setOpaque(false);
        }

        @Override
        public void paint(Graphics g) {
            super.paint(g);
            JTable t = (JTable) getViewport().getView();
            if (t == null || t.getRowCount() > 0) {
                return;
            }
            Graphics2D g2 = (Graphics2D) g.create();
            smooth(g2);
            g2.setColor(MUTED);
            g2.setFont(font(Font.PLAIN, 14));
            String text = Lang.tr(emptyText);
            FontMetrics fm = g2.getFontMetrics();
            int vw = getViewport().getWidth();
            int vh = getViewport().getHeight();
            int y = getViewport().getY() + Math.max(fm.getHeight() + 26, vh / 2);
            g2.drawString(text, getViewport().getX() + (vw - fm.stringWidth(text)) / 2, y);
            g2.dispose();
        }
    }

    static class ThinScrollBar extends BasicScrollBarUI {
        @Override
        protected void configureScrollBarColors() {
            thumbColor = CONTROL_LINE;
            trackColor = CARD;
        }

        @Override
        protected JButton createDecreaseButton(int orientation) {
            return noButton();
        }

        @Override
        protected JButton createIncreaseButton(int orientation) {
            return noButton();
        }

        JButton noButton() {
            JButton b = new JButton();
            b.setPreferredSize(new Dimension(0, 0));
            return b;
        }

        @Override
        protected void paintTrack(Graphics g, JComponent c, Rectangle r) {
            g.setColor(CARD);
            g.fillRect(r.x, r.y, r.width, r.height);
        }

        @Override
        protected void paintThumb(Graphics g, JComponent c, Rectangle r) {
            if (r.isEmpty()) {
                return;
            }
            Graphics2D g2 = (Graphics2D) g.create();
            smooth(g2);
            g2.setColor(thumbColor);
            g2.fillRoundRect(r.x + 1, r.y, r.width - 2, r.height, 8, 8);
            g2.dispose();
        }
    }

    // Read a whole number from a text field, or -1 if it is not a number
    static int readInt(JTextField field) {
        try {
            return Integer.parseInt(field.getText().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
