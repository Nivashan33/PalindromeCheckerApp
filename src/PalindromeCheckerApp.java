import java.util.Scanner;
import java.util.Stack;
public class PalindromeCheckerApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String word = sc.nextLine();
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < word.length(); i++) stack.push(word.charAt(i));
        boolean isPalindrome = true;
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) != stack.pop()) {
                isPalindrome = false;
                break;
            }
        }
        System.out.println(isPalindrome ? "The string is a Palindrome" : "The string is NOT a Palindrome");
    }
}