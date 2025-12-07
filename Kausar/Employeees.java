package Kausar;
public class Employeees{
    String []name;
    int[]values;
    Employeees(String[]name, int[]values){
        this.name = name;
        this.values = values;
    }
    void detail(){
    for (int i=0; i < name.length; i++){
    System.out.println("record of "+ (i+1)+":"+ name[i]+"-"+ values[i] );

    }
    }
   public static void main(String[] args) {
    String []name = {"Ali", "Sara", "Ahmed"};
    int[] values =  {85, 90, 78};
    Employeees e1 = new Employeees(name, values);
    e1.detail();
   } 
}

