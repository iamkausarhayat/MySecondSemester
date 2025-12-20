package TeamProject;

/**
 * INHERITANCE: Dog extends Animal (inherits all properties and methods)
 * POLYMORPHISM: Overrides abstract methods from Animal class
 * INTERFACE IMPLEMENTATION: Implements Adoptable interface
 */
public class Dog extends Animal implements Adoptable {
    private String breed;
    private String ownerName;
    
    public Dog(String name, int age, String color, String breed) {
        super(name, age, color); // Call parent constructor
        this.breed = breed;
        this.ownerName = "";
    }
    
    public String getBreed() {
        return breed;
    }
    
    public void setBreed(String breed) {
        this.breed = breed;
    }
    
    // POLYMORPHISM: Method overriding - Dog's specific sound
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
    
    // INTERFACE IMPLEMENTATION: Adoptable methods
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
