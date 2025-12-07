package Practice;
// An OnlineStore system is designed to manage products, customer orders, and payments. 
// The system allows customers to browse products, add them to their cart, and place orders. Each 
// product has an ID, name, description, price, and stock quantity. When a product is ordered, its 
// stock quantity should decrease. The system needs to track how many products have been sold. 
// 1. How can you ensure that the total number of products sold is tracked across all 
// products in the system? How would you implement this to ensure the count is updated 
// whenever a product is ordered? 
// 2. How would you design a method to process an order that updates the stock quantity of 
// the products and calculates the total price for the customer? 
// 3. Encapsulation is a key aspect of protecting product information. How would you design 
// the Product class to ensure that price and stock quantity can only be updated through 
// specific methods, preventing direct modifications from outside the class? 
class Product{
    public int ID;
    public String name;
    public String des;
    public double Price;
    public  int Stock;
    static int totalsold=0;
    public Product(int ID ,String  name, String des, double Price,int  Stock){
        this.ID = ID;
        this.name = name;
        this.Stock  =Stock;
        this.des = des;
        this.Price  = Price;


    }
    public void BrowseProduct(){
        System.out.println("Product name:"+ name);
        System.out.println("Product ID:"+ ID);
        System.out.println("Product des:"+ des);
        System.out.println("Product Price:" + Price);
        System.out.println("Product Stock: "+Stock);

    }
    void reduceStock(int qty){
        if(qty <= Stock && qty>=0){
            Stock -= qty;
            totalsold += qty;
            System.out.println(qty +" "+ name+" ordered Succefully");

        }else{
        System.out.println("Not enough stock for "+name);
    }
}
    class Cart{
        Product [] ProductList;
        int count = 0;
        Cart(int size){
            ProductList  = new Product[size];
                count=0; 
        }
        void addProduct(Product p){
            if(count< ProductList.length){
                ProductList[count] = p;
                count++;
                System.out.println(p.name+ "added  to the cart!");
            }else{
              System.out.println("Your cart is full");
            }
        }
        void showCart(){
            System.out.println("Your Cart");
            for (int i=0; i <count ; i++ ){
                ProductList[i].BrowseProduct();
                System.out.println("----------------");
            }
        }
    
        void placeOrder(){
            double totalPrice= 0;
            for(int i=0; i < count; i++){
            Product p  = ProductList[i];
            p.reduceStock(1);
            totalPrice  +=Price;
            }
            System.out.println("\n💰 Total Price: " + totalPrice);
            System.out.println("🎉 Order placed successfully!");

        }
    } 
    
}
class OnlineStoreSystem {
    public static void main(String[] args) {
        Product p1 = new Product(12, "Milk", "make me happy", 40, 6);
        Product p2 = new Product(12, "bread", "make me happy", 40, 6);
        Product p3 = new Product(12, "sear", "make me happy", 40, 6);
        Product p4 = new Product(12, "lala", "make me happy", 40, 6);
        Product p5 = new Product(12, "mala", "make me happy", 40, 6);
        Product p6 = new Product(12, "jajo", "make me happy", 40, 6);
        p1.BrowseProduct();
        p2.BrowseProduct();
        p3.BrowseProduct();
        p4.BrowseProduct();
        p5.BrowseProduct();
        p6.BrowseProduct();
        Product.Cart mycart = p1.new Cart(5);
        
        mycart.addProduct(p1);
        mycart.addProduct(p6);
        mycart.addProduct(p2);
        mycart.addProduct(p3);
        mycart.addProduct(p4);
        mycart.showCart();
        mycart.placeOrder();
        System.out.println("Total product Sold Overall:"+ Product.totalsold);
    
    }
}
