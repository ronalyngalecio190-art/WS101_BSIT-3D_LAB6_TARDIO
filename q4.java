// Write a program to check if an input string is a palindrone (reads the same forwards and backward).
import java.util.Scanner;
public class q4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = scanner.nextLine();
        String reversed = new StringBuilder(str).reverse().toString();
        if (str.equals(reversed)) System.out.println("It's a palindrome.");
        else System.out.println("Not a palindrome.");
        scanner.close();
    }
}