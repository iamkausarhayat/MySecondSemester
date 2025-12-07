package Practice;
// Task 2 
//  Create a class Book with: 
//  Instance variables: title, author. 
//  Static variable: count = 0. 
//  Constructor to initialize book details and increment count. 
//  Method display() to show book details. 
//  Static method showCount() to display how many books were created. 
// In main: 
//  Create 3 book objects. 
//  Display details of each. 
//  Show total number of books created using showCount().
public class Books {
    public String Title;
    public String author;
    public static int count = 0;
    public Books (String t, String a){
    Title = t;
    author =a;
    count++;
    }
    public void display(){
        System.out.println("Book Title:"+ Title+", Book Author:"+ author + ".");
    }
    public static void  showCount(){
        System.out.println("Totla books Created:"+ count);
    }
    public static void main(String[] args) {
        
    
    Books b1 = new Books("Naya Pakistan", "Imran Khan");
    Books b2 = new Books("BioGraphy", "Kausar Hayat");
    Books b3 = new Books("Journey", "Kamal saab");
    b1.display();
    b2.display();
    b3.display();
    Books.showCount();
    }
}
