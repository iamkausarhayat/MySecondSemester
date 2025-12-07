package Practice;
public class Students {
    String name;
    int age;


    public static void main(String[] args) {
    Students []s1 = new Students[2];
    s1[0] = new Students();
    s1[1] = new Students();
    s1[0].name=  "Ali";
    s1[1].age =23;
    s1[1].name = "raja";
    s1[1].age = 123;
    
    for(int i=0; i < s1.length; i++){
        System.out.println(s1[i].name+" scored "+s1[i].age);
    }

    
   
    
} 
}
