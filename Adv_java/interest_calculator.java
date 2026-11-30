import javax.swing.*;

public class interest_calculator {

    JFrame f;
    JLabel l1, l2, l3, l4;
    JTextField t1, t2, t3, t4;
    JButton b1;

    public interest_calculator () {

        f = new JFrame("Interest Calculator");

        l1 = new JLabel("Principle");
        l2 = new JLabel("Rate");
        l3 = new JLabel("Time");
        l4 = new JLabel("Simple Interest");

        t1 = new JTextField(20);
        t2 = new JTextField(20);
        t3 = new JTextField(20);
        t4 = new JTextField(20);

        b1 = new JButton("Interest");

        f.setSize(300, 300);
        f.setVisible(true);
        f.setDefaultCloseOperation(3);
        f.setLayout(null);

        l1.setBounds(20, 50, 100, 20);
        t1.setBounds(150, 50, 100, 20);

        l2.setBounds(20, 100, 100, 20);
        t2.setBounds(150, 100, 100, 20);

        l3.setBounds(20, 150, 100, 20);
        t3.setBounds(150, 150, 100, 20);

        b1.setBounds(150, 200, 80, 20);

        l4.setBounds(20, 250, 100, 20);
        t4.setBounds(150, 250, 100, 20);

        f.add(l1);
        f.add(t1);
        f.add(l2);
        f.add(t2);
        f.add(l3);
        f.add(t3);
        f.add(b1);
        f.add(l4);
        f.add(t4);
  
    }

    public static void main(String[] args) {

        new interest_calculator ();

    }
}

