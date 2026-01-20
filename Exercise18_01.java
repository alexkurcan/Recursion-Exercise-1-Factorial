/**
 * Name: Exercise18_01.java
 * Purpose: To compute a factorial using recursion while supporting very large numbers.
 * Programmer: Alex Kurcan
 * Date: 01/20/2026
 */

import java.math.BigInteger;
import java.util.Scanner;

/**
 * Exercise 18.1: Compute factorial using recursion with BigInteger
 * 
 * Using the BigInteger class, you can find the factorial for a large number.
 * Implement the factorial method using recursion.
 * Prompt the user to enter an integer and display its factorial.
 * 
 * Example: 100! is a huge number with 158 digits!
 * 
 * @author Your Name
 */
public class Exercise18_01 {
    
    /**
     * Recursive factorial method using BigInteger
     * 
     * Base case: if n equals 0, return 1
     * Recursive case: return n * factorial(n - 1)
     * 
     * @param n the number to compute factorial for
     * @return n! as a BigInteger
     */
    public static BigInteger factorial(BigInteger n) {
        // Base case: 0! = 1
        if (n.equals(BigInteger.ZERO)) {
            return BigInteger.ONE;
        }
        
        // Recursive case: n! = n * (n-1)!
        return n.multiply(factorial(n.subtract(BigInteger.ONE)));
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter a non-negative integer: ");
        int number = input.nextInt();
        
        // Convert to BigInteger
        BigInteger n = new BigInteger(String.valueOf(number));
        
        // Calculate factorial
        BigInteger result = factorial(n);
        
        // Display result
        System.out.println(number + "! = " + result);
        
        input.close();
    }
}
