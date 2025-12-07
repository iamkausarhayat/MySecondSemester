package OopLabProject;

class Individual {
    private String fullName;  // ✅ Encapsulation
    private int years;
    
    Individual(String fullName, int years) {
        this.years = years;
        this.fullName = fullName; 
    }
    
    // Method overloading with int parameters
    public int computeScore(int tests, int projects) {
        if(tests < 0 || projects < 0) {  // ✅ Fixed: OR instead of AND
            System.out.println("Please enter valid data");
            return 0;
        } else {
            return tests * projects;
        }
    }
    
    // Method overloading with double parameters
    public double computeScore(double tests, double projects) {
        if(tests < 0 || projects < 0) {  // ✅ Fixed: OR instead of AND
            System.out.println("Please enter valid data");
            return 0.0;
        } else {
            return tests * projects;
        }
    }
    
    public void showDetails() {
        System.out.println("Full Name: " + fullName);
        System.out.println("Years: " + years);
    }
    
    // Getters and Setters for encapsulation
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public int getYears() { return years; }
    public void setYears(int years) { this.years = years; }
}

class Learner extends Individual {
    private int specialization;  // ✅ Encapsulation
    private String[] listCourses = new String[5];
    
    Learner(String fullName, int years, int specialization) {
        super(fullName, years);
        this.specialization = specialization;
        // Initialize courses with default values
        initializeDefaultCourses();
    }
    
    // Initialize courses with default values
    private void initializeDefaultCourses() {
        listCourses[0] = "Mathematics";
        listCourses[1] = "Physics";
        listCourses[2] = "Programming";
        listCourses[3] = "Database Systems";
        listCourses[4] = "Data Structures";
    }
    
    // Method to add a course
    public void addCourse(int index, String courseName) {
        if(index >= 0 && index < 5) {
            listCourses[index] = courseName;
        }
    }
    
    // Display all courses
    public void listCourses() {  // ✅ Fixed method name conflict
        System.out.println("\n--- Course List ---");
        for(int i = 0; i < 5; i++) {
            System.out.println("Course " + (i+1) + ": " + listCourses[i]);
        }
    }
    
    @Override  // Good practice to use @Override annotation
    public void showDetails() { 
        super.showDetails();
        System.out.println("Specialization: " + this.specialization);  // ✅ Fixed typo
        listCourses();  // ✅ Reuse existing method instead of duplicating code
    }
    
    // Getters and Setters
    public int getSpecialization() { return specialization; }
    public void setSpecialization(int specialization) { this.specialization = specialization; }
}

// ✅ Fixed: Moved ReS class outside Learner (proper class structure)
class ReS extends Learner {
    private String dissertationTitle;  // ✅ Encapsulation & fixed typo
    
    ReS(String fullName, int years, int specialization, String dissertationTitle) {
        super(fullName, years, specialization);
        this.dissertationTitle = dissertationTitle;
    }
    
    // ✅ Fixed: Method name typo
    public String evaluateEligibility(int gpa) {
        System.out.println("\n--- Eligibility for Dissertation Defense ---");
        if (gpa >= 3.0) {
            if(gpa >= 3.5) {
                return "Eligible with Distinction";
            } else {
                return "Eligible";
            }
        } else {
            return "Not Eligible";
        }
    }
    
    @Override
    public void showDetails() {
        super.showDetails();
        System.out.println("Dissertation Title: " + this.dissertationTitle);
    }
    
    // Getter and Setter
    public String getDissertationTitle() { return dissertationTitle; }
    public void setDissertationTitle(String dissertationTitle) { 
        this.dissertationTitle = dissertationTitle; 
    }
}

public class Paper {
    public static void main(String[] args) {
        System.out.println("=== Testing Individual Class ===");
        Individual individual1 = new Individual("Kasuar Hayat", 5);
        
        // Integer type overloaded method
        System.out.println("Score (int): " + individual1.computeScore(5, 7));
        
        // Double type overloaded method
        System.out.println("Score (double): " + individual1.computeScore(7.1, 5.3));
        
        // Testing validation
        System.out.println("Score (negative): " + individual1.computeScore(-5, 7));
        
        individual1.showDetails();  // ✅ Fixed: Added parentheses
        
        
        System.out.println("\n=== Testing Learner Class ===");
        Learner l1 = new Learner("Aftab", 4, 2);
        
        // Optionally add custom courses
        l1.addCourse(0, "Object-Oriented Programming");
        l1.addCourse(1, "Web Development");
        
        l1.listCourses();  // ✅ Fixed: Added parentheses
        l1.showDetails();  // ✅ Fixed: Added parentheses
        
        
        System.out.println("\n=== Testing ReS Class ===");
        // ✅ Fixed: Created ReS object properly with all 4 parameters
        ReS s1 = new ReS("Saqib", 9, 3, "Machine Learning in Healthcare");
        s1.showDetails();  // ✅ Fixed: Added parentheses
        
        // Test eligibility evaluation
        System.out.println("Eligibility Status: " + s1.evaluateEligibility(3));
        System.out.println("Eligibility Status: " + s1.evaluateEligibility(2));
    }
}