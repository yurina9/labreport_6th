import javax.swing.*;

public class contact_form {

    JFrame f;
    JLabel l1, l2, l3;
    JTextField t1, t2;
    JTextArea a1;
    JButton b1;

    public contact_form () {

        f = new JFrame("Contact Form");

        l1 = new JLabel("Email");
        l2 = new JLabel("Subject");
        l3 = new JLabel("Message");

        t1 = new JTextField(20);
        t2 = new JTextField(20);

        a1 = new JTextArea(5, 20);

        b1 = new JButton("Submit");

        f.setSize(300, 300);
        f.setVisible(true);
        f.setDefaultCloseOperation(3);
        f.setLayout(null);

        l1.setBounds(20, 50, 100, 20);
        t1.setBounds(150, 50, 100, 20);

        l2.setBounds(20, 100, 100, 20);
        t2.setBounds(150, 100, 100, 20);

        l3.setBounds(20, 150, 100, 20);
        a1.setBounds(150, 150, 150, 80);

        b1.setBounds(150, 250, 80, 20);

        f.add(l1);
        f.add(t1);
        f.add(l2);
        f.add(t2);
        f.add(l3);
        f.add(a1);
        f.add(b1);

    }

    public static void main(String[] args) {

        new contact_form ();

    }
}

