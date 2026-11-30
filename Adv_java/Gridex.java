import java.awt.*;
import javax.swing.*;

public class Gridex {

    JFrame f;
    JButton b1, b2, b3, b4;

    public Gridex() {

        f = new JFrame("Gridex");

        b1 = new JButton("1");
        b2 = new JButton("2");
        b3 = new JButton("3");
        b4 = new JButton("4");

        f.setSize(300, 300);
        f.setVisible(true);
        f.setDefaultCloseOperation(3);

        f.setLayout(new GridLayout(2,2));

        f.add(b1);
        f.add(b2);
        f.add(b3);
        f.add(b4);

    }

    public static void main(String[] args) {

        new Gridex();

    }
}
