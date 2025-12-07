package MySemesterProject;

import java.util.ArrayList;

// This class manages all pets in memory (temporary storage)
// When program closes, all data is lost
public class PetManager {
    
    // ArrayList to store pets - stored in RAM only
    private ArrayList<Animal> pets;
    
    // Constructor - creates empty list
    public PetManager() {
        pets = new ArrayList<>();  // Start with empty list every time
    }
    
    // Add a new pet to the list
    public void addPet(Animal pet) {
        pets.add(pet);
        // NO savePets() call - data stays in memory only
    }
    
    // Get all pets
    public ArrayList<Animal> getAllPets() {
        return pets;
    }
    
    // Get only pets that are not adopted yet
    public ArrayList<Animal> getAvailablePets() {
        ArrayList<Animal> available = new ArrayList<>();
        for (Animal pet : pets) {
            if (!pet.isAdopted()) {
                available.add(pet);
            }
        }
        return available;
    }
    
    // REMOVED: savePets() method - no longer saving to file
    // REMOVED: loadPets() method - no longer loading from file
}