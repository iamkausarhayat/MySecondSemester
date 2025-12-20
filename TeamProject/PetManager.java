package TeamProject;

import java.io.*;
import java.util.ArrayList;

/**
 * FILE HANDLING: This class manages saving and loading pet data from file
 * Requirement: "At least one file handling feature (save/load data)"
 */
public class PetManager {
    private ArrayList<Animal> pets;
    private static final String FILE_NAME = "pets_data.dat";
    
    public PetManager() {
        pets = new ArrayList<>();
        loadPets(); // Automatically load saved data when program starts
    }
    
    public void addPet(Animal pet) {
        pets.add(pet);
        savePets(); // Auto-save after adding
    }
    
    public ArrayList<Animal> getAllPets() {
        return pets;
    }
    
    public ArrayList<Animal> getAvailablePets() {
        ArrayList<Animal> available = new ArrayList<>();
        for (Animal pet : pets) {
            if (!pet.isAdopted()) {
                available.add(pet);
            }
        }
        return available;
    }
    
    /**
     * FILE HANDLING: Save all pets to file
     * Uses ObjectOutputStream to serialize ArrayList
     */
    public void savePets() {
        try {
            FileOutputStream fileOut = new FileOutputStream(FILE_NAME);
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(pets);
            out.close();
            fileOut.close();
            System.out.println("✓ Data saved successfully to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("✗ Error saving data: " + e.getMessage());
        }
    }
    
    /**
     * FILE HANDLING: Load pets from file
     * Uses ObjectInputStream to deserialize ArrayList
     */
    @SuppressWarnings("unchecked")
    public void loadPets() {
        try {
            File file = new File(FILE_NAME);
            if (file.exists()) {
                FileInputStream fileIn = new FileInputStream(FILE_NAME);
                ObjectInputStream in = new ObjectInputStream(fileIn);
                pets = (ArrayList<Animal>) in.readObject();
                in.close();
                fileIn.close();
                System.out.println("✓ Data loaded successfully from " + FILE_NAME);
                System.out.println("✓ Loaded " + pets.size() + " pets");
            } else {
                System.out.println("ℹ No previous data found. Starting fresh!");
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("ℹ No previous data found. Starting fresh!");
            pets = new ArrayList<>();
        }
    }
}