package OOPQuestion;
// 1. Create an Interface(3 marks): Create an interface Borrowable with methods: void checkOut() , void returnItem()
// 2. Create an Abstract Class (3 marks) // Create an abstract class LibraryItem that implements Borrowable
// Add attributes: title (String), itemId (int)
// Add a constructor to initialize these attributes
// Add an abstract method: void displayDetails()
// Add a concrete method: void showAvailability() that prints "Item is available in library"
// 3. Demonstrate Inheritance (3 marks)
// Create two concrete classes that extend LibraryItem:
// Book with additional attribute author (String)
// Magazine with additional attribute issueNumber (int)
// Both classes must implement all abstract methods from parent class
// 4. Demonstrate Polymorphism (3 marks)
// Override the displayDetails() method in both Book and Magazine classes to display their specific information
// Implement the checkOut() and returnItem() methods from the interface in both classes with appropriate messages
// 5. Main Method (3 marks)
// Create a LibraryItem reference variable (parent reference)
// Assign it to Book object first, call all methods
// Then assign it to Magazine object, call all methods
// Demonstrate runtime polymorphism
interface Borrowable{
    public void checkOut();
    public void returnItem();
}
abstract class LibraryItem implements Borrowable{
    public String title;
    public int ItemId;
    public LibraryItem(String title, int ItemId){
        this.ItemId = ItemId;
        this.title = title;
    }
    abstract void displayDetails();
    public void showAvailability(){
        System.out.println("Item is available in library");
    }
}
class Book extends LibraryItem{
    public String author;
    
    public Book (String title, int ItemId,String author){
       
        this.author = author;
        super(title, ItemId);
    }
    @Override
    public void displayDetails(){
        System.out.println("-----Book Details------");
        System.out.println("Book author:"+ author);
        System.out.println("Book title:"+ title);
        System.out.println("Book itemid:"+ ItemId);
        System.out.println("-----------------------");
    }
    public void checkOut(){
        System.out.println("Book check out by itemId");
    }
    public void returnItem(){
        System.out.println("After id matched . return the book");
    }

}
class Magazine extends LibraryItem{
    
    public int issueNumber;
    public Magazine (String title, int ItemId, int issueNumber){
        this.issueNumber = issueNumber;
        
        super(title, ItemId);
    }
    @Override
    public void displayDetails(){
        System.out.println("-----Magazine Details------");
        System.out.println("Magazine issueNo:"+issueNumber );
        System.out.println("Book title:"+ title);
        System.out.println("Book itemid:"+ ItemId);
        System.out.println("-----------------------");
    }
    public void checkOut(){
        System.out.println("Magazine check out by itemId");
    }
    public void returnItem(){
        System.out.println("After id matched . return the Magazine");
    }
    
}
public class LibararyManagementSystem {
    public static void main(String[] args) {
        
    

    LibraryItem i1 = new Book("hello", 12, "Khan");
    LibraryItem i2 = new Magazine("World", 13, 70);
    i1.displayDetails();
    i1.checkOut();
    i1.returnItem();
    i1.showAvailability();

    i2.displayDetails();
    i2.checkOut();
    i2.returnItem();
    i2.showAvailability();
}
}
