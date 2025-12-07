package Has_A_Relation.Player.HospitalManagementSystem;

// Composition: License cannot exist without a Doctor (created inside Doctor)
public class MedicalLicense {
    public String licenseID;

    public MedicalLicense(String licenseID) {
        this.licenseID = licenseID;
    }

    public void licenseShow() {
        System.out.println("        License ID: " + licenseID);
    }
}