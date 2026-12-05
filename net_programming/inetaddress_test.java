import java.net.InetAddress;

class inetaddress_test{
    public static void main(String[] args) throws Exception{
        String url = "hcoe.edu.np";
        InetAddress add = InetAddress.getByName(url);
        System.out.println(add);
        if(add.isReachable(10))
            System.out.println("Reachable.");

        String name = add.getHostName();
        System.out.println(name);

        String ip = add.getHostAddress();
        System.out.println(ip);

        byte addr[]={127, 0, 0, 1}; //localhost
        InetAddress add1 = InetAddress.getByAddress(addr);
        System.out.println(add1);

        InetAddress add2 = InetAddress.getByName("8.8.8.8");
        System.out.println(add2.getHostName());
     }
}