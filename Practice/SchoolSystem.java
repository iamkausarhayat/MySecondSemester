package Practice;
// 2. Create a program for a School system using inheritance. Make a Person class with two attributes:
//  name and age, and a method introduce(). Make a Teacher class (child of Person) with a method teach(). 
// Make a Student class (child of Person) with a method study(). In the main class, create objects of 
// Teacher and Student and call their methods.
class Person{
    String name;
    int age;
    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }
    public void introduce(){
        System.out.println("Name:"+ name);
        System.out.println("Age:"+ age);
    }
}
class Teacher extends Person{
    public Teacher(String name, int age){
     super(name, age);
    }
    public void teach(){
        System.out.println( name +" having age " + age +" teach us.");
    }
}
class Student extends Person{
    public Student(String name, int age){
        super(name, age);
    }
    public void Study(){
    System.out.println(name+ " having age "+ " study them.");
    }
}
public class SchoolSystem {
    public static void main(String[] args) {
        
    
    Teacher  T1 = new Teacher("Kausar Hayat", 20);
    Student S1 = new Student("Arif", 19);
    System.out.println("---------Object of Teacher---------");
    T1.introduce();
    T1.teach();
    System.out.println("---------Object of Studet----------");
    S1.introduce();
    S1.Study(); 

    }
}
