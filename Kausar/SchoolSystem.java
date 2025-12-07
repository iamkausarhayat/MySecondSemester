package Kausar;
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
        System.out.println( name +" having age " + age +" teach students.");
    }
}
class Student extends Person{
    public Student(String name, int age){
        super(name, age);
    }
    public void Study(){
    System.out.println(name+ " having age "+ age +" studies at school.");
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

