import java.util.*;
import java.util.Scanner;
public class PalindromeCheckerApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String word = sc.nextLine();
        Deque<Character> deque = new ArrayDeque<>();
        for(char ch : word.toCharArray()) deque.addLast(ch);
        boolean isPalindrome = true;
        while(deque.size() > 1) {
            if(deque.removeFirst() != deque.removeLast()) { isPalindrome = false; break; }
        }
        System.out.println(isPalindrome ? "The string is a Palindrome" : "The string is NOT a Palindrome");
    }
}