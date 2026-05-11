import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * Implementation of PalindromeChecker remote interface
 */
public class PalindromeCheckerImpl extends UnicastRemoteObject implements PalindromeChecker {
    
    private static final long serialVersionUID = 1L;
    
    public PalindromeCheckerImpl() throws RemoteException {
        super();
    }
    
    /**
     * Checks if a string is a palindrome (case-insensitive, ignoring spaces)
     */
    @Override
    public boolean isPalindromeString(String str) throws RemoteException {
        if (str == null || str.isEmpty()) {
            return false;
        }
        
        // Remove spaces and convert to lowercase
        String cleaned = str.replaceAll("\\s+", "").toLowerCase();
        
        // Remove non-alphanumeric characters for better palindrome checking
        cleaned = cleaned.replaceAll("[^a-z0-9]", "");
        
        // Check if palindrome
        return cleaned.equals(new StringBuilder(cleaned).reverse().toString());
    }
    
    /**
     * Checks if a number is a palindrome
     */
    @Override
    public boolean isPalindromeNumber(long num) throws RemoteException {
        // Handle negative numbers
        if (num < 0) {
            return false;
        }
        
        String numStr = String.valueOf(num);
        return numStr.equals(new StringBuilder(numStr).reverse().toString());
    }
    
    /**
     * Gets detailed information about the palindrome check
     */
    @Override
    public String getPalindromeDetails(String input) throws RemoteException {
        if (input == null || input.trim().isEmpty()) {
            return "Error: Input cannot be empty";
        }
        
        input = input.trim();
        StringBuilder result = new StringBuilder();
        
        // Try to parse as number first
        try {
            long num = Long.parseLong(input);
            boolean isPalindrome = isPalindromeNumber(num);
            result.append("INPUT: ").append(num).append("\n");
            result.append("TYPE: Number\n");
            result.append("IS PALINDROME: ").append(isPalindrome ? "YES" : "NO");
            return result.toString();
        } catch (NumberFormatException e) {
            // Not a number, treat as string
        }
        
        // Treat as string
        boolean isPalindrome = isPalindromeString(input);
        String cleaned = input.replaceAll("\\s+", "").toLowerCase();
        cleaned = cleaned.replaceAll("[^a-z0-9]", "");
        
        result.append("INPUT: ").append(input).append("\n");
        result.append("CLEANED: ").append(cleaned).append("\n");
        result.append("TYPE: String\n");
        result.append("IS PALINDROME: ").append(isPalindrome ? "YES" : "NO");
        
        return result.toString();
    }
}
