package Practice;
// Create a class called Book with the following data members: 
// o title (String) 
// o author (String) 
// o price (double) 
//  Add a default constructor (empty). 
//  Add a method printInfo() that prints the book details. 
//  In main: 
// 1. Create two Book objects using the default constructor. 
// 2. Assign values to their data members using the dot operator. 
// 3. Call printInfo() for both. 
// Expected Output Example: 
// Title: Java Basics, Author: John Smith, Price: 500.0 
// Title: Python for Beginners, Author: Ali Khan, Price: 350.0 
public class Book {
   public String title;
   public String author;
   public double price;
   public Book(){

   }
   public void printInfo(){
    System.out.println("Book Title:"+title);
    System.out.println("Book Author:"+author);
    System.out.println("book Price Rs:"+price);
   }
   public static void main(String[] args) {
    Book b1 = new Book();
    Book b2 = new Book();
    b1.title = "Java Basics";
    b1.author = "John Smith";
    b1.price =  500.0 ;
    b1.printInfo();

    b2.title  = "Python for Beginners";
    b2.author = "Ali Khan";
    b2.price =  350.0;
    b2.printInfo(); 
   }

    }
