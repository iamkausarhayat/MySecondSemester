package Practice;
//  Task 1: Student Registration System 
// Scenario: 
// The university is developing a registration system. Each student has an ID, Name, and Age. For 
// privacy and correctness: 
//  The data should be private. 
//  It should only be changed via public setters and retrieved via public getters. 
//  Age must always be greater than 0. 
//  showStudentInfo() → displays all student details in a forma ed way. 
//  isAdult() → returns true if the student’s age is 18 or above, otherwise false.
public class StudentRegistrationSystem {
   private int id;
   private String name;
   private int age;
   public int getId(){
   return id;    
   }
   public void setId( int id){
    this.id = id;
   }
   public String getName(){
    return name;
   }
   public void setName( String name){
   this.name =name;
   }
   public int getAge(){
    return age;
   }
   public void setAge(int age){
    if(age>0){
        this.age = age;
        
        }else{
            System.out.println("Invalid age: Age must be greater than 0");
        }
   }
   public boolean isAdult(){
    return age>= 18;
   }
   public void showInfo(){
    System.out.println("Student Id:"+ getId()+ ", Student Name:"+ getName()+" , Student age:"+ getAge()+ ", Is Adult:"+ isAdult()+ ".");
}
public static void main(String[] args) {
    StudentRegistrationSystem s1 = new StudentRegistrationSystem();
    StudentRegistrationSystem s2 = new StudentRegistrationSystem();
    StudentRegistrationSystem s3 = new StudentRegistrationSystem();
    s1.setId(12);
    s1.setAge(17);
    s1.setName("Ali");

    s2.setId(13);
    s2.setAge(20);
    s2.setName("Kausar");

    s3.setAge(-2);
    s3.setId(14);
    s3.setName("Lala");

    s1.showInfo();
    s2.showInfo();
    s3.showInfo();
}
}
