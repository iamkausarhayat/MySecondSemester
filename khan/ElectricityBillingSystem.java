package khan;

import java.util.Scanner;
class Customer {
    String name;
    String type;
    int units;
    Customer(String name, String type, int units) {
        this.name = name;
        this.type = type;
        this.units = units;
    }
}
class Domestic extends Customer {
    Domestic(String name, String type, int units) {
        super(name, type, units);
    }
    double calculateBill() {
        double bill = 0;
        if (units <= 100)
            bill = units * 5;
        else if (units <= 300)
            bill = units * 7;
        else
            bill = units * 10;
        return bill;
    }
}
class Commercial extends Customer {
    Commercial(String name, String type, int units) {
        super(name, type, units);
    }

    double calculateBill() {
        double bill = 0;
        if (units <= 200)
            bill = units * 8;
        else if (units <= 500)
            bill = units * 12;
        else
            bill = units * 15;
        return bill;
    }
}
public class ElectricityBillingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int highBillCount = 0;

        System.out.print("Enter number of customers: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        for (int i = 1; i <= n; i++) {
            System.out.println("\n--- Enter details for Customer " + i + " ---");
            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Type (Domestic/Commercial): ");
            String type = sc.nextLine();

            System.out.print("Units Consumed: ");
            int units = sc.nextInt();
            sc.nextLine(); 

            double totalBill = 0;

           
            if (type.equalsIgnoreCase("Domestic")) {
                Domestic d = new Domestic(name, type, units);
                totalBill = d.calculateBill();
            } else if (type.equalsIgnoreCase("Commercial")) {
                Commercial c = new Commercial(name, type, units);
                totalBill = c.calculateBill();
            } else {
                System.out.println("Invalid customer type! Skipping...");
                continue;
            }

            System.out.println("Customer: " + name);
            System.out.println("Type: " + type);
            System.out.println("Total Bill: Rs. " + totalBill);

            if (totalBill > 10000) {
                System.out.println(" Warning: High Bill! (> Rs. 10,000)");
                highBillCount++;
            }
        }

        System.out.println("\n---------------------------------");
        System.out.println("Total customers with high bills: " + highBillCount);
        System.out.println("---------------------------------");

        sc.close();
    }
}
