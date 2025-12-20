package TeamProject;

/**
 * ABSTRACTION: Interface that defines contract for adoptable animals
 * Any class implementing this interface must provide these methods
 */
public interface Adoptable {
    void adopt(String ownerName);
    String getAdoptionDetails();
}

    