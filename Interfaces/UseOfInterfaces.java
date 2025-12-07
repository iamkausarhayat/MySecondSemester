package Interfaces;
 interface GeomatricShape{
        double PI = 3.14159;
        double calculateArea();   
        double calculatePerimeter();
    }

class Circle implements GeomatricShape{
   private double radius;
   public  Circle(double radius){
    this.radius = radius;
   }
   public double calculateArea(){
    return Math.PI *radius*radius;
   }
   public double calculatePerimeter(){
    return 2*Math.PI*radius;
   }
}

public class UseOfInterfaces {  
    public static void main(String[] args) {
        GeomatricShape  c1 = new Circle(5.0);
        System.out.println("Circle Area:"+ c1.calculateArea());
        System.out.println("Circle perimeter:"+ c1.calculatePerimeter());
    }
}


 


    

