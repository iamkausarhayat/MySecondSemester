package TeamProject;

/**
 * INHERITANCE: Bird extends Animal
 * POLYMORPHISM: Different implementation of abstract methods
 */
public class Bird extends Animal implements Adoptable {
    private boolean canFly;
    private String ownerName;
    
    public Bird(String name, int age, String color, boolean canFly) {
        super(name, age, color);
        this.canFly = canFly;
        this.ownerName = "";
    }
    
    public boolean canFly() {
        return canFly;
    }
    
    public void setCanFly(boolean canFly) {
        this.canFly = canFly;
    }
    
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
