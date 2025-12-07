package Has_A_Relation.Player.HospitalManagementSystem;

public class Department {
    public String Dname;
    // AGGREGATION: Department HAS A set of Doctor objects (Doctor objects exist independently)
    public Doctor[] doc; 

    public Department(String Dname, Doctor[] doc) {
        this.Dname = Dname;
        this.doc = doc;
    }

    public void show() {
        System.out.println("\n-- Department Name: " + Dname + " --");
        for (Doctor d : doc) {
            d.show();
        }
    }
}