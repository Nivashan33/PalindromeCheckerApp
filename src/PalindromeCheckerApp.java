import java.util.Scanner;
public class PalindromeCheckerApp {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        String str = input.replaceAll("\\s+","").toLowerCase();
        int start=0,end=str.length()-1;
        boolean isPalindrome=true;
        while(start<end){
            if(str.charAt(start)!=str.charAt(end)){ isPalindrome=false; break; }
            start++; end--;
        }
        System.out.println(isPalindrome ? "The string is a Palindrome" : "The string is NOT a Palindrome");
    }
}