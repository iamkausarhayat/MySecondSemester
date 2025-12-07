package Practice;
public class Constructor {
  int a=8;
  Constructor (int ab){
    ab = a;
  } 
  public void detail(){
    System.out.println("A:"+a);
  }   
  public static void main(String[] args) {
    Constructor c = new Constructor(3);
    c.detail();
    System.out.println("a\rr");
  }
}
