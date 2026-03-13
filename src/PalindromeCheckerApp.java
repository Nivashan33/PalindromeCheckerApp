import java.util.Scanner;
public class PalindromeCheckerApp {
    static class Node { char data; Node next; Node(char data){ this.data = data; } }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String word = sc.nextLine();
        Node head = null, tail = null;
        for (int i = 0; i < word.length(); i++) {
            Node n = new Node(word.charAt(i));
            if(head == null) head = tail = n;
            else { tail.next = n; tail = n; }
        }
        Node slow = head, fast = head;
        while(fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        Node prev = null, curr = slow;
        while(curr != null) { Node next = curr.next; curr.next = prev; prev = curr; curr = next; }
        Node first = head, second = prev;
        boolean isPalindrome = true;
        while(second != null) {
            if(first.data != second.data) { isPalindrome = false; break; }
            first = first.next; second = second.next;
        }
        System.out.println(isPalindrome ? "The string is a Palindrome" : "The string is NOT a Palindrome");
    }
}