package OOPQuestion;
import java.util.Scanner;
// 1. Create an Interface (2 marks)
// Create an interface Payable with methods:

// double calculateSalary()
// void displayPaySlip()
interface Payable{
    public double calculateSalary();
    public void displayPaySlip();
}
// 2. Create an Abstract Class (3 marks)

// Create an abstract class Employee that implements Payable
// Add attributes: name (String), employeeId (int), baseSalary (double)
// Add a constructor to initialize these attributes
// Add an abstract method: void displayDetails()
// Add a concrete method: void showEmployeeType() that prints "Employee type will be shown by subclass"
abstract class Employee implements Payable{
    public String name;
    public int employeeId;
    public double baseSalary;
    Employee(String name, int employeeId, double baseSalary){
        this.baseSalary = baseSalary;
        this.employeeId = employeeId;
        this.name  =name;
    }
    public abstract void displayDetails();
    public void showEmployeeType(){
        System.out.println("Employee type will be shown by subclass.");
    }

}   
// 3. Demonstrate Inheritance (3 marks)

// Create two concrete classes that extend Employee:

// FullTimeEmployee with additional attribute bonus (double)
// PartTimeEmployee with additional attributes hoursWorked (int) and hourlyRate (double)


// Both classes must implement all abstract methods from parent class


// 4. Demonstrate Polymorphism (2 marks)

// Override the displayDetails() method in both classes
// Override the calculateSalary() method:

// FullTimeEmployee: salary = baseSalary + bonus
// PartTimeEmployee: salary = hoursWorked × hourlyRate


// Implement displayPaySlip() to show calculated salary

class FullTimeEmployee extends Employee{
    protected double bonus;
    public FullTimeEmployee(String name, int employeeId, double baseSalary, double bonus){
        super(name,employeeId,  baseSalary);
        this.bonus = bonus;
    }
    @Override
    public double calculateSalary(){
        
        
        double Salary  = baseSalary+bonus; 
           
            
            return Salary; 
       
    }
    @Override
    public void displayPaySlip(){
        System.out.println("----------Pay Slip-------------");
        System.out.println("Total Salary= Rs. "+calculateSalary());
        System.out.println("-------------------------------");
    }
    @Override 
    public void displayDetails(){
        System.out.println("----Full Time Employee details-----");
        System.out.println("Name:"+ name+".");
        System.out.println("employee Id:"+ employeeId+".");
        System.out.println("base Salary:"+ baseSalary+".");
        System.out.println("Bonus:"+bonus);
        System.out.println("-------------------------");
    }
    @Override 
    public void showEmployeeType(){
        System.out.println("Employee type: Full Time Emlpoyee");
    }
}
class PartTimeEmployee extends Employee{
    protected int hoursWorked;
    protected double hourlyRate;
    public PartTimeEmployee(String name, int employeeId, double baseSalary,int hoursWorked ,double hourlyRate){
        super(name,employeeId,  baseSalary);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    @Override
    public double calculateSalary(){
        
        
        double Salary  = hoursWorked*hourlyRate; 
           
            
            return Salary; 
       
    }@Override
    public void displayPaySlip(){
        System.out.println("----------Pay Slip-------------");
        System.out.println("Total Salary:"+ calculateSalary());
        System.out.println("-------------------------------");
    }
    @Override
    public void displayDetails(){
        System.out.println("----Part Time Employee Details-----");
        System.out.println("Name:"+ name+".");
        System.out.println("employee Id:"+ employeeId+".");
        System.out.println("base Salary:"+ baseSalary+".");
        System.out.println("HoursWorked"+ hoursWorked);
        System.out.println("HourlyRated:"+ hourlyRate);
        System.out.println("-----------------------------------");
    }
    @Override
    public void showEmployeeType(){
        System.out.println("Employee type: Part Time Emlpoyee");
    }
}
// 5. Main Method with Arrays and Scanner (5 marks)

// Ask user how many employees they want to enter
// Create an array of Employee type (parent reference)
// Use Scanner to take input from user:

// Ask employee type (1 for FullTime, 2 for PartTime)
// Take appropriate inputs based on employee type
// Store in array using polymorphism


// Display all employee details using a loop
// Calculate and display total salary of all employees
// Find and display the employee with highest salary

public class  EmployeemanagementSystem {
    public static void main(String[] args) {
        
    
    Scanner sc = new Scanner(System.in);
    System.out.println("How many employee you want to enter?: ");
    int size = sc.nextInt();
    Employee [] Employees  = new Employee[size];
    for (int i=0; i < size; i++){
        System.out.println("Enter details for Employee"+(i+1)+":" );
        System.out.println("Enter employee type(1-FullTime , 2-PartTime):");
        int type = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Name:");
        String name  =sc.nextLine();
        System.out.println("Enter Employee Id:");
        int empId = sc.nextInt();
        if(type==1){
            System.out.print("Enter base salary: ");
                double baseSalary = sc.nextDouble();
                
                System.out.print("Enter bonus: ");
                double bonus = sc.nextDouble();
                
                Employees[i] = new FullTimeEmployee(name, empId, baseSalary, bonus);
        }else if(type==2){
            System.out.print("Enter hourly rate: ");
                double hourlyRate = sc.nextDouble();
                
                System.out.print("Enter hours worked: ");
                int hoursWorked = sc.nextInt();
                
                double baseSalary=0.0;
                int employeeId = 0;
                Employees[i] = new PartTimeEmployee(name, employeeId, baseSalary, hoursWorked , hourlyRate);
                
            } else { 
                System.out.println("Invalid type! Creating FullTime by default.");
                Employees[i] = new FullTimeEmployee(name, empId, 130000, 20);
            }
            
        }
        System.out.println("\n=================== All Employee Details ===================\n");
        
        double totalSalary = 0;
        double highestSalary = 0;
        String highestPaidEmployee = "";
        
        for (int i = 0; i < Employees.length; i++) {
            Employees[i].displayDetails();
            Employees[i].displayPaySlip();
            System.out.println();
            
            // Calculate total salary
            double currentSalary = Employees[i].calculateSalary();
            totalSalary += currentSalary;
            
            // Find highest paid employee
            if (currentSalary > highestSalary) {
                highestSalary = currentSalary;
                highestPaidEmployee = Employees[i].name;
            }
        }
        
        // Display total and highest salary
        System.out.println("Total Salary of all employees: Rs. " + totalSalary);
        System.out.println("Highest paid employee: " + highestPaidEmployee + " with salary Rs. " + highestSalary);
        
        sc.close();
    }
}
        
    