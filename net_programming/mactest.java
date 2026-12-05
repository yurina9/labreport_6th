// WAP to show IP address and MAC address of the system.
import java.net.*;
import java.util.*;

public class mactest {
    public static void main(String[] args) throws Exception {

        InetAddress inet = InetAddress.getLocalHost();
        System.out.println("IP Address: " + inet.getHostAddress());

        Enumeration<NetworkInterface> interfaces =
                NetworkInterface.getNetworkInterfaces();

        while (interfaces.hasMoreElements()) {

            NetworkInterface netInterface = interfaces.nextElement();

            byte[] mac = netInterface.getHardwareAddress();

            if (mac != null) {

                StringBuilder macAddress = new StringBuilder();

                for (int i = 0; i < mac.length; i++) {
                    macAddress.append(String.format("%02X", mac[i] & 0xFF));

                    if (i < mac.length - 1) {
                        macAddress.append(":");
                    }
                }

                System.out.println("Interface: " +
                        netInterface.getName());

                System.out.println("MAC Address: " +
                        macAddress);
            }
        }
    }
}