package Has_A_Relation.Player.HospitalManagementSystem;

public class Hospital {
    public String Hname;
    // AGGREGATION: Hospital HAS A set of Department objects (Department objects exist independently)
    public Department[] dept;

    public Hospital(String Hname, Department[] dept) {
        this.Hname = Hname;
        this.dept = dept;
    }

    public void show() {
        System.out.println("=========================================");
        System.out.println("Hospital Name: " + Hname);
        System.out.println("=========================================");
        
        for (Department d : dept) {
            d.show();
        }
        System.out.println("\n--- End of Hospital Report ---");
    }
}