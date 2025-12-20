
package TeamProject;

import java.io.Serializable;

/**
 * ABSTRACTION: Abstract class that defines common properties and behaviors for all animals
 * ENCAPSULATION: Private variables with public getters/setters
 * This is the parent class for all specific animal types
 */
public abstract class Animal implements Serializable {
    // ENCAPSULATION: Private variables - cannot be accessed directly
    private String name;
    private int age;
    private String color;
    private boolean isAdopted;
    
    // Constructor - initializes animal with basic properties
    public Animal(String name, int age, String color) {
        this.name = name;
        this.age = age;
        this.color = color;
        this.isAdopted = false;
    }
    
    // ENCAPSULATION: Public getter methods
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    public String getColor() {
        return color;
    }
    
    public boolean isAdopted() {
        return isAdopted;
    }
    
    // ENCAPSULATION: Public setter methods
    public void setName(String name) {
        this.name = name;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    public void setAdopted(boolean adopted) {
        isAdopted = adopted;
    }
    
    // ABSTRACTION: Abstract methods - must be implemented by child classes
    // POLYMORPHISM: Each child class will override these methods with their own implementation
    public abstract String getSound();
    public abstract String getType();
    public abstract String getSpecialCare();
}