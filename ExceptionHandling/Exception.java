package ExceptionHandling;
//  Day 1 Homework
// Question 1: Basic Exception Handling
// Write a program that takes two integers as input from the user and performs division.
// Handle the ArithmeticException if the user tries to divide by zero. 
// Also handle InputMismatchException if the user enters non-numeric input.
// Requirements:

import java.util.Scanner;

// Use Scanner for input
// Use try-catch blocks
// Display appropriate error messages
// Program should not crash
public class Exception {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Program Start:");
        System.out.println("Enter first value:");
        int x = sc.nextInt();
        System.out.println("Enter second value:");
        int y = sc.nextInt();
        try{
            int result =x/y;
            System.out.println("Result:"+ result);
        }catch (ArithmeticException e){
            System.out.println("Error : Cannot be divided by zero");
            System.out.println("Exception Message:"+ e.getMessage());
        }
        System.out.println("Program ended...");
    }
}
