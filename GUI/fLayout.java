package GUI;
import javax.swing.*;
import java.awt.*;

public class fLayout {
    public static void main(String[] args) {
        JFrame frame = new JFrame("FlowLayout Example");
        FlowLayout layout = new FlowLayout(FlowLayout.CENTER, 30, 20);
        frame.setLayout(layout);
        
        frame.add(new JButton("Button 1"));
        frame.add(new JButton("Button 2"));
        frame.add(new JButton("Button 3"));
        frame.add(new JButton("Button 4"));
        frame.add(new JButton("Button 5"));
        
        frame.setSize(300, 200);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}    
