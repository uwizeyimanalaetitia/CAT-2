import java.awt.*;
import java.awt.event.*;


class SmileyPanel extends Canvas {

    public SmileyPanel() {
        setBackground(Color.white);
    }

    public void paint(Graphics g) {
        g.setColor(Color.black);

        int x = 50;
        int y = 50;
        int size = 200;

        g.drawOval(x, y, size, size);

        int eye_size = 20;

        g.fillOval(x + 55, y + 70, eye_size, eye_size);
        g.fillOval(x + size - 75, y + 70, eye_size, eye_size);

        g.drawArc(x + 60, y + 120, 100, 50, 0, -180);
    }
}

class AwtSmileyProgram extends Frame {

    public AwtSmileyProgram() {
        setTitle("My shapes");

        SmileyPanel panel = new SmileyPanel();
        add(panel);

        setSize(300, 350);

        setVisible(true);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }

    public static void main(String[] args) {
        new AwtSmileyProgram();
    }
}