public class PalindromeCheckerApp {
    public static void main(String[] args) {
        String word = "madam";
        if (word.equals(new StringBuilder(word).reverse().toString())) {
            System.out.println("The string is a Palindrome");
        } else {
            System.out.println("The string is NOT a Palindrome");
        }
    }
}