package OOPQuestion;
import java.util.Scanner;
//  Create a class Person with firstName and lastName as data members. Override the toString() 
// method to return the full name of the person. Define constructors to take appropriate parameters.
class Person {
    public String firstName;
    public String lastName;
    public Person(){
        this.firstName = "";
        this.lastName = "";
        
    }
    public Person(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }
    @Override
    public String toString(){
        return firstName+" " +lastName; 
    }
}
public class FullNname{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many members you want:");
        int size = sc.nextInt();
        sc.nextLine();
        Person [] persons = new Person[size];
        System.out.println("*****Enter first and last names*******");
        for (int i=0; i < size; i++){
            System.out.println("Enter person "+(i+1)+ ":");
            System.out.println("Enter first name:");
            String firstName = sc.nextLine();
            System.out.println("Enter last name:");
            String lastName = sc.nextLine();
            persons[i] = new Person(firstName, lastName);
        }
        System.out.println("\n========== Full Names ==========");
        for (int i = 0; i < size; i++) {
            System.out.println((i + 1) + ". " + persons[i].toString());
        }
        
        sc.close();
    }
}

    