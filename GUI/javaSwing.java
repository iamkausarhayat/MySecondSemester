package GUI;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;


public class javaSwing {
    public javaSwing(){
    JFrame frame = new JFrame("kausar ");
    JTextArea textArea =new JTextArea();
    textArea.setBounds(40, 40, 250, 250);
    textArea.setBackground(Color.GRAY);
    textArea.setForeground(Color.BLACK);
    
    JButton btn = new JButton("WORD COUNT");
    btn.setBounds(40, 300, 250, 250);
    btn.setBackground(Color.BLUE);
    btn.setForeground(Color.ORANGE);
    frame.add(btn);
    frame.add(textArea);

   JLabel label = new JLabel("");
   label.setBounds(40,10,250,30);
   frame.add(label);
    btn.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e){
        String text = textArea.getText();
        String Word[] = text.split(" ");
        label.setText("Total Char:"+ text.length()+" Total Words:"+ Word.length);
        }
        

    });
    frame.setSize(400, 400);
    frame.setBackground(Color.LIGHT_GRAY);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setVisible(true);
    }
    public static void main(String[] args) {
        javaSwing s = new javaSwing();
    }
}


// package gui;
// import java.awt.Color;
// import javax.swing.JButton;
// import java.awt.FlowLayout;
// import javax.swing.JFrame;

// public class Gui extends JFrame {
//     public Gui (){
        
        
//         this.setTitle("Hello Kausar");
        
//         this.setSize(700, 800);
//         super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       
    
        
//         FlowLayout f1 = new FlowLayout(FlowLayout.LEFT);
//         this.setLayout(f1);
//         for (int i=1; i <10; i++){
//             JButton b1= new JButton("Button"+ i);
//             this.add(b1);
//         }
//         this.setVisible(true);
//     }
//     /**
//      * @param args the command line arguments
//      */
//     public static void main(String[] args) {
//         // TODO code application logic here
//         Gui f = new Gui();
        
//     }
    
// }