package GUI;
import javax.swing.*;
import java.awt.*;
public class border extends JFrame{
    public border(){
        setTitle("BorderLayout");
        setSize(700,900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5,10));
        add(new JButton("EAST"),BorderLayout.EAST);
        add(new JButton("West"),BorderLayout.WEST);
        setVisible(true);
        
    }
    public static void main(String[] args) {
        border b = new border();
    }
}
