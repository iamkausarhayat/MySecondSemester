package Practice;
// // public class Animal {
// //     String name;
// //     Animal (String name){
// //         this.name  = name;
// //         System.out.println("Parent Class Constructor");
// //     }
// //     public void sound(){
// //         System.out.println("There are different types of Animals sounds");
// //     }

    
// // }
// // class Dog extends Animal{
// //     String name;
// //    Dog(String name){
// //     super(name);
// //     System.out.println("Child Class Constructor");
// //    }
// //    public void sound(){
// //     super.sound();
// //     System.out.println("Dog barking");
// //    }
// //    public static void main(String[] args) {
// //     Dog d1 = new Dog("Puppy");
// //     d1.sound();
// //    }
// // }
// interface Humans{
//     void sound();
// }
// interface Vehicle{
//     void drive();
// }
// class Car implements Humans, Vehicle{
//     public void sound(){
//         System.out.println("Car Honks");
//     }
//     public void drive(){
//         System.out.println("Car Drive");
//     }
// }
//     public class Animal{
//     public static void main(String[] args) {
//         Car c1 = new Car();
//         c1.sound();
//         c1.drive();
//     }
//     }
// To-Do Task 2: Method Overriding and Run-time Polymorphism Exercise 
// Scenario: 
// You are building an application for a Zoo Management System. There are animals of 
// different types (e.g., Lions, Elephants, and Birds). You need to model the behavior of these 
// animals using run-time polymorphism. 
// Task: 
// 1. Create an Animal superclass with a makeSound() method. 
// 2. Create subclasses (Lion, Elephant, Bird) that override the makeSound() method to 
// make sounds specific to each animal. 
// 3. In the main class, create references of type Animal for each subclass and 
// demonstrate run-time polymorphism by calling makeSound() on these references.
public class Animal{
    public void makeSound(){
    System.out.println("Animal makes Sound");
    }
}
class Lion extends Animal{ 
    public void makeSound(){
        System.out.println("Lion make sound oraaaa");
    }
}
class Elephant extends Animal{
    public void makeSound(){
        System.out.println("Elephant make sound yeyaaaa");
    }
}
class Bird extends Animal{
    public void makeSound(){
    System.out.println("Birds make sound cheeh cheeh");
    }

    public static void main(String[] args) {
        Animal A1 = new Lion();
        Animal A2 = new Elephant();
        Animal A3  = new Bird();
        A1.makeSound();
        A2.makeSound();
        A3.makeSound();
    }
}