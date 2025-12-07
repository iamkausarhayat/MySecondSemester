package Practice;
import java.util.Scanner;
public class StudentMarks {
    String name;
    int[] marks;
    int total;
    double average;
    
// method to input marks
void inputMarks(){
     Scanner sc = new Scanner(System.in);
     
    System.out.println("Enter Student name:");
    name = sc.nextLine();

    System.out.println("Enter no of Subjects:");
    int n = sc.nextInt();

    marks =  new int[n];
    for(int i=0; i< n; i++){
        System.out.println("Enter marks of Subject"+ (i+1)+":");
        marks[i] =sc.nextInt();
        sc.close();
    }
}
    // Method to calculate total and average
    void calculate(){
        total = 0;
        for (int i=0; i < marks.length; i++){
            total += marks[i];
        }
       average = (double)total/marks.length;
    }
    void display(){
        System.out.println("/n-----Student Report--------");
        System.out.println("name:"+name);
        
        System.out.println("Marks Obtained:");
        for(int i=0; i < marks.length;i++){
            System.out.println("Subject"+ (i+1)+":"+marks[i]);
        }
        System.out.println("Total Mraks:"+ total);
        System.out.println("Total Average:"+ average);
        
    }
    public static void main(String[] args) {
        StudentMarks s1 = new StudentMarks();
        s1.inputMarks();
        s1.calculate();
        s1.display();
        
    }
    }

