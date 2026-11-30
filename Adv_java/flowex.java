import java.awt.*;
import javax.swing.*;

public class flowex {

    JFrame f;
    JButton b1, b2, b3, b4;

    public flowex() {

        f = new JFrame("FlowEx");

        b1 = new JButton("1");
        b2 = new JButton("2");
        b3 = new JButton("3");
        b4 = new JButton("4");

        f.setSize(300, 300);
        f.setVisible(true);
        f.setDefaultCloseOperation(3);

        f.setLayout(new FlowLayout(FlowLayout.LEFT));

        f.add(b1);
        f.add(b2);
        f.add(b3);
        f.add(b4);

    }

    public static void main(String[] args) {

        new flowex();

    }
}
