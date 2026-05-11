import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * RMI Server for Palindrome Checker service
 * Starts RMI registry and binds the remote object
 */
public class PalindromeServer {
    
    public static void main(String[] args) {
        try {
            // Create and export the remote object
            PalindromeChecker checker = new PalindromeCheckerImpl();
            
            // Create RMI registry on port 1099
            try {
                Registry registry = LocateRegistry.createRegistry(1099);
                System.out.println("RMI Registry created on port 1099");
            } catch (RemoteException e) {
                // Registry already exists, get the existing one
                System.out.println("RMI Registry already exists, using existing registry");
            }
            
            // Get the registry
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            
            // Bind the remote object
            registry.rebind("PalindromeChecker", checker);
            
            System.out.println("========================================");
            System.out.println("Palindrome Checker RMI Server Started");
            System.out.println("========================================");
            System.out.println("Service bound as: rmi://localhost:1099/PalindromeChecker");
            System.out.println("Waiting for client requests...");
            System.out.println("Press Ctrl+C to stop the server");
            System.out.println("========================================");
            
        } catch (RemoteException e) {
            System.err.println("Error starting RMI server: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
