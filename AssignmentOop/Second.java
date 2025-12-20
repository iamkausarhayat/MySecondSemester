package AssignmentOop;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Second extends JFrame implements ActionListener{
    JTextField txtDistance;
    JComboBox Inunit;
    JComboBox Outunit;
    JLabel result;
    JButton converter;
public Second (){
     setTitle("Unit Converter Application");
     setSize(400,900);
     setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     setLayout(new GridLayout(5,2,10,0));

     txtDistance = new JTextField();

     String Unit[] =  {"Meters","KM", "Miles"};
     Inunit = new JComboBox<>(Unit);
     Outunit = new JComboBox<>(Unit);
     result = new JLabel("Converted Distance");
     converter =  new JButton("Converter");
     converter.addActionListener(this);

     add(new JLabel("Unit Distance:"));
     add(txtDistance);
     add(new JLabel("From Unit"));
     add(Inunit);
     add(new JLabel("To Unit"));
     add(Outunit);
     
     add(converter);
     add(result);

     setVisible(true); 
}


public void actionPerformed(ActionEvent e) {

        try {
            double distance = Double.parseDouble(txtDistance.getText());

            String fromUnit = Inunit.getSelectedItem().toString();
            String toUnit = Outunit.getSelectedItem().toString();

            double meters = 0;

            // Convert input to meters
            if (fromUnit.equals("Meters"))
                meters = distance;
            else if (fromUnit.equals("Kilometers"))
                meters = distance * 1000;
            else if (fromUnit.equals("Miles"))
                meters = distance * 1609.34;

            double convertedDistance = 0;

            // Convert meters to target unit
            if (toUnit.equals("Meters"))
                convertedDistance = meters;
            else if (toUnit.equals("Kilometers"))
                convertedDistance = meters / 1000;
            else if (toUnit.equals("Miles"))
                convertedDistance = meters / 1609.34;

            result.setText("Converted Distance: " + convertedDistance);

            // Auto clear
            txtDistance.setText("");
            Inunit.setSelectedIndex(0);
            Outunit.setSelectedIndex(0);

        } catch (NumberFormatException ex) {
            result.setText("Please enter a valid number!");
        }
    }

public static void main(String[] args) {
    Second s = new Second();
}
}