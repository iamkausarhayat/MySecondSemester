// Q6: A company needs a Product Management System to handle various product types such as 
// Electronics, Clothing, and Groceries. The system will manage common attributes for all 
// products, calculate prices based on category, check eligibility for discounts and track the total 
// number of products. 
// 1. How would you design the Product class to store common attributes like productID, 
// name, and price? How would you store product-specific attributes such as sizes for 
// clothing and expiration date for groceries using arrays? 
// 2. How would you implement method overloading in the calculatePrice() method to 
// handle price calculations for Electronics (e.g., apply taxes), Clothing (e.g., apply 
// discounts), and Groceries (no tax or discount)? 
// 3. How would you override the displayDetails() method in each derived class to display 
// product-specific details (e.g., warranty period for Electronics, sizes for Clothing)? 
// 4. How would you use a static variable in the Product class to track the total number of 
// products in the inventory? 
// 5. How would you use conditions to check if a product is eligible for a discount? If the 
// product’s price is greater than a certain threshold, check if it qualifies for a higher or 
// lower discount. For example, products above $2000 get a 20% discount, and products 
// above $1000 get a 10% discount. Below $1000, no discount is given. 
package Kausar;
    

class Product{
    protected int ID;
    protected String name;
    protected double Price;
    protected double finalPrice;
    static int TotalProduct = 0;
    public Product(int ID, String name, double Price){
        this.ID = ID;
        this.name =name;
        this.Price = Price;
        this.finalPrice  =Price;
        Product.TotalProduct =  TotalProduct+1;
    }
    public static int GetTotalProduct(){
        return TotalProduct;
    }
    public double ProductEligibality(){
        if(this.finalPrice > 2000){
            System.out.println("20 % Discount on "+ this.name+ " which is equal to ");
            return 0.20;
        }else if(this.finalPrice > 1000){
            System.out.println("10% Discount on "+this.name + " which is equal to ");
            return 0.10;
        }else{
            System.out.println("No discount applied");
            return 0.0;
        }
    }
    public double CalculatePrice(double Price, double tex){
        double PriceWithTex = Price*(1.0+tex);
        System.out.println("Electrnic Type: Applied Tex"+ tex*100);
        return PriceWithTex;
    }
    public double CalculatePrice(double Discount,double Price,boolean IsClothing ){
        System.out.println("Clothing Type:Applied DisCount");
        
        double priceafterDiscountrate = Price* (1.0 - Discount);
        System.out.println("Clothing Type:"+ Discount*100);
        return priceafterDiscountrate;
        
    }
    public double CalculatePrice(double Price){
        System.out.println("Groceries type:No adjustment");
        return Price;
    }
    public void detail(){
        System.out.println("Common Product Details");
        System.out.println("Product ID:"+ this.ID);
        System.out.println("Product Name:"+this.name);
        System.out.println("Product BasePrice:"+ this.Price);
        System.err.println("Product FinalPrice:"+this.finalPrice );
    }

}
class Electronics extends Product{
    private int warranty;
    public Electronics (int ID, String name, double Price, int warranty){
        super(ID,name, Price);
        this.warranty = warranty;
        this.finalPrice = CalculatePrice(Price, 0.05);
    }
    public void detail(){
        super.detail();
        System.out.println("Warranty:"+this.warranty);

    }

}
class Clothing extends Product{
    private String[] availableSize = new String[3];
    public Clothing(int ID, String name, double Price, String[]availableSize){
        super(ID, name, Price);
        this.availableSize = availableSize;
        this.finalPrice = CalculatePrice (Price, 0.15, true) ;
    }
    public void detail(){
        super.detail();
        String sizeList = availableSize[0] + ", " + availableSize[1] + ", " + availableSize[2];
        System.out.println("  Available Sizes: " + sizeList + " (Product Specific)");
    }
    }
    class groceries extends Product{
        private int Expire;
        public groceries(String name, int ID, double Price, int Expire){
            super(ID, name, Price);
            this.Expire = Expire;
            this.finalPrice = CalculatePrice(120);
        }
        public void detail(){
            super.detail();
            System.out.println("Expiry date:"+this.Expire);
        }
    }
public class ProductManagementSystem{
    public static void main(String[] args) {
       String[] shirtSizes = {"S", "M", "L"};
        Electronics laptop = new Electronics(101, "High-End Laptop", 2500.0, 12);
        Clothing shirt = new Clothing(201, "Cotton T-Shirt", 50.0, shirtSizes);
        groceries milk = new groceries("milk",23,2400,2015);
        Electronics monitor = new Electronics(102, "Budget Monitor", 1500.0, 6);
        System.out.println("--- Product Details (Method Overriding Demo) ---");
        laptop.detail();
        shirt.detail();
        milk.detail();
        // 3. Demonstration of Conditional Discount Logic (Q6.5)
        System.out.println("\n--- Discount Eligibility Check (Q6.5 Conditions) ---");
        System.out.println("Product:"+laptop.name);
        double discountRate= laptop.ProductEligibality();
        System.out.printf("  Final Price after Q6.5 Discount: $%.2f%n", laptop.finalPrice * (1.0 - discountRate));
        System.out.println("\nProduct: " + monitor.name);
        double discountRate2 = monitor.ProductEligibality(); // Price > 1000
        System.out.printf("  Final Price after Q6.5 Discount: $%.2f%n", monitor.finalPrice * (1.0 - discountRate2));
        
        System.out.println("\nProduct: " + shirt.name);
        shirt.ProductEligibality(); // Price < 1000

        // 4. Track the Total Number of Products (Q6.4 Static Access)
        System.out.println("\n--- System Totals ---");
        int total = Product.GetTotalProduct();
        System.out.println("Total Number of Products in Inventory (Q6.4): " + total); 
    }
}
