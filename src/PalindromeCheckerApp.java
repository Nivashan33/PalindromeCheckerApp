import java.util.Scanner;
import java.util.Stack;
class PalindromeChecker {
    public boolean checkPalindrome(String input){
        String str=input.replaceAll("\\s+","").toLowerCase();
        Stack<Character> stack=new Stack<>();
        for(char ch:str.toCharArray()) stack.push(ch);
        for(char ch:str.toCharArray()) if(stack.pop()!=ch) return false;
        return true;
    }
}
public class PalindromeCheckerApp{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        PalindromeChecker checker = new PalindromeChecker();
        System.out.println(checker.checkPalindrome(input) ? "The string is a Palindrome" : "The string is NOT a Palindrome");
    }
}