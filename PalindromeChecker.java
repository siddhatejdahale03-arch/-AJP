import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Remote interface for palindrome checking service
 */
public interface PalindromeChecker extends Remote {
    
    /**
     * Checks if a string is a palindrome
     * @param str the string to check
     * @return true if palindrome, false otherwise
     * @throws RemoteException if remote communication fails
     */
    boolean isPalindromeString(String str) throws RemoteException;
    
    /**
     * Checks if a number is a palindrome
     * @param num the number to check
     * @return true if palindrome, false otherwise
     * @throws RemoteException if remote communication fails
     */
    boolean isPalindromeNumber(long num) throws RemoteException;
    
    /**
     * Gets detailed information about palindrome check
     * @param input the input (string or number as string)
     * @return detailed result message
     * @throws RemoteException if remote communication fails
     */
    String getPalindromeDetails(String input) throws RemoteException;
}
