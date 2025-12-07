package Practice;
import java.util.Scanner;
public class Student {
   public String name;
   public int marks;
public void student_Detail(){
    System.out.println("Name of the Student:"+ name);
    System.out.println("Marks of the Student:"+ marks);
}
public static void main(String[] args) {
    Scanner sc =  new Scanner(System.in);
    Student s1 = new Student();
    System.out.println("Enter name of the Student:");
    s1.name = sc.nextLine();

    System.out.println("Enter Student marks:");
    s1.marks = sc.nextInt();
    System.out.println();
    s1.student_Detail();
    sc.close();
}
}
