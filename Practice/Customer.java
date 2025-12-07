package Practice;
// 25. Create a class Customer with name, address, and phone as attributes.
//  Implement polymorphism by overriding methods in a subclass VIPCustomer to apply discounts 
// for VIP customers.
public class Customer {
    private String name;
    private String  address;
    private String phone;
    public Customer(String name, String address, String phone){
        this.name = name;
        this.address = address;
        this.phone = phone;
    }
    public void Customer_Details(){
        System.out.println("Customer name:"+ name);
        System.out.println("Customer Address:"+ address);
        System.out.println("Customer Phone"+ phone);
    }
    public double CalculatePrice(double Price){
        return Price;
    }
}
class VIPCustomer extends Customer{
    private double discountRate;

    public VIPCustomer(String name, String address, String phone , double discountRate){
        super(name,address,phone);
        this.discountRate = discountRate;
    }
    public double CalculatePrice(double Price){
        double discount = Price*(discountRate/100);
        return Price - discount;
    }
    public void VIPCustomerDetails(){
        Customer_Details();
        System.out.println("VIP  Dicount Rate:"+ discountRate+"%");
    }
}
class CustomerTest{
    public static void main(String[] args) {
        Customer c1 = new Customer("Afaq", "Street 2A - Dhokala Khan", "0332 4716564");
        c1.CalculatePrice(3555);
        c1.Customer_Details();
        VIPCustomer  c2  = new VIPCustomer("KAusar Hayat", "I-8 Markez ", ")332 4919274", 50);
        c2.CalculatePrice(400);
        c2.VIPCustomerDetails();
    }
}

