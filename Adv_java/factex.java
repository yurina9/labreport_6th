import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class factex implements ActionListener {
    JFrame f;
    JLabel l1, l2;
    JTextField t1;
    JButton b1;

    public factex() {
        f = new JFrame("Fact Example");

        l1 = new JLabel("Enter Number:");
        l2 = new JLabel();
        t1 = new JTextField(15);
        b1 = new JButton("fact");

        f.setSize(300, 300);
        f.setVisible(true);
        f.setDefaultCloseOperation(3);
        f.setLayout(new FlowLayout());

        f.add(l1);
        f.add(t1);
        f.add(b1);
        f.add(l2);

        b1.addActionListener(this);
    }
     @Override
    public void actionPerformed(ActionEvent e) {
        int n = Integer.parseInt(t1.getText());
        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        l2.setText("Factorial = " + fact);
    }

    public static void main(String[] args) {
        new factex();
    }
}
