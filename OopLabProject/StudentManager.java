package OopLabProject;
import java.util.ArrayList;


    class Student {
    private String name;
    private int rollNumber;

    public Student (String name , int rollNumber){
        this.name =  name;
        this.rollNumber = rollNumber;
    }

    public String getName(){
     return name;
    }

    public int getRollNumber(){
    return rollNumber;
    }

    public void setName(){
        this.name=  getName();
    }

    public void setRollNumber(){
        this.rollNumber = getRollNumber();
    }

    public String toString(){
     return rollNumber+" Name:"+ name;   
    }
}

public class StudentManager {
    private ArrayList<Student> students;

    public StudentManager(){
    students = new ArrayList<>();
    System.out.println("Student Manager initialized!");
    }

    public void addstudent(Student s){
        students.add(s);
        System.out.println("Added :"+ s);
    }

    public void showAllStudents(){
        System.out.println("----All Students ------");
        
        for(int i=0; i < students.size(); i++){
            System.out.println("-"+ students.get(i));
        }
        System.out.println("Total Students:"+ students.size());
    }

public static void main(String[] args) {
    StudentManager manager  = new StudentManager();
    Student s1 = new Student("Kausar ", 1233);
    Student s2 = new Student("Aftab", 12333);
    Student s3 = new Student("Saqib", 12222);
    manager.addstudent(s1);
    manager.addstudent(s2);
    manager.addstudent(s3);
    manager.showAllStudents();

   }   
}

