// ### IP Addressing Types

// 1\. Wildcard IP: `0.0.0.0` → `isAnyLocalAddress()`
// 2\. Localhost / Loopback IP: `127.0.0.1` / `::1` → `isLoopbackAddress()`
// 3\. Multicast IP: `224.0.0.0 – 239.255.255.255` / `FF00::` → `isMulticastAddress()`
// 4\. IPv6 Link-Local Address: `FE80::` → `isLinkLocalAddress()`
// 5\. IPv6 Site-Local Address: `FEC0::` → `isSiteLocalAddress()`
// 6\. Global Multicast Address: `FF0E` or `FF1E` → `isMCGlobal()`
// 7\. Organization-Wide Multicast Address: `FF08` or `FF18` → `isMCOrgLocal()`
// 8\. Site-Wide Multicast Address: `FF05` or `FF15` → `isMCSiteLocal()`
// 9\. Subnet-Wide Multicast Address: `FF02` or `FF12` → `isMCLinkLocal()`
// 10\. Interface-Local Multicast Address: `FF01` or `FF11` → `isMCNodeLocal()`

import java.net.*;
import java.util.Scanner;

class test {
    public static void main(String[] args) throws Exception {
        System.out.println("Enter an IP:");
        Scanner sc = new Scanner(System.in);

        InetAddress inet = InetAddress.getByName(sc.nextLine());

        if (inet.isAnyLocalAddress()) {
            System.out.println("Wildcard IP");
        }
        if (inet.isLoopbackAddress()) {
            System.out.println("Loopback IP");
        }
        if (inet.isMulticastAddress()) {
            System.out.println("Multicast IP");
            if (inet.isMCGlobal()) {
                System.out.println("MC Global");
            }
            if (inet.isMCOrgLocal()) {
                System.out.println("MC Org Local");
            }
            if (inet.isMCSiteLocal()) {
                System.out.println("MC Site Local");
            }
            if (inet.isMCLinkLocal()) {
                System.out.println("MC Link Local");
            }
            if (inet.isMCNodeLocal()) {
                System.out.println("MC Node Local");
            }
        }
        if (inet.isLinkLocalAddress()) {
            System.out.println("Link Local Address");
        }
        if (inet.isSiteLocalAddress()) {
            System.out.println("Site Local Address");
        }

        byte[] add = inet.getAddress();
        if (add.length == 4) {
            System.out.println("IPv4 Address");
        } else if (add.length == 16) {
            System.out.println("IPv6 Address");
        }
    }
}
            