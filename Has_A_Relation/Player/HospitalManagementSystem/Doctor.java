package Has_A_Relation.Player.HospitalManagementSystem;

public class Doctor {
    public String DOname;
    // COMPOSITION: The license object is created within the Doctor constructor.
    public MedicalLicense ML;
    // ASSOCIATION: Doctor treats multiple patients (reference to Patient objects).
    public Patient[] patients;

    public Doctor(String DOname, String licenseID, Patient[] patientsTreated) {
        this.DOname = DOname;
        // COMPOSITION: Creation of MedicalLicense object (dependent existence)
        this.ML = new MedicalLicense(licenseID);
        // ASSOCIATION: Reference to Patient objects (independent existence)
        this.patients = patientsTreated;
    }

    public void show() {
        System.out.println("    Doctor Name: " + DOname);
        ML.licenseShow(); // Display License (Composition)
        
        // Display Patients (Association)
        System.out.println("    --- Patients Treated ---");
        for (Patient p : patients) {
            p.show(); 
        }
        System.out.println("    ------------------------");
    }
}