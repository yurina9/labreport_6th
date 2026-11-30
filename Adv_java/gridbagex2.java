import java.awt.*;
import javax.swing.*;

public class gridbagex2 {

    JFrame f;
    JTextField t1;
    JButton b1, b2, b3, b4, b5;

    public gridbagex2 () {

        f = new JFrame("GridBag");

        t1 = new JTextField(20);

        b1 = new JButton("+");
        b2 = new JButton("-");
        b3 = new JButton("*");
        b4 = new JButton("/");
        b5 = new JButton("=");

        f.setSize(400, 300);
        f.setDefaultCloseOperation(3);

        f.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        // TextField
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 5;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        f.add(t1, gbc);

        // Button 1
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        f.add(b1, gbc);

        // Button 2
        gbc.gridx = 1;
        gbc.gridy = 1;
        f.add(b2, gbc);

        // Button 3
        gbc.gridx = 2;
        gbc.gridy = 1;
        f.add(b3, gbc);

        // Button 4
        gbc.gridx = 3;
        gbc.gridy = 1;
        f.add(b4, gbc);

        // Button 5
        gbc.gridx = 4;
        gbc.gridy = 1;
        f.add(b5, gbc);

        f.setVisible(true);

    }

    public static void main(String[] args) {

        new gridbagex2 ();

    }
}
