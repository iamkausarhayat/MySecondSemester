package SecondSemesterProject;

// INHERITANCE: Dog class extends Animal
// POLYMORPHISM: Implements Adoptable interface

public class Dog extends Animal implements Adoptable {
    // Additional property specific to Dog
    private String breed;
    private String ownerName;
    
    // Constructor
    public Dog(String name, int age, String color, String breed) {
        super(name, age, color); // Call parent constructor
        this.breed = breed;
        this.ownerName = "";
    }
    
    // Getter and Setter for breed
    public String getBreed() {
        return breed;
    }
    
    public void setBreed(String breed) {
        this.breed = breed;
    }
    
    // POLYMORPHISM: Override abstract methods from Animal
    @Override
    public String getSound() {
        return "Woof! Woof!";
    }
    
    @Override
    public String getType() {
        return "Dog";
    }
    
    @Override
    public String getSpecialCare() {
        return "Needs daily walk and play time";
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
