package TeamProject;

/**
 * INHERITANCE: Cat extends Animal
 * POLYMORPHISM: Overrides abstract methods with Cat-specific behavior
 */
public class Cat extends Animal implements Adoptable {
    private boolean isIndoor;
    private String ownerName;
    
    public Cat(String name, int age, String color, boolean isIndoor) {
        super(name, age, color);
        this.isIndoor = isIndoor;
        this.ownerName = "";
    }
    
    public boolean isIndoor() {
        return isIndoor;
    }
    
    public void setIndoor(boolean indoor) {
        isIndoor = indoor;
    }
    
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