package MySemesterProject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PetAdoptionGUI {
    private PetManager petManager;
    private JFrame mainFrame;
    
    // Constructor - now directly opens main window
    public PetAdoptionGUI() {
        petManager = new PetManager();
        createMainWindow();  // Directly open main window (no splash)
    }

    // CREATE MAIN WINDOW
    private void createMainWindow() {
        mainFrame = new JFrame("Pet Adoption Center");
        mainFrame.setSize(700, 500);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setLayout(new BorderLayout());
        
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(74, 144, 226));
        headerPanel.setPreferredSize(new Dimension(700, 80));
        JLabel headerLabel = new JLabel("Pet Adoption Center");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 28));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);
        
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(4, 1, 10, 15));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(30, 100, 30, 100));
        centerPanel.setBackground(Color.WHITE);
        
        JButton addPetBtn = createStyledButton("Add New Pet", new Color(46, 204, 113));
        addPetBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openAddPetWindow();
            }
        });
        
        JButton viewPetsBtn = createStyledButton("View All Pets", new Color(52, 152, 219));
        viewPetsBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openViewPetsWindow();
            }
        });
        
        JButton adoptPetBtn = createStyledButton("Adopt a Pet", new Color(241, 196, 15));
        adoptPetBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openAdoptPetWindow();
            }
        });
        
        JButton exitBtn = createStyledButton("Exit", new Color(231, 76, 60));
        exitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int choice = JOptionPane.showConfirmDialog(
                    mainFrame,
                    "Are you sure you want to exit?",
                    "Confirm Exit",
                    JOptionPane.YES_NO_OPTION
                );
                if (choice == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
        
        centerPanel.add(addPetBtn);
        centerPanel.add(viewPetsBtn);
        centerPanel.add(adoptPetBtn);
        centerPanel.add(exitBtn);
        
        mainFrame.add(headerPanel, BorderLayout.NORTH);
        mainFrame.add(centerPanel, BorderLayout.CENTER);
        mainFrame.setVisible(true);
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
    
    private void openAddPetWindow() {
        JDialog addDialog = new JDialog(mainFrame, "Add New Pet", true);
        addDialog.setSize(450, 400);
        addDialog.setLocationRelativeTo(mainFrame);
        addDialog.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel typeLabel = new JLabel("Pet Type:");
        String[] types = {"Dog", "Cat", "Bird"};
        JComboBox<String> typeCombo = new JComboBox<>(types);
        
        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();
        
        JLabel ageLabel = new JLabel("Age:");
        JTextField ageField = new JTextField();
        
        JLabel colorLabel = new JLabel("Color:");
        JTextField colorField = new JTextField();
        
        JLabel extraLabel = new JLabel("Breed:");
        JTextField extraField = new JTextField();
        
        typeCombo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selected = (String) typeCombo.getSelectedItem();
                if (selected.equals("Dog")) {
                    extraLabel.setText("Breed:");
                } else if (selected.equals("Cat")) {
                    extraLabel.setText("Indoor (yes/no):");
                } else {
                    extraLabel.setText("Can Fly (yes/no):");
                }
            }
        });
        
        formPanel.add(typeLabel);
        formPanel.add(typeCombo);
        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(ageLabel);
        formPanel.add(ageField);
        formPanel.add(colorLabel);
        formPanel.add(colorField);
        formPanel.add(extraLabel);
        formPanel.add(extraField);
        
        JPanel buttonPanel = new JPanel();
        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");
        
        saveBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String type = (String) typeCombo.getSelectedItem();
                    String name = nameField.getText();
                    int age = Integer.parseInt(ageField.getText());
                    String color = colorField.getText();
                    String extra = extraField.getText();
                    
                    if (name.isEmpty() || color.isEmpty() || extra.isEmpty()) {
                        JOptionPane.showMessageDialog(addDialog, "Please fill all fields!");
                        return;
                    }
                    
                    Animal newPet = null;
                    if (type.equals("Dog")) {
                        newPet = new Dog(name, age, color, extra);
                    } else if (type.equals("Cat")) {
                        boolean isIndoor = extra.equalsIgnoreCase("yes");
                        newPet = new Cat(name, age, color, isIndoor);
                    } else {
                        boolean canFly = extra.equalsIgnoreCase("yes");
                        newPet = new Bird(name, age, color, canFly);
                    }
                    
                    petManager.addPet(newPet);
                    JOptionPane.showMessageDialog(addDialog, "Pet added successfully!");
                    addDialog.dispose();
                    
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(addDialog, "Please enter valid age!");
                }
            }
        });
        
        cancelBtn.addActionListener(e -> addDialog.dispose());
        
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        addDialog.add(formPanel, BorderLayout.CENTER);
        addDialog.add(buttonPanel, BorderLayout.SOUTH);
        addDialog.setVisible(true);
    }
    
    private void openViewPetsWindow() {
        JDialog viewDialog = new JDialog(mainFrame, "All Pets", true);
        viewDialog.setSize(600, 400);
        viewDialog.setLocationRelativeTo(mainFrame);
        
        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        StringBuilder sb = new StringBuilder();
        sb.append("============================================================\n");
        sb.append("                    ALL PETS IN CENTER\n");
        sb.append("============================================================\n\n");
        
        if (petManager.getAllPets().isEmpty()) {
            sb.append("No pets available yet.\n");
        } else {
            for (Animal pet : petManager.getAllPets()) {
                sb.append("Type: ").append(pet.getType()).append("\n");
                sb.append("Name: ").append(pet.getName()).append("\n");
                sb.append("Age: ").append(pet.getAge()).append(" years\n");
                sb.append("Color: ").append(pet.getColor()).append("\n");
                sb.append("Sound: ").append(pet.getSound()).append("\n");
                sb.append("Care: ").append(pet.getSpecialCare()).append("\n");
                
                if (pet instanceof Adoptable) {
                    sb.append("Status: ").append(((Adoptable)pet).getAdoptionDetails()).append("\n");
                }
                
                sb.append("------------------------------------------------------------\n");
            }
        }
        
        textArea.setText(sb.toString());
        JScrollPane scrollPane = new JScrollPane(textArea);
        
        viewDialog.add(scrollPane);
        viewDialog.setVisible(true);
    }
    
    private void openAdoptPetWindow() {
        java.util.ArrayList<Animal> available = petManager.getAvailablePets();
        
        if (available.isEmpty()) {
            JOptionPane.showMessageDialog(mainFrame, "No pets available for adoption!");
            return;
        }
        
        JDialog adoptDialog = new JDialog(mainFrame, "Adopt a Pet", true);
        adoptDialog.setSize(500, 300);
        adoptDialog.setLocationRelativeTo(mainFrame);
        adoptDialog.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        String[] petNames = new String[available.size()];
        for (int i = 0; i < available.size(); i++) {
            petNames[i] = available.get(i).getName() + " (" + available.get(i).getType() + ")";
        }
        
        JLabel selectLabel = new JLabel("Select Pet:");
        JComboBox<String> petCombo = new JComboBox<>(petNames);
        
        JLabel ownerLabel = new JLabel("Your Name:");
        JTextField ownerField = new JTextField();
        
        formPanel.add(selectLabel);
        formPanel.add(petCombo);
        formPanel.add(ownerLabel);
        formPanel.add(ownerField);
        
        JPanel buttonPanel = new JPanel();
        JButton adoptBtn = new JButton("Adopt");
        JButton cancelBtn = new JButton("Cancel");
        
        adoptBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String ownerName = ownerField.getText();
                if (ownerName.isEmpty()) {
                    JOptionPane.showMessageDialog(adoptDialog, "Please enter your name!");
                    return;
                }
                
                int selectedIndex = petCombo.getSelectedIndex();
                Animal selectedPet = available.get(selectedIndex);
                
                if (selectedPet instanceof Adoptable) {
                    ((Adoptable)selectedPet).adopt(ownerName);
                    JOptionPane.showMessageDialog(
                        adoptDialog,
                        "Congratulations! " + selectedPet.getName() + " is now yours!"
                    );
                    adoptDialog.dispose();
                }
            }
        });
        
        cancelBtn.addActionListener(e -> adoptDialog.dispose());
        
        buttonPanel.add(adoptBtn);
        buttonPanel.add(cancelBtn);
        
        adoptDialog.add(formPanel, BorderLayout.CENTER);
        adoptDialog.add(buttonPanel, BorderLayout.SOUTH);
        adoptDialog.setVisible(true);
    }
    
    // MAIN METHOD - Program starts here
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new PetAdoptionGUI();
            }
        });
    }
}