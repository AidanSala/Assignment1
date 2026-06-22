
/**
 * Utility class for mathematical operations.
 */
public class MathUtils {

    /**
     * Calculates factorial of a number.
     * @param n Input number
     * @return factorial value
     */
    public static long factorial(int n) {

        if (n < 0) {
            throw new IllegalArgumentException(
                    "Number cannot be negative");
        }

        long result = 1;

        for (int i = 1; i <= n; i++) {
            result *= i;
        }

        return result;
    }

    /**
     * Checks if a number is prime.
     * @param n Input number
     * @return true if prime, false otherwise
     */
    public static boolean isPrime(int n) {

        if (n <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {

            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }
}