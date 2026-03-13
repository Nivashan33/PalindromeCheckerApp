import java.util.*;
interface PalindromeStrategy{ boolean isPalindrome(String input);}
class StackStrategy implements PalindromeStrategy{
    public boolean isPalindrome(String input){
        String str=input.replaceAll("\\s+","").toLowerCase();
        Stack<Character> stack=new Stack<>();
        for(char ch:str.toCharArray()) stack.push(ch);
        for(char ch:str.toCharArray()) if(stack.pop()!=ch) return false;
        return true;
    }
}
class DequeStrategy implements PalindromeStrategy{
    public boolean isPalindrome(String input){
        String str=input.replaceAll("\\s+","").toLowerCase();
        Deque<Character> deque=new ArrayDeque<>();
        for(char ch:str.toCharArray()) deque.addLast(ch);
        while(deque.size()>1) if(deque.removeFirst()!=deque.removeLast()) return false;
        return true;
    }
}
class PalindromeChecker{
    private PalindromeStrategy strategy;
    public void setStrategy(PalindromeStrategy strategy){this.strategy=strategy;}
    public boolean check(String input){return strategy.isPalindrome(input);}
}
public class PalindromeCheckerApp{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a string: "); String input=sc.nextLine();
        System.out.println("Choose strategy: 1-Stack,2-Deque");
        int choice=sc.nextInt(); sc.nextLine();
        PalindromeChecker checker=new PalindromeChecker();
        switch(choice){
            case 1: checker.setStrategy(new StackStrategy()); break;
            case 2: checker.setStrategy(new DequeStrategy()); break;
            default: checker.setStrategy(new StackStrategy());
        }
        System.out.println(checker.check(input) ? "The string is a Palindrome" : "The string is NOT a Palindrome");
    }
}