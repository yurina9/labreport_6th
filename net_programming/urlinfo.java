import java.net.*;
public class urlinfo {
    public static void main(String[] args) {
        try {
            String add = "https://admin:admin123@hcoe.edu.np:8080/about/test.html?id=123#photo";
            URL obj = new URL(add);

            // read protocol
            String protocol = obj.getProtocol();
            System.out.println("Protocol is: " + protocol);

            //read username and password
            String userInfo = obj.getUserInfo();
            System.out.println("User Info is: " + userInfo);

            // read host
            String host = obj.getHost();
            System.out.println("Host is: " + host);

            // read port
            int port = obj.getPort();
            System.out.println("Port is: " + port);

            // read path
            String path = obj.getPath();
            System.out.println("Path is: " + path);

            // read query
            String query = obj.getQuery();
            System.out.println("Query is: " + query);

            // read ref
            String ref = obj.getRef();
            System.out.println("Ref is: " + ref);

            // read authority
            String authority = obj.getAuthority();
            System.out.println("Authority is: " + authority);

            // read file
            String file = obj.getFile();
            System.out.println("File is: " + file);

          
        } catch (Exception e) {
        
        }
    }
    
}
