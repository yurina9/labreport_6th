import java.awt.*;
import javax.swing.*;

public class Borderex {

    JFrame f;
    JButton b1, b2, b3, b4, b5;

    public Borderex() {

        f = new JFrame("BorderEx");

        b1 = new JButton("1");
        b2 = new JButton("2");
        b3 = new JButton("3");
        b4 = new JButton("4");
        b5 = new JButton("5");

        f.setSize(300, 300);
        f.setVisible(true);
        f.setDefaultCloseOperation(3);

        f.setLayout(new BorderLayout());

        f.add(b1, BorderLayout.EAST);
        f.add(b2, BorderLayout.WEST);
        f.add(b3, BorderLayout.NORTH);
        f.add(b4, BorderLayout.SOUTH);
        f.add(b5, BorderLayout.CENTER);

    }

    public static void main(String[] args) {

        new Borderex();

    }
}
