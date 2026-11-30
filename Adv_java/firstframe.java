import javax.swing.*;

public class firstframe extends JFrame {

    public firstframe() {

        setTitle("Extending JFrame");
        setSize(300, 300);
        setVisible(true);
        setLayout(null);
        setDefaultCloseOperation(3);

    }

    public static void main(String[] args) {

        new firstframe();

    }
}