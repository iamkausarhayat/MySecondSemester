package Kausar;

 
 import java.util.Scanner;

class Car {
    private String carNumber;
    private String carMake;
    
    public Car(String carNumber, String carMake) {
        this.carNumber = carNumber;
        this.carMake = carMake;
    }
    
    public void show() {
        System.out.println("    Car Number: " + carNumber + ", Make: " + carMake);
    }
}
class Mobile {
    private double screenSize;
    private String color;
    
    public Mobile(double screenSize, String color) {
        this.screenSize = screenSize;
        this.color = color;
    }
    
    public void show() {
        System.out.println("    Screen Size: " + screenSize + " inches, Color: " + color);
    }
}
class Friend {
    private String name;
    private String cnic;
    private Car car;
    private Mobile mobile;
    
    public Friend(String name, String cnic, Car car, Mobile mobile) {
        this.name = name;
        this.cnic = cnic;
        this.car = car;
        this.mobile = mobile;
    }
    
    public void show() {
        
        System.out.println("Owner: " + name + " | CNIC: " + cnic);
        System.out.println("  Car Info:");
        car.show();
        System.out.println("  Mobile Info:");
        mobile.show();
        
    }
}
public class FriendsInfoSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Friend[] friends = new Friend[5];
        
        System.out.println("=== Enter Information for 5 Friends ===\n");
        
        for (int i = 0; i < 5; i++) {
            System.out.println("Friend " + (i + 1) + ":");
            
            System.out.print("Name: ");
            String name = sc.nextLine();
            
            System.out.print("CNIC: ");
            String cnic = sc.nextLine();
            
            System.out.print("Car Number: ");
            String carNum = sc.nextLine();
            
            System.out.print("Car Make: ");
            String carMake = sc.nextLine();
            
            System.out.print("Mobile Screen Size (inches): ");
            double screenSize = sc.nextDouble();
            
            System.out.print("Mobile Color: ");
            sc.nextLine(); 
            String color = sc.nextLine();
            
            friends[i] = new Friend(name, cnic, new Car(carNum, carMake), new Mobile(screenSize, color));
            System.out.println();
        }
        
        System.out.println(" Displaying All Friends' Information ");
        for (int i = 0; i < friends.length; i++) {
            friends[i].show();
        }
        
        sc.close();
    }
}   
