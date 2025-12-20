package TeamProject;

/**
 * INHERITANCE: Cow extends Animal
 * POLYMORPHISM: Cow-specific implementations
 */
public class Cow extends Animal implements Adoptable {
    private String breed;
    private String ownerName;
    
    public Cow(String name, int age, String color, String breed) {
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
        return "Moo! Moo!";
    }
    
    @Override
    public String getType() {
        return "Cow";
    }
    
    @Override
    public String getSpecialCare() {
        return "Needs large grazing area, fresh grass, and shelter";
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