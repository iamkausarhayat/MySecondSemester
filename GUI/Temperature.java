package GUI;
// Scenario 1: Temperature Converter GUI 
// Task: When the user clicks the Convert button: 
// 1. Read the temperature entered in the JTextField. 
// 2. Check the selected conversion type from the JComboBox (Celsius to Fahrenheit 
// or Fahrenheit to Celsius). 
// 3. Convert the temperature based on the selected type and display the result in the 
// JLabel. 
// 4. Handle invalid inputs (e.g., non-numeric entries).
import javax.swing.*;
import java.awt.*;

public class Temperature extends JFrame {
    private JTextField txt;
    private JComboBox  conversiontype;
    private JLabel label;
    private JButton btn;
    public Temperature(){
        setTitle("Temperature Coverter");
        setSize(700,900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        label = new JLabel("Enter Temp:");
        label.setBounds(20,20, 100,30);
        add(label);

        txt = new JTextField();
        txt.setBounds(130, 20, 150, 30);    
        add(txt);


    }
    
}
