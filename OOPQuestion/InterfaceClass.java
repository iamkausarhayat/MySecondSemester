package OOPQuestion;
// Write a program to create an interface  Bank having a method named rateOfInterest.Now create two classes HBL and ABL that implement
// this interface and provide their  own interest rate of 7% and 7.5% recpectively. you have  to achieve 100% abstraction so reference
// variable must be of interface. 
interface Bank{
    public double rateOfInterest(double amount);
    public int val = 10000;
}
class HBL implements Bank{
    public double rateOfInterest(double amount){
        double interest = amount *0.07;
        double total = amount+ interest;
        System.out.println("HBL Bank (7%):");
        System.out.println("Original Amount: " + amount);
        System.out.println("Interest: " + interest);
        System.out.println("Total Amount: " + total);
        
        return total;
    }
    
}
class ABL implements Bank{
    public double rateOfInterest(double amount){
        double interest = amount*0.075;
        double total = amount + interest;
        System.out.println("ABL Bank (7.5%):");
        System.out.println("Original Amount: " + amount);
        System.out.println("Interest: " + interest);
        System.out.println("Total Amount: " + total);

        return total;
    }
}


public class InterfaceClass {
    public static void main(String[] args) {
        Bank b1 = new HBL();
        b1.rateOfInterest(100000); 


        System.out.println("---------------");
        Bank b2 = new ABL();
        b2.rateOfInterest(50000);    
        }
    }
       

