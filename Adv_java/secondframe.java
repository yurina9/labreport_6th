import javax.swing.*;

public class secondframe {

    JFrame f;

    public secondframe() {

        f = new JFrame("Association");
        f.setSize(300, 300);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(null);

    }

    public static void main(String[] args) {

        new secondframe();

    }
}