package Practice;
// Q3: An EmployeeSalarySystem tracks employee details, calculates their salaries, and applies 
// bonuses based on performance. Different employee types include Managers, Contractors, and 
// Regular Employees. Managers receive bonuses based on team performance, regular employees 
// are paid a fixed salary, and contractors are paid based on hourly rates. 
// 1. In the EmployeeSalarySystem, how would you manage salary calculations for Managers, 
// Regular Employees, and Contractors? What would be the inheritance structure for these 
// different employee types? Use Scanner to input employee details and calculate their 
// salaries. 
// 2. How would you implement function overloading for the calculateSalary() method to 
// handle different salary structures for contractors (based on hours worked) and regular 
// employees (based on a fixed salary)? Allow user input via Scanner to determine the type 
// of employee and calculate salary accordingly. 
// 3. How would you override the calculateSalary() method for the Manager class to include 
// performance bonuses? Use Scanner to input the performance bonus and calculate the 
// final salary for managers. 
// 4. How would you calculate an employee’s salary using Scanner based on whether the 
// employee is a regular employee, manager, or contractor? The user should input the 
// employee type, base salary, bonus (if applicable), hourly rate, or hours worked, and the 
// system should display the calculated salary.
import java.util.Scanner;
 class Employee{
    protected int ID;
    protected String name;
public Employee(int ID, String name){
    this.ID = ID;
    this.name = name;
}
public double CalculateSalary(){
    return 0.0;
}
public double CalculateSalary(double fixedSalary){
    System.out.println("calculation Type: fixedSalary[]");
    return fixedSalary;
}
public double CalculateSalary(int  hourlyrate, int hourWork){
    System.out.println("Calculation Type: Hourly rate[]");
    return hourlyrate*hourWork;
}
}

class RegularEmployee extends Employee{
    public RegularEmployee(int ID, String name){
        super(ID, name);
        }
}
class Contractor extends Employee{
   public Contractor (int ID, String name){
    super(ID, name);
   }
}
class Manager extends Employee{
    public Manager(int ID, String name){
        super(ID,name);
    }
    public double CalculateSalary(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter MAnager Base salary");
        System.out.println("Manager base Salary Input:");
        double baseSalary = sc.nextDouble();
        System.out.println("Enter performance:");
        double bonus  = sc.nextDouble();
        double finalSalary = baseSalary+ bonus;
        System.out.println("Calculation type: base+Bonus"); 
        return finalSalary;
        
        
    }

    
}
public class Employees{
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.println("--- Employee Salary Calculator (Q3.4) ---");
        System.out.print("Enter Employee Type (Manager/Regular/Contractor): ");
        String type = sc.nextLine().trim();
        double calculatedSalary = 0.0;
        if (type.equalsIgnoreCase("Manager")) {
            // Manager uses the OVERRIDDEN method (Q3.3)
            Manager mgr = new Manager(3, "Manager A");
            calculatedSalary = mgr.CalculateSalary(); // Calls the overridden method
            
        } else if (type.equalsIgnoreCase("Regular")) {
            // Regular Employee uses the OVERLOADED method (Q3.2)
            RegularEmployee reg = new RegularEmployee(1, "Regular B");
            
            System.out.print("Enter Regular Employee Fixed Salary: ");
            double baseSalary = sc.nextDouble();
            
            // Calls the overloaded method with one double argument (Q3.2)
            calculatedSalary = reg.CalculateSalary(baseSalary); 
            
        } else if (type.equalsIgnoreCase("Contractor")) {
            // Contractor uses the OVERLOADED method (Q3.2)
            Contractor con = new Contractor(2, "Contractor C");
            
            System.out.print("Enter Contractor Hourly Rate: ");
            double rate = sc.nextDouble();
            System.out.print("Enter Hours Worked: ");
            
            
            // Calls the overloaded method with double and int arguments (Q3.2)
            calculatedSalary = con.CalculateSalary(rate); 
            
        } else {
            System.out.println("Invalid employee type entered.");
        }
        
        // Display the final result (Q3.4)
        if (calculatedSalary > 0.0) {
            System.out.println("\n--- Final Salary Result ---");
            System.out.printf("The calculated salary for the %s is: $%.2f%n", type, calculatedSalary);
        sc.close();   
        }
    }
}