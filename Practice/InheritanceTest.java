package Practice;
class Parent{
    public void ParentDetail(){
        System.out.println("This is Parent Class");
    }
}
class child extends Parent{
    public void ChildDetail(){
        System.out.println("This is Child Class");
    }

}
public class InheritanceTest {
    public static void main(String[] args) {
         Parent p1 = new Parent();  
        child c1 = new child();    
        p1.ParentDetail();         // Parent Method
        c1.ChildDetail();         // Child Method
        c1.ParentDetail();        // Parent Metod called using child class
    }
    
}
