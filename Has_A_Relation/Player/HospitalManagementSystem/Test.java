package Has_A_Relation.Player.HospitalManagementSystem;

public class Test {
    public static void main(String[] args) {
        
        // --- 1. Create 5 Patient Objects (Independent Existence) ---
        Patient p1 = new Patient("Ali", 101, "Fever");
        Patient p2 = new Patient("Sana", 102, "Dental Checkup");
        Patient p3 = new Patient("Omar", 103, "Fractured Leg");
        Patient p4 = new Patient("Noor", 104, "Skin Rash");
        Patient p5 = new Patient("Esha", 105, "Routine Checkup");
        
        // Array of all patients for grouping/reference
        Patient[] allPatients = {p1, p2, p3, p4, p5};

        // --- 2. Create 3 Doctor Objects (Composition with License, Association with Patients) ---
        // Doctor 1 (Treats P1, P2)
        Doctor doc1 = new Doctor("Dr. Hamid", "L-DENT-001", new Patient[]{p2, p5});
        
        // Doctor 2 (Treats P3, P4)
        Doctor doc2 = new Doctor("Dr. Sana", "L-ORTHO-002", new Patient[]{p3, p4});

        // Doctor 3 (Treats P1)
        Doctor doc3 = new Doctor("Dr. Omar", "L-GEN-003", new Patient[]{p1});

        
        // --- 3. Create 2 Department Objects (Aggregation with Doctors) ---
        // Department 1: Dental/General (doc1, doc3)
        Doctor[] dentalDocs = {doc1, doc3}; 
        Department dept1 = new Department("General & Dental Care", dentalDocs);

        // Department 2: Orthopedics (doc2)
        Doctor[] orthoDocs = {doc2};
        Department dept2 = new Department("Orthopedics", orthoDocs);
        
        // Array of all departments
        Department[] allDepts = {dept1, dept2};

        // --- 4. Create Hospital Object (Aggregation with Departments) ---
        Hospital shifaHospital = new Hospital("Shifa International Hospital", allDepts);
        
        // --- 5. Display All Information ---
        shifaHospital.show();
    }
}