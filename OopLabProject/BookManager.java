package OopLabProject;

import java.util.ArrayList;

// Question 1: Basic ArrayList Practice
// Create a class called BookManager that:

// Has an ArrayList to store book titles (String)
// Has a constructor that initializes the ArrayList
// Has a method addBook(String title) to add books
// Has a method showAllBooks() to print all books
// Test it in main method by adding 3 books
public class BookManager {
 ArrayList <String> titles = new ArrayList<>();
 public BookManager(){
    titles = new ArrayList<>();
 }   
 public void addbook(String title){
    titles.add(title);
    System.out.println("Added Successfully!");
 }
    public void showAllBooks(){
    System.out.println("Total BooK titles:"+ titles.size());
    for(int i=0; i < titles.size(); i++){
       System.out.println("-"+ titles.get(i));
    }

}
    public static void main(String[] args) {
    BookManager m1 = new BookManager();
    m1.addbook("Rich dad");
    m1.addbook("World"); 
    m1.showAllBooks();   
    }
}
