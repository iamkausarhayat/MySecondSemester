package ExceptionHandling;

import java.util.Scanner;

public class Array {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 1: Create array
        int[] arr = new int[5];

        // Step 2: Ask user to enter array values
        System.out.println("Enter 5 values one by one:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print("Enter value " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        // Step 3: Ask user for index + value
        System.out.print("\nEnter the index where you want to store a value: ");
        int index = sc.nextInt();

        System.out.print("Enter the value you want to store: ");
        int value = sc.nextInt();

        // Step 4: Try to store value at that index
        try {
            arr[index] = value; // may throw exception
            System.out.println("Value stored successfully!");
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid index! You can only use indexes 0 to 4.");
            System.out.println("Exception Type: " + e.getClass().getSimpleName());
            System.out.println("Message: " + e.getMessage());
        } 
        finally {
            System.out.println("Operation completed");
        }

        sc.close();
    }
}

