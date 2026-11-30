import java.awt.*;
import javax.swing.*;

public class gridbagex {

    JFrame f;
    JButton b1, b2, b3;

    public gridbagex() {

        f = new JFrame("GridBag Example");

        b1 = new JButton("One");
        b2 = new JButton("Two");
        b3 = new JButton("Three");

        f.setSize(300, 300);
        f.setVisible(true);
        f.setDefaultCloseOperation(3);

        f.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        f.add(b1, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        f.add(b2, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        f.add(b3, gbc);

    }

    public static void main(String[] args) {

        new gridbagex();

    }
}
