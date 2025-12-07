package SecondSemesterProject;

// This class handles FILE HANDLING - save and load data

import java.io.*;
import java.util.ArrayList;

public class PetManager {
    private ArrayList<Animal> pets;
    private static final String FILE_NAME = "pets_data.dat";
    
    // Constructor
    public PetManager() {
        pets = new ArrayList<>();
        loadPets(); // Load existing data when program starts
    }
    
    // Add a new pet
    public void addPet(Animal pet) {
        pets.add(pet);
        savePets(); // Save after adding
    }
    
    // Get all pets
    public ArrayList<Animal> getAllPets() {
        return pets;
    }
    
    // Get available pets (not adopted)
    public ArrayList<Animal> getAvailablePets() {
        ArrayList<Animal> available = new ArrayList<>();
        for (Animal pet : pets) {
            if (!pet.isAdopted()) {
                available.add(pet);
            }
        }
        return available;
    }
    
    // FILE HANDLING: Save pets to file
    public void savePets() {
        try {
            FileOutputStream fileOut = new FileOutputStream(FILE_NAME);
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(pets);
            out.close();
            fileOut.close();
            System.out.println("Data saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
    
    // FILE HANDLING: Load pets from file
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
                System.out.println("Data loaded successfully!");
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("No previous data found. Starting fresh!");
            pets = new ArrayList<>();
        }
    }
}
