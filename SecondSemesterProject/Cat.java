package SecondSemesterProject;

// INHERITANCE: Cat class extends Animal
// POLYMORPHISM: Implements Adoptable interface

public class Cat extends Animal implements Adoptable {
    // Additional property specific to Cat
    private boolean isIndoor;
    private String ownerName;
    
    // Constructor
    public Cat(String name, int age, String color, boolean isIndoor) {
        super(name, age, color);
        this.isIndoor = isIndoor;
        this.ownerName = "";
    }
    
    // Getter and Setter
    public boolean isIndoor() {
        return isIndoor;
    }
    
    public void setIndoor(boolean indoor) {
        isIndoor = indoor;
    }
    
    // POLYMORPHISM: Override abstract methods from Animal
    @Override
    public String getSound() {
        return "Meow! Meow!";
    }
    
    @Override
    public String getType() {
        return "Cat";
    }
    
    @Override
    public String getSpecialCare() {
        return "Needs litter box and scratching post";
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