/**
 * Utility class for String operations.
 */
public class StringUtils {

    /**
     * Reverses a string.
     * @param text Input string
     * @return Reversed string
     */
    public static String reverse(String text) {
        return new StringBuilder(text).reverse().toString();
    }

    /**
     * Checks if a string is a palindrome.
     * @param text Input string
     * @return true if palindrome, false otherwise
     */
    public static boolean isPalindrome(String text) {
        String cleaned = text.replaceAll("\\s+", "").toLowerCase();
        return cleaned.equals(reverse(cleaned));
    }

    /**
     * Counts words in a sentence.
     * @param text Input string
     * @return Number of words
     */
    public static int wordCount(String text) {

        if (text == null || text.trim().isEmpty()) {
            return 0;
        }

        return text.trim().split("\\s+").length;
    }
}