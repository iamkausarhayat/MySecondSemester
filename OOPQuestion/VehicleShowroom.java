package OOPQuestion;
// ✅ 1) INHERITANCE Scenario

import java.util.Scanner;

// “A Vehicle Showroom”
// Ek parent class Vehicle banao jisme:

// brand

// model

// Phir do child classes:

// Bike

// Car

// Dono child classes parent ki properties inherit karein + apni ek unique property ho.
// Example: Bike → numberOfGears, Car → numberOfDoors.
class vehicle{
    public String brand;
    public String model;
    vehicle(String brand , String model){
        this.brand = brand;
        this.model = model;
    }
    @Override
    public String toString(){
        return "Brand:"+ brand+ "."+ " model:"+ model;
    }
}
    class bike extends vehicle{
    public int NoOfGear;
    bike(String brand , String model, int NoOfGear){
        super(brand, model);
        this.NoOfGear = NoOfGear;
    }
    public String toString(){
      return "Brand: "+ brand +"."+ " model:"+ model+"."+ "NoOfGear:"+ NoOfGear;
    }
}
    class car extends vehicle{
        public int NoOfDoor;
        public car(String brand, String model, int NoOfDoor){
         super(brand, model);
         this.NoOfDoor = NoOfDoor;
        }
        public String toString(){
      return "Brand: "+ brand +"."+ " model:"+ model+"."+ "NoOfDoor:"+ NoOfDoor;
    }

    }

public class VehicleShowroom {
    Scanner sc = new Scanner(System.in);
    vehicle v1 = new bike("Toyota", "2015", 2);
    
}
