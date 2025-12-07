package Practice;
import java.util.Scanner;

// 1. BLUEPRINT CLASS: Holds data for a SINGLE product
class Product {
    String name; // Single name, not an array
    int stock;   // Single stock count, not an array

    // Method to take input for THIS single product
    void inputData(Scanner sc) {
        // Fix for Scanner glitch: nextLine() is called before the main input
        // The calling method in TestProduct must handle the newline consumption.
        System.out.print("Enter name of Product: ");
        name = sc.nextLine();
        
        System.out.print("Enter stock quantity for " + name + ": ");
        // Use nextInt() for the number, but DANGER: nextInt() leaves a newline.
        stock = sc.nextInt();
        sc.nextLine(); // CONSUMES THE LEFTOVER NEWLINE character
    }

    // Method to display this single product's data
    void display(int productNumber) {
        System.out.println(productNumber + ". Product: " + name + " | Stock: " + stock);
    }
}

// 2. DRIVER CLASS: Manages the array and main program flow
class TestProduct {
    
    // Method to calculate and display the total stock
    static int aggregateStock(Product[] products) {
        int total = 0;
        for (int i = 0; i < products.length; i++) {
            // Access the 'stock' attribute of the object at index 'i'
            total += products[i].stock; 
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter how many Products: ");
        int n = sc.nextInt();
        sc.nextLine(); // FIX: Consume the newline left by sc.nextInt()
        
        // Step 1: Declare and create object array
        Product[] inventory = new Product[n]; 
        
        // Step 2: Loop to create objects and take input
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Entering details for Product " + (i + 1) + " ---");
            
            // Create the new object at the array index
            inventory[i] = new Product(); 
            
            // Call the input method on the newly created object
            inventory[i].inputData(sc); 
        }

        // Step 3: Display Report
        System.out.println("\n===== Inventory Report =====");
        for (int i = 0; i < n; i++) {
            inventory[i].display(i + 1);
        }

        // Step 4: Calculate and Display Total
        int totalStock = aggregateStock(inventory);
        System.out.println("----------------------------");
        System.out.println("Total Aggregate Stock: " + totalStock);
        
        sc.close();
    }
}