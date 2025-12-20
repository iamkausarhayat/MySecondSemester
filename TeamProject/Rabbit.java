package TeamProject;

/**
 * INHERITANCE: Rabbit extends Animal
 * POLYMORPHISM: Rabbit-specific implementations
 */
public class Rabbit extends Animal implements Adoptable {
    private String breed;
    private String ownerName;
    
    public Rabbit(String name, int age, String color, String breed) {
        super(name, age, color);
        this.breed = breed;
        this.ownerName = "";
    }
    
    public String getBreed() {
        return breed;
    }
    
    public void setBreed(String breed) {
        this.breed = breed;
    }
    
    @Override
    public String getSound() {
        return "Squeak! Squeak!";
    }
    
    @Override
    public String getType() {
        return "Rabbit";
    }
    
    @Override
    public String getSpecialCare() {
        return "Needs fresh vegetables, hay, and a clean hutch";
    }
    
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