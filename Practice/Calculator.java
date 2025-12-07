package Practice; 
 public class Calculator {
   int a;
   int b;
   Calculator(){

   }
   public int add(int a , int b){
    return a+b;
    }
    public float  multiply(float a, float b){
        return a*b;
    }
    class TestApp{
    public static void main(String[] args) {
        Calculator c1 = new Calculator();
        c1.a = 100;
        c1.b = 127;
        System.out.println("Addition of "+ c1.a+ " and "+ c1.b+ " is:"+ c1.add(c1.a, c1.b));
        System.out.println("Multiplication of "+ c1.a+ " and "+ c1.b+ " is:"+ c1.multiply(c1.a, c1.b));
    }
   } 
}

