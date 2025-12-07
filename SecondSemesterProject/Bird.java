package SecondSemesterProject;

// INHERITANCE: Bird class extends Animal
// POLYMORPHISM: Implements Adoptable interface

public class Bird extends Animal implements Adoptable {
    // Additional property specific to Bird
    private boolean canFly;
    private String ownerName;
    
    // Constructor
    public Bird(String name, int age, String color, boolean canFly) {
        super(name, age, color);
        this.canFly = canFly;
        this.ownerName = "";
    }
    
    // Getter and Setter
    public boolean canFly() {
        return canFly;
    }
    
    public void setCanFly(boolean canFly) {
        this.canFly = canFly;
    }
    
    // POLYMORPHISM: Override abstract methods from Animal
    @Override
    public String getSound() {
        return "Chirp! Chirp!";
    }
    
    @Override
    public String getType() {
        return "Bird";
    }
    
    @Override
    public String getSpecialCare() {
        return "Needs clean cage and fresh water daily";
    }
    
    // POLYMORPHISM: Implement interface methods
    @Override
    public void adopt(String ownerName) {
        this.ownerName = ownerName;
        setAdopted(true);
    }
    
    @Override
    public String getAdoptionDetails() {
        if (isAdopted()) {
            return "Adopted by: " + ownerName;
        }
        return "Available for adoption";
    }
}

