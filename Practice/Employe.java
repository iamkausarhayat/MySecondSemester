package Practice;
// Task 1 
//  Create a class Employee with: 
//  Instance variables: id, name. 
//  Static variable: companyName = "TechSoft". 
//  Constructor to initialize employees. 
//  Method display() to print employee details. 
//  Static method changeCompany(String newName) to update company name. 
// In main: 
//  Create 2–3 employees. 
//  Print details. 
//  Change company name once (using static method). 
//  Print details again → observe that all employees’ company name changed.

public class Employe {
    public int id;
    public String name;
    static String Company_Name ="TechSoft"; 
    public Employe(int id, String name){
        this.id = id;
        this.name = name;
        
    }
    public void display(){
        System.out.println("ID:"+ id+", Name:"+name+", Company Name:"+Company_Name+".");
    }
    public static void changeCompany(String newCom){
    Company_Name = newCom;
    }
    public static void main(String[] args) {
        Employe e1 = new Employe(1, "Ali");
        Employe e2 = new Employe(2, "Khalid");
        Employe e3 = new Employe(3, "kausar Hayat Ceo");
        System.out.println("Names before the company name change");
        e1.display();
        e2.display();
        e3.display();
        System.out.println("After Company name change");
        Employe.changeCompany("Amazon");
        System.out.println();
        e1.display();
        e2.display();
        e3.display();
    }
}
