package Practice;
public class Employee{
  private int id;
  private String name;
  public  String cname;
  private float salary;
  public Employee( ){
   
  }
  public int getId(){
   return id;
  }
  public String getName(){
   return name;
  }
  public float getsalary(){
   return salary;
  }
  public void setId(int Id){
   id = Id;
  }
  public void setName(String n){
   name = n;
  }
  public void setSalery(float s){
   if(s>0 ){
      salary = s;

   }else{
      System.out.println("Invalid salary: Salary must be greater than 0");
   }
  }
  public  void giveBonus(double amount){
   salary += amount;
   
   }
   public void DisplayEmployeeInfo(){
      System.out.println("Employee ID:"+ id + ", Employee name:"+ name + ", Employee Salary:"+ salary+ " , Employee Company Name:"+ cname);
   }
   public static void main(String[] args) {
      Employee e1 = new Employee();
      Employee e2  = new Employee();
      e1.id = 12;
      e1.name = "Kausar Hayat";
      e1.cname = "Amazon";
      e1.salary = 50000;
      e1.DisplayEmployeeInfo();
      System.out.println("After bonus salary");
      e1.giveBonus(10000);
      e1.DisplayEmployeeInfo();
      e2.id = 13;
      e2.name  = "Aftab rehman";
      e2.salary = 4000;
      e2.cname =  "Google";
      e2.DisplayEmployeeInfo();
      System.out.println("After bonus salary");
      e2.giveBonus(1200);
      e2.DisplayEmployeeInfo();
   }
  }
