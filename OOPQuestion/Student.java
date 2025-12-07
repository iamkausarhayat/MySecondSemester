package OOPQuestion;

import java.util.Scanner;

// Create a Student class with name, rollNo, and marks as attributes. Write a method to calculate the grade based on the marks and display 
// the grade. Create multiple instances of the Student class and print their grades.
public class Student {
    public String  name;
    public double rollNo;
    public  int marks;
    public Student(){
        this.name="";
        this.marks = 0;
        this.rollNo = 0;
    }
    public Student(String name,double rollNo, int marks ){
        this.marks = marks;
        this.name = name;
        this.rollNo = rollNo;
    }

        public String grade() {
        if (marks >= 80) return "A+";
        else if (marks >= 60) return "A";
        else return "B";
    }

    
    public void  getgrade(int marks){
        if(marks >= 80){
            System.out.println(name+" got "+ marks+ " having A+ Grade." );
            System.out.println("Weldone!");
            
        }else if(marks >=60 && marks < 80){
            System.out.println(name+" got "+ marks+ " having A Grade." );
            System.out.println("Good!");
            

        }else{
            System.out.println(name+" got "+ marks+ " having B Grade." );
            System.out.println("Improve Your Self!");
            
        }
    }
        public String toString(){
        return "Student name:"+ name+
         "|| Student marks:"+ marks +
         "|| Student rollNo:"+ rollNo+
        "|| Grade :"+ grade(); 
        
        }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("how many student you want:");
        int size = sc.nextInt();
        sc.nextLine();
        Student [] students = new Student[size];
        for(int i=0; i <size; i++){
            System.out.println("Enter Student "+(i+1)+" details:");
            System.out.println("enter Student name:");
            String name = sc.nextLine();
            System.out.println("Enter roll No:");
            double rollNo = sc.nextDouble();
            System.out.println("Enter your marks:");
            int marks = sc.nextInt();
            sc.nextLine();
            students[i] = new Student(name, rollNo, marks); 
        }
        System.out.println("**********Your data**********");
        for (int i=0; i < size; i++){
            System.out.println("Student "+ (i+1)+" ." +students[i]);
            students[i].grade();
            System.out.println("****************************");
        } 
    }

}
