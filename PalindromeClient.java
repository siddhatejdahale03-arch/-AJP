import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

/**
 * RMI Client for Palindrome Checker service
 * Connects to server and tests palindrome checking
 */
public class PalindromeClient {
    
    private PalindromeChecker checker;
    
    public PalindromeClient() throws RemoteException, NotBoundException {
        // Get registry
        Registry registry = LocateRegistry.getRegistry("localhost", 1099);
        
        // Look up remote object
        checker = (PalindromeChecker) registry.lookup("PalindromeChecker");
        System.out.println("Connected to Palindrome Checker service");
    }
    
    /**
     * Interactive menu for testing palindrome checker
     */
    public void runInteractiveMode() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        while (running) {
            try {
                System.out.println("\n========================================");
                System.out.println("Palindrome Checker Menu");
                System.out.println("========================================");
                System.out.println("1. Check String Palindrome");
                System.out.println("2. Check Number Palindrome");
                System.out.println("3. Check Input (Auto-detect)");
                System.out.println("4. Exit");
                System.out.print("Choose option (1-4): ");
                
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                
                switch (choice) {
                    case 1:
                        checkString(scanner);
                        break;
                    case 2:
                        checkNumber(scanner);
                        break;
                    case 3:
                        checkAuto(scanner);
                        break;
                    case 4:
                        running = false;
                        System.out.println("\nExiting... Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (RemoteException e) {
                System.err.println("Remote error: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
        
        scanner.close();
    }
    
    /**
     * Check if a string is palindrome
     */
    private void checkString(Scanner scanner) throws RemoteException {
        System.out.print("Enter string to check: ");
        String input = scanner.nextLine();
        
        boolean result = checker.isPalindromeString(input);
        System.out.println("\nResult: " + (result ? "✓ YES, it's a palindrome!" : "✗ NO, it's not a palindrome"));
    }
    
    /**
     * Check if a number is palindrome
     */
    private void checkNumber(Scanner scanner) throws RemoteException {
        System.out.print("Enter number to check: ");
        try {
            long number = scanner.nextLong();
            scanner.nextLine(); // Consume newline
            
            boolean result = checker.isPalindromeNumber(number);
            System.out.println("\nResult: " + (result ? "✓ YES, it's a palindrome!" : "✗ NO, it's not a palindrome"));
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format");
            scanner.nextLine(); // Clear input
        }
    }
    
    /**
     * Auto-detect input type and check
     */
    private void checkAuto(Scanner scanner) throws RemoteException {
        System.out.print("Enter string or number to check: ");
        String input = scanner.nextLine();
        
        String details = checker.getPalindromeDetails(input);
        System.out.println("\n========== Details ==========");
        System.out.println(details);
        System.out.println("=============================");
    }
    
    /**
     * Run predefined test cases
     */
    public void runTestCases() {
        try {
            System.out.println("\n========== Running Test Cases ==========\n");
            
            // Test strings
            String[] stringTests = {
                "racecar",
                "A man a plan a canal Panama",
                "hello",
                "madam",
                "12321"
            };
            
            System.out.println("--- String Tests ---");
            for (String test : stringTests) {
                boolean result = checker.isPalindromeString(test);
                System.out.println("\"" + test + "\" -> " + (result ? "PALINDROME" : "NOT PALINDROME"));
            }
            
            // Test numbers
            long[] numberTests = { 121, 1221, 12321, 123, 0, 9, 1 };
            
            System.out.println("\n--- Number Tests ---");
            for (long test : numberTests) {
                boolean result = checker.isPalindromeNumber(test);
                System.out.println(test + " -> " + (result ? "PALINDROME" : "NOT PALINDROME"));
            }
            
            System.out.println("\n========== Test Complete ==========\n");
            
        } catch (RemoteException e) {
            System.err.println("Remote error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        try {
            System.out.println("========================================");
            System.out.println("Palindrome Checker RMI Client");
            System.out.println("========================================");
            
            // Create client
            PalindromeClient client = new PalindromeClient();
            
            // Run test cases first
            client.runTestCases();
            
            // Then run interactive mode
            System.out.println("\nStarting interactive mode...");
            client.runInteractiveMode();
            
        } catch (RemoteException | NotBoundException e) {
            System.err.println("Failed to connect to server: " + e.getMessage());
            System.err.println("Make sure the PalindromeServer is running on localhost:1099");
            e.printStackTrace();
        }
    }
}
