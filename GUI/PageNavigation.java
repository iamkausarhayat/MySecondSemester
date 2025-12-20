package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PageNavigation extends JFrame implements ActionListener {
    // Components
    private JPanel page1, page2;
    private JButton btnToPage2, btnToPage1;
    private JLabel titlePage1, titlePage2;
    
    // Constructor
    public PageNavigation() {
        // Frame setup
        setTitle("Page Navigation");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new CardLayout());
        
        // Create Page 1
        page1 = new JPanel();
        page1.setLayout(null);
        page1.setBackground(new Color(173, 216, 230)); // Light blue
        
        titlePage1 = new JLabel("First Page");
        titlePage1.setFont(new Font("Arial", Font.BOLD, 30));
        titlePage1.setBounds(120, 50, 200, 40);
        page1.add(titlePage1);
        
        btnToPage2 = new JButton("Move to Page 2");
        btnToPage2.setFont(new Font("Arial", Font.PLAIN, 16));
        btnToPage2.setBounds(110, 150, 160, 40);
        btnToPage2.addActionListener(this);
        page1.add(btnToPage2);
        
        // Create Page 2
        page2 = new JPanel();
        page2.setLayout(null);
        page2.setBackground(new Color(255, 182, 193)); // Light pink
        
        titlePage2 = new JLabel("Page 2");
        titlePage2.setFont(new Font("Arial", Font.BOLD, 30));
        titlePage2.setBounds(145, 50, 200, 40);
        page2.add(titlePage2);
        
        btnToPage1 = new JButton("Page 1");
        btnToPage1.setFont(new Font("Arial", Font.PLAIN, 16));
        btnToPage1.setBounds(140, 150, 100, 40);
        btnToPage1.addActionListener(this);
        page2.add(btnToPage1);
        
        // Add pages to frame
        add(page1, "Page1");
        add(page2, "Page2");
        
        setVisible(true);
    }
    
    // Handle button clicks
    @Override
    public void actionPerformed(ActionEvent e) {
        CardLayout cl = (CardLayout) getContentPane().getLayout();
        
        if (e.getSource() == btnToPage2) {
            cl.show(getContentPane(), "Page2");
        }
        
        if (e.getSource() == btnToPage1) {
            cl.show(getContentPane(), "Page1");
        }
    }
    
    // Main method
    public static void main(String[] args) {
        new PageNavigation();
    }
}