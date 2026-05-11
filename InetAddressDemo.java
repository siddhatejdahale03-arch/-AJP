import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * A program to demonstrate the use of InetAddress class and its factory methods.
 * InetAddress represents an Internet Protocol (IP) address with methods to:
 * - Get the address by host name
 * - Get all addresses for a host
 * - Get the local host address
 */
public class InetAddressDemo {
    public static void main(String[] args) {
        System.out.println("=== InetAddress Class Factory Methods Demonstration ===\n");
        
        // 1. Using getLocalHost() factory method
        demoGetLocalHost();
        
        // 2. Using getByName() factory method with a hostname
        demoGetByName("google.com");
        demoGetByName("java.sun.com");
        
        // 3. Using getByName() factory method with an IP address
        demoGetByName("8.8.8.8");
        
        // 4. Using getAllByName() factory method
        demoGetAllByName("google.com");
        
        // 5. Demonstrating InetAddress methods
        demoInetAddressMethods("www.example.com");
    }
    
    /**
     * Demonstrates the getLocalHost() factory method
     */
    public static void demoGetLocalHost() {
        System.out.println("1. Using getLocalHost() Factory Method:");
        System.out.println("-".repeat(50));
        try {
            InetAddress localHost = InetAddress.getLocalHost();
            System.out.println("Host Name: " + localHost.getHostName());
            System.out.println("Host Address: " + localHost.getHostAddress());
            System.out.println("Canonical Host Name: " + localHost.getCanonicalHostName());
            System.out.println();
        } catch (UnknownHostException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    /**
     * Demonstrates the getByName() factory method
     * @param hostname The hostname or IP address to look up
     */
    public static void demoGetByName(String hostname) {
        System.out.println("2. Using getByName(\"" + hostname + "\") Factory Method:");
        System.out.println("-".repeat(50));
        try {
            InetAddress address = InetAddress.getByName(hostname);
            System.out.println("Host Name: " + address.getHostName());
            System.out.println("Host Address: " + address.getHostAddress());
            System.out.println("Canonical Host Name: " + address.getCanonicalHostName());
            System.out.println("Is Reachable (5 sec timeout): " + address.isReachable(5000));
            System.out.println();
        } catch (UnknownHostException e) {
            System.out.println("Error: Unknown host - " + e.getMessage());
            System.out.println();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println();
        }
    }
    
    /**
     * Demonstrates the getAllByName() factory method
     * This method returns all IP addresses associated with a hostname
     * @param hostname The hostname to look up
     */
    public static void demoGetAllByName(String hostname) {
        System.out.println("3. Using getAllByName(\"" + hostname + "\") Factory Method:");
        System.out.println("-".repeat(50));
        try {
            InetAddress[] addresses = InetAddress.getAllByName(hostname);
            System.out.println("Total IP addresses found: " + addresses.length);
            for (int i = 0; i < addresses.length; i++) {
                System.out.println("  [" + (i + 1) + "] " + addresses[i].getHostAddress());
            }
            System.out.println();
        } catch (UnknownHostException e) {
            System.out.println("Error: Unknown host - " + e.getMessage());
            System.out.println();
        }
    }
    
    /**
     * Demonstrates various InetAddress instance methods
     * @param hostname The hostname to analyze
     */
    public static void demoInetAddressMethods(String hostname) {
        System.out.println("4. Using InetAddress Instance Methods with \"" + hostname + "\":");
        System.out.println("-".repeat(50));
        try {
            InetAddress address = InetAddress.getByName(hostname);
            
            System.out.println("Host Name: " + address.getHostName());
            System.out.println("Host Address: " + address.getHostAddress());
            System.out.println("Canonical Host Name: " + address.getCanonicalHostName());
            System.out.println("Is Any Local Address: " + address.isAnyLocalAddress());
            System.out.println("Is Link Local: " + address.isLinkLocalAddress());
            System.out.println("Is Loopback Address: " + address.isLoopbackAddress());
            System.out.println("Is Multicast: " + address.isMulticastAddress());
            System.out.println("Is Private Address: " + address.isSiteLocalAddress());
            
            System.out.println("\nByte Array Representation:");
            byte[] bytes = address.getAddress();
            System.out.print("  ");
            for (byte b : bytes) {
                System.out.print((b & 0xFF) + ".");
            }
            System.out.println("\b ");
            System.out.println();
        } catch (UnknownHostException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println();
        }
    }
}
