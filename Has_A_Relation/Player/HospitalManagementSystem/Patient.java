package Has_A_Relation.Player.HospitalManagementSystem;

public class Patient {
    public String Pname;
    public int Pid;
    public String Pdiagnosis;

    public Patient(String Pname, int Pid, String Pdiagnosis) {
        this.Pname = Pname;
        this.Pid = Pid;
        this.Pdiagnosis = Pdiagnosis;
    }

    public void show() {
        System.out.println("    Patient ID: " + Pid + ", Name: " + Pname + ", Diagnosis: " + Pdiagnosis);
    }
}