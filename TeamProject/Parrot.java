package TeamProject;

/**
 * INHERITANCE: Parrot extends Animal
 * POLYMORPHISM: Parrot-specific behavior
 */
public class Parrot extends Animal implements Adoptable {
    private boolean canTalk;
    private String ownerName;
    
    public Parrot(String name, int age, String color, boolean canTalk) {
        super(name, age, color);
        this.canTalk = canTalk;
        this.ownerName = "";
    }
    
    public boolean canTalk() {
        return canTalk;
    }
    
    public void setCanTalk(boolean canTalk) {
        this.canTalk = canTalk;
    }
    
    @Override
    public String getSound() {
        return "Squawk! Hello!";
    }
    
    @Override
    public String getType() {
        return "Parrot";
    }
    
    @Override
    public String getSpecialCare() {
        if (canTalk) {
            return "Needs training, social interaction, and a large cage";
        }
        return "Needs fruit diet, toys, and regular cage cleaning";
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