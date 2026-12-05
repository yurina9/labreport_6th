import java.net.URL;
public class urltest {
    public static void main(String[] args) {
        try {
            String address1 = "https://hcoe.edu.np/about/abc.txt";
            String address2 = "xyz.pdf";
            URL url1 = new URL(address1);
            System.out.println(url1);
            URL url2 = new URL(url1, address2);
            System.out.println(url2);

        } catch (Exception e) {
            
        }
    }
    
}
