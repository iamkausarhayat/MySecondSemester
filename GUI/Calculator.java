package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Main Calculator class
public class Calculator extends JFrame implements ActionListener {
    // Components
    private JTextField display;
    private JButton[] numButtons;
    private JButton[] funcButtons;
    private JButton addBtn, subBtn, mulBtn, divBtn;
    private JButton eqBtn, clrBtn, decBtn;
    private JPanel panel;
    
    // Calculator logic variables
    private double num1 = 0, num2 = 0, result = 0;
    private char operator;
    
    // Constructor
    public Calculator() {
        // Frame setup
        setTitle("Calculator");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        
        // Display field
        display = new JTextField();
        display.setBounds(30, 25, 240, 40);
        display.setFont(new Font("Arial", Font.PLAIN, 20));
        display.setEditable(false);
        add(display);
        
        // Initialize buttons
        numButtons = new JButton[10];
        for (int i = 0; i < 10; i++) {
            numButtons[i] = new JButton(String.valueOf(i));
            numButtons[i].setFont(new Font("Arial", Font.PLAIN, 18));
            numButtons[i].addActionListener(this);
        }
        
        // Function buttons
        addBtn = new JButton("+");
        subBtn = new JButton("-");
        mulBtn = new JButton("*");
        divBtn = new JButton("/");
        eqBtn = new JButton("=");
        clrBtn = new JButton("C");
        decBtn = new JButton(".");
        
        funcButtons = new JButton[]{addBtn, subBtn, mulBtn, divBtn, eqBtn, clrBtn, decBtn};
        
        for (JButton btn : funcButtons) {
            btn.setFont(new Font("Arial", Font.PLAIN, 18));
            btn.addActionListener(this);
        }
        
        // Panel for buttons
        panel = new JPanel();
        panel.setBounds(30, 80, 240, 250);
        panel.setLayout(new GridLayout(4, 4, 5, 5));
        
        // Add buttons to panel
        panel.add(numButtons[7]);
        panel.add(numButtons[8]);
        panel.add(numButtons[9]);
        panel.add(divBtn);
        
        panel.add(numButtons[4]);
        panel.add(numButtons[5]);
        panel.add(numButtons[6]);
        panel.add(mulBtn);
        
        panel.add(numButtons[1]);
        panel.add(numButtons[2]);
        panel.add(numButtons[3]);
        panel.add(subBtn);
        
        panel.add(numButtons[0]);
        panel.add(decBtn);
        panel.add(eqBtn);
        panel.add(addBtn);
        
        add(panel);
        
        // Clear button at bottom
        clrBtn.setBounds(30, 340, 240, 30);
        add(clrBtn);
        
        setVisible(true);
    }
    
    // Handle button clicks
    @Override
    public void actionPerformed(ActionEvent e) {
        // Number buttons
        for (int i = 0; i < 10; i++) {
            if (e.getSource() == numButtons[i]) {
                display.setText(display.getText() + i);
            }
        }
        
        // Decimal button
        if (e.getSource() == decBtn) {
            if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }
        }
        
        // Operator buttons
        if (e.getSource() == addBtn) {
            num1 = Double.parseDouble(display.getText());
            operator = '+';
            display.setText("");
        }
        
        if (e.getSource() == subBtn) {
            num1 = Double.parseDouble(display.getText());
            operator = '-';
            display.setText("");
        }
        
        if (e.getSource() == mulBtn) {
            num1 = Double.parseDouble(display.getText());
            operator = '*';
            display.setText("");
        }
        
        if (e.getSource() == divBtn) {
            num1 = Double.parseDouble(display.getText());
            operator = '/';
            display.setText("");
        }
        
        // Equals button
        if (e.getSource() == eqBtn) {
            num2 = Double.parseDouble(display.getText());
            
            switch (operator) {
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    if (num2 != 0) {
                        result = num1 / num2;
                    } else {
                        display.setText("Error");
                        return;
                    }
                    break;
            }
            
            display.setText(String.valueOf(result));
            num1 = result;
        }
        
        // Clear button
        if (e.getSource() == clrBtn) {
            display.setText("");
            num1 = 0;
            num2 = 0;
            result = 0;
        }
    }
    
    // Main method
    public static void main(String[] args) {
        new Calculator();
    }
}