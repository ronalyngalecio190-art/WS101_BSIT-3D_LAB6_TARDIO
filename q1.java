// Write a program that use the Scanner class and the newer IO class to read a user's name and age, then print a personalized greeting.

import java.util.Scanner;

public class q1 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter your name: ");
            String name = scanner.nextLine();
            System.out.print("Enter your age: ");
            int age = scanner.nextInt();
            System.out.println("Hello, " + name + "! You're " + age + " years old.");
        }
    }
}