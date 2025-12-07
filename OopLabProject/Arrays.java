package OopLabProject;
import java.util.ArrayList;
public class Arrays {
    ArrayList <String> names = new ArrayList<>();
    public Arrays(){
        names = new ArrayList<>();
        System.out.println("Names list Created");
    }
    public void addnames(String name){
        names.add(name);
        System.out.println("Name added successfully!");
    }
    public void displayName(){
        System.out.println("Total Names:"+ names.size());
        for(int i=0; i < names.size(); i++){
            
            System.out.println("-"+ names.get(i));
        }
    }
    public static void main(String[] args) {
        Arrays a1 = new Arrays();
        a1.addnames("Kausar");
        a1.addnames("Aftab");
        a1.displayName();

    }
}
