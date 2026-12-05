
import javax.swing.*;
import java.awt.event.*;

public class FindLargestSmallest implements ActionListener {

    JFrame f;
    JLabel l1, l2, l3, l4;
    JTextField t1, t2, t3, t4;
    JButton b1, b2;

    public FindLargestSmallest() {

        f = new JFrame("Find Largest and Smallest");

        l1 = new JLabel("First Number");
        l2 = new JLabel("Second Number");
        l3 = new JLabel("Third Number");
        l4 = new JLabel("Result");

        t1 = new JTextField(20);
        t2 = new JTextField(20);
        t3 = new JTextField(20);
        t4 = new JTextField(20);

        b1 = new JButton("Largest");
        b2 = new JButton("Smallest");

        f.setSize(350, 350);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(null);

       
        l1.setBounds(20, 40, 100, 20);
        t1.setBounds(150, 40, 150, 20);

        l2.setBounds(20, 80, 100, 20);
        t2.setBounds(150, 80, 150, 20);

        l3.setBounds(20, 120, 100, 20);
        t3.setBounds(150, 120, 150, 20);

        b1.setBounds(40, 170, 110, 30);
        b2.setBounds(170, 170, 110, 30);

        l4.setBounds(20, 230, 100, 20);
        t4.setBounds(150, 230, 150, 20);

        
        f.add(l1);
        f.add(t1);
        f.add(l2);
        f.add(t2);
        f.add(l3);
        f.add(t3);
        f.add(b1);
        f.add(b2);
        f.add(l4);
        f.add(t4);

       
        b1.addActionListener(this);
        b2.addActionListener(this);

        f.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {

        int a = Integer.parseInt(t1.getText());
        int b = Integer.parseInt(t2.getText());
        int c = Integer.parseInt(t3.getText());

        if (e.getSource() == b1) {
            int largest = Math.max(a, Math.max(b, c));
            t4.setText(String.valueOf(largest));
        }

        if (e.getSource() == b2) {
            int smallest = Math.min(a, Math.min(b, c));
            t4.setText(String.valueOf(smallest));
        }
    }

    public static void main(String[] args) {

        new FindLargestSmallest();

    }
}
