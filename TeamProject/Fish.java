package TeamProject;

/**
 * INHERITANCE: Fish extends Animal
 * POLYMORPHISM: Fish-specific behavior implementation
 */
public class Fish extends Animal implements Adoptable {
    private String waterType;
    private String ownerName;
    
    public Fish(String name, int age, String color, String waterType) {
        super(name, age, color);
        this.waterType = waterType;
        this.ownerName = "";
    }
    
    public String getWaterType() {
        return waterType;
    }
    
    public void setWaterType(String waterType) {
        this.waterType = waterType;
    }
    
    @Override
    public String getSound() {
        return "Blub! Blub!";
    }
    
    @Override
    public String getType() {
        return "Fish";
    }
    
    @Override
    public String getSpecialCare() {
        return "Needs clean " + waterType + " tank and regular feeding";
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

    