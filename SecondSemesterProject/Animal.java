package SecondSemesterProject;
// Abstract class demonstrating ABSTRACTION
// This is the parent class for all animals

import java.io.Serializable;

public abstract class Animal implements Serializable {
    // ENCAPSULATION: Private variables
    private String name;
    private int age;
    private String color;
    private boolean isAdopted;
    
    // Constructor
    public Animal(String name, int age, String color) {
        this.name = name;
        this.age = age;
        this.color = color;
        this.isAdopted = false;
    }
    
    // ENCAPSULATION: Getters and Setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    public boolean isAdopted() {
        return isAdopted;
    }
    
    public void setAdopted(boolean adopted) {
        isAdopted = adopted;
    }
    
    // ABSTRACTION: Abstract methods - must be implemented by child classes
    public abstract String getSound();
    public abstract String getType();
    public abstract String getSpecialCare();
}