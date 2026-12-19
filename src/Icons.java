/*
 * MediQueue - Data Structures Project
 * --------------------------------------------
 * PART 5 : Recent Calls (Stack) + Main Window      Owner: Person 5
 * File   : Icons.java
 *
 * Small icons for the tabs, the chips and the tables, drawn with lines and shapes
 * so they take the colour of whatever they sit in and need no image files.
 */
import java.awt.*;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;
import javax.swing.Icon;

public class Icons implements Icon {

    static final int PERSON = 0, TICKET = 1, DOCTOR = 2, SCREEN = 3, LOCK = 4, CLOCK = 5,
                     MOON = 6, SUN = 7, GLOBE = 8, SEARCH = 9, LOGOUT = 10, CHECK = 11;

    int type;
    Color color;
    int size;

    public Icons(int type, Color color, int size) {
        this.type = type;
        this.color = color;
        this.size = size;
    }

    public int getIconWidth() {
        return size;
    }

    public int getIconHeight() {
        return size;
    }

    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();
        Theme.smooth(g2);
        g2.translate(x, y);
        g2.scale(size / 20.0, size / 20.0);              // every icon is drawn on a 20 x 20 grid
        g2.setColor(color);
        g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        if (type == PERSON) {                            // head + shoulders
            g2.draw(new Ellipse2D.Double(6.5, 2.5, 7, 7));
            Path2D body = new Path2D.Double();
            body.moveTo(3, 18);
            body.curveTo(3, 12.5, 17, 12.5, 17, 18);
            g2.draw(body);
        } else if (type == TICKET) {                     // ticket with two side notches
            Area t = new Area(new RoundRectangle2D.Double(2, 5, 16, 10, 3, 3));
            t.subtract(new Area(new Ellipse2D.Double(0.5, 8.5, 3, 3)));
            t.subtract(new Area(new Ellipse2D.Double(16.5, 8.5, 3, 3)));
            g2.draw(t);
            g2.setStroke(new BasicStroke(1.4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 1, new float[] {1.5f, 2}, 0));
            g2.drawLine(12, 7, 12, 13);
        } else if (type == DOCTOR) {                     // medical cross
            Path2D cross = new Path2D.Double();
            cross.moveTo(7.5, 2.5);
            cross.lineTo(12.5, 2.5);
            cross.lineTo(12.5, 7.5);
            cross.lineTo(17.5, 7.5);
            cross.lineTo(17.5, 12.5);
            cross.lineTo(12.5, 12.5);
            cross.lineTo(12.5, 17.5);
            cross.lineTo(7.5, 17.5);
            cross.lineTo(7.5, 12.5);
            cross.lineTo(2.5, 12.5);
            cross.lineTo(2.5, 7.5);
            cross.lineTo(7.5, 7.5);
            cross.closePath();
            g2.draw(cross);
        } else if (type == SCREEN) {                     // TV screen on a stand
            g2.draw(new RoundRectangle2D.Double(2, 3, 16, 10.5, 3, 3));
            g2.draw(new java.awt.geom.Line2D.Double(10, 13.5, 10, 16.5));
            g2.draw(new java.awt.geom.Line2D.Double(6.5, 17, 13.5, 17));
        } else if (type == LOCK) {                       // padlock
            g2.draw(new RoundRectangle2D.Double(4, 9, 12, 9, 3, 3));
            Path2D arc = new Path2D.Double();
            arc.moveTo(6.5, 9);
            arc.lineTo(6.5, 6.5);
            arc.curveTo(6.5, 2, 13.5, 2, 13.5, 6.5);
            arc.lineTo(13.5, 9);
            g2.draw(arc);
        } else if (type == CLOCK) {                      // clock = "my turn"
            g2.draw(new Ellipse2D.Double(2.5, 2.5, 15, 15));
            g2.draw(new java.awt.geom.Line2D.Double(10, 6, 10, 10));
            g2.draw(new java.awt.geom.Line2D.Double(10, 10, 13, 12));
        } else if (type == MOON) {                       // moon = dark look
            Area moon = new Area(new Ellipse2D.Double(3, 3, 14, 14));
            moon.subtract(new Area(new Ellipse2D.Double(7.5, 0.5, 12, 12)));
            g2.draw(moon);
        } else if (type == SUN) {                        // sun = light look
            g2.draw(new Ellipse2D.Double(6.5, 6.5, 7, 7));
            for (int i = 0; i < 8; i++) {
                double a = i * Math.PI / 4;
                g2.draw(new java.awt.geom.Line2D.Double(10 + 5.8 * Math.cos(a), 10 + 5.8 * Math.sin(a),
                        10 + 8 * Math.cos(a), 10 + 8 * Math.sin(a)));
            }
        } else if (type == SEARCH) {                     // magnifier = search
            g2.draw(new Ellipse2D.Double(3, 3, 11, 11));
            g2.draw(new java.awt.geom.Line2D.Double(13.2, 13.2, 17.5, 17.5));
        } else if (type == LOGOUT) {                     // arrow leaving a door
            Path2D door = new Path2D.Double();
            door.moveTo(11.5, 2.5);
            door.lineTo(4, 2.5);
            door.lineTo(4, 17.5);
            door.lineTo(11.5, 17.5);
            g2.draw(door);
            g2.draw(new java.awt.geom.Line2D.Double(9, 10, 17.5, 10));
            Path2D head = new Path2D.Double();
            head.moveTo(14.5, 6.5);
            head.lineTo(18, 10);
            head.lineTo(14.5, 13.5);
            g2.draw(head);
        } else if (type == CHECK) {                      // tick = saved / done
            Path2D tick = new Path2D.Double();
            tick.moveTo(3.5, 10.5);
            tick.lineTo(8, 15);
            tick.lineTo(16.5, 5);
            g2.draw(tick);
        } else if (type == GLOBE) {                      // globe = language
            g2.draw(new Ellipse2D.Double(2.5, 2.5, 15, 15));
            g2.draw(new Ellipse2D.Double(6.5, 2.5, 7, 15));
            g2.draw(new java.awt.geom.Line2D.Double(2.5, 10, 17.5, 10));
        }
        g2.dispose();
    }

    // ---------------------------------------------------------------- the mark
    //
    // The logo: a filled rounded square with a heartbeat drawn inside it.
    // One shape, three levels of detail - a 16 px icon cannot hold the same six
    // segments as a 128 px one without the pulse filling in as a white blob, so
    // the small sizes get fewer segments, a shorter pulse and a heavier stroke.

    static Icon mark(final int size, final Color square, final Color pulse) {
        return new Icon() {
            public void paintIcon(java.awt.Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                paintMark(g2, x, y, size, square, pulse);
                g2.dispose();
            }
            public int getIconWidth() { return size; }
            public int getIconHeight() { return size; }
        };
    }

    static void paintMark(Graphics2D g2, double x, double y, double side, Color square, Color pulse) {
        Theme.smooth(g2);

        double radius = side < 20 ? 0.30 : side < 28 ? 0.28 : 0.26;     // corners
        g2.setColor(square);
        g2.fill(new RoundRectangle2D.Double(x, y, side, side, side * radius * 2, side * radius * 2));

        // flat lead-in, upstroke, deeper downstroke, back to flat - in a 1 x 1 box
        double[][] points;
        double weight;
        if (side < 20) {                       // 16 px: one spike, no lead-out flat, heavy stroke
            points = new double[][] {{0.14, 0.50}, {0.36, 0.50}, {0.50, 0.24}, {0.64, 0.76}, {0.86, 0.50}};
            weight = 0.15;
        } else if (side < 28) {                // 24 px: the same spike, a little lighter
            points = new double[][] {{0.16, 0.52}, {0.36, 0.52}, {0.48, 0.25}, {0.60, 0.77}, {0.84, 0.52}};
            weight = 0.12;
        } else {                               // 32 px and up: the full line
            points = new double[][] {{0.15, 0.52}, {0.34, 0.52}, {0.45, 0.27}, {0.57, 0.76}, {0.68, 0.52}, {0.85, 0.52}};
            weight = 0.085;
        }

        g2.setColor(pulse);
        g2.setStroke(new BasicStroke((float) (side * weight), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        Path2D line = new Path2D.Double();
        for (int i = 0; i < points.length; i++) {
            double px = x + points[i][0] * side;
            double py = y + points[i][1] * side;
            if (i == 0) {
                line.moveTo(px, py);
            } else {
                line.lineTo(px, py);
            }
        }
        g2.draw(line);
    }
}
