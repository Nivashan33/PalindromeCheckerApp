import java.util.Scanner;
public class PalindromeCheckerApp {
    public static boolean isPalindrome(String str,int start,int end) {
        if(start >= end) return true;
        if(str.charAt(start)!=str.charAt(end)) return false;
        return isPalindrome(str, start+1, end-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String word = sc.nextLine();
        System.out.println(isPalindrome(word,0,word.length()-1) ? "The string is a Palindrome" : "The string is NOT a Palindrome");
    }
}