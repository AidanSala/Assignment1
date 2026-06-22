public class Main {

    public static void main(String[] args) {

        System.out.println("Reverse: "
                + StringUtils.reverse("Algonquin"));

        System.out.println("Palindrome: "
                + StringUtils.isPalindrome("madam"));

        System.out.println("Word Count: "
                + StringUtils.wordCount(
                        "Welcome to CST8288"));

        System.out.println("Factorial of 5: "
                + MathUtils.factorial(5));

        System.out.println("Is 17 prime? "
                + MathUtils.isPrime(17));
    }
}