package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class intro extends JFrame {
    private int count = 0;
    private JButton btn = new JButton("Push Me");
    private JPanel panel = new JPanel();
    private JLabel label = new JLabel("Count "+ count);
    public intro(){
        setTitle("Intro");
        setLayout (new FlowLayout(FlowLayout.LEFT));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400,500);
        setContentPane(panel);
        add(btn);
        add(label);
        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                count++;
                label.setText("Count"+ count);
            }
        }); 
        
        setVisible(true);
    }
    public static void main(String[] args) {
        new intro();
    }
    
}
