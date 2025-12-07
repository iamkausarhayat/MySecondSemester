package OOPQuestion;
//  Build an employee system where:

// Base class Employee with basic info (name, ID, salary)
// Derived classes: Manager, Developer, Intern
// Encapsulate salary details with private fields
// Interface Bonus for employees eligible for bonuses
// Managers and Developers get bonuses, but Interns don't
interface Bonus{
    public double calculateBonus();
}
public class Employee {
    public String n;
    public int ID;
    private double S;
    Employee(String n, int ID, double S){
     this.ID = ID;
     this.S = S;
     this.n = n;
    }
    public double getSalary(){
        return S;
    }
    public void setSalary(double S){
        this.S = S;
    }

    public void Detail(){
        System.out.println("----------");
        System.out.println("Name:"+ n);
        System.out.println("ID:"+ID);
        System.out.println("Salary:"+getSalary());
        System.out.println("----------");
    }
    public static void main(String[] args) {
        Employee e =  new Employee("Kausar ", 12, 12000);
        e.Detail();
        Manager m = new Manager("Aftab", 13, 150000);
        System.out.println("Bonus:"+ m.calculateBonus());
        m.Detail();
        Developer d  =new Developer("yasir", 20, 500);
        System.out.println("Bonus:"+ m.calculateBonus());
        d.Detail();
        intern i = new intern("Khalid", 90, 4567);
        i.Detail();
    }
}
class Manager extends Employee implements Bonus{
    public Manager (String n, int ID, double S){
        super(n,ID,S);
    }
    public double  calculateBonus(){
        System.out.println("Manager Bonus:Eligible for bonus");
        return getSalary()*0.20;
    }
    public void Detail(){
        System.out.println("------------");
        System.out.println("Name:"+ n);
        System.out.println("ID:"+ID);
        System.out.println("Salary:"+getSalary());
        System.out.println("-----------");
    }
}
    class Developer extends Employee implements Bonus{
        public Developer (String n, int ID, double S){
        super(n,ID,S);
    }
    public double  calculateBonus(){
        System.out.println("Developer Bonus:Eligible for bonus");
        return getSalary()*0.15;
    }
    public void Detail(){
        System.out.println("------------");
        System.out.println("Name:"+ n);
        System.out.println("ID:"+ID);
        System.out.println("Salary:"+getSalary());
        System.out.println("-----------");
    }
    }

    class intern extends Employee{
        public intern (String n, int ID, double S){
        super(n,ID,S);
    }
    
    public void Detail(){
        System.out.println("------------");
        System.out.println("Name:"+ n);
        System.out.println("ID:"+ID);
        System.out.println("Salary:"+getSalary());
        System.out.println("-----------");
    }
    }

