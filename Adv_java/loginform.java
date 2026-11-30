import javax.swing.*;

public class loginform {

    JFrame f;
    JLabel l1, l2;
    JTextField t1;
    JPasswordField p1;
    JButton b1;

    public loginform() {

        f = new JFrame("loginform");

        l1 = new JLabel("Username");
        l2 = new JLabel("Password");

        t1 = new JTextField(20);
        p1 = new JPasswordField(20);

        b1 = new JButton("login");

        f.setSize(300, 300);
        f.setVisible(true);
        f.setDefaultCloseOperation(3);
        f.setLayout(null);

        // Setting component bounds
        l1.setBounds(20, 50, 100, 20);
        t1.setBounds(150, 50, 100, 20);

        l2.setBounds(20, 100, 100, 20);
        p1.setBounds(150, 100, 100, 20);

        b1.setBounds(150, 150, 80, 20);

        // Adding components to frame
        f.add(l1);
        f.add(t1);
        f.add(l2);
        f.add(p1);
        f.add(b1);
    }

    public static void main(String[] args) {

        new loginform();

    }
}
