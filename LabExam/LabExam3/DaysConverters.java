package LabExam.LabExam3;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;


public class DaysConverters extends JFrame {
    private JTextField txt;
    private JLabel result;
    private JLabel lbl;
    private JButton btn;

    DaysConverters() {
        setTitle("Days Converter");
        setSize(400, 200);
        setLayout(new FlowLayout());

        lbl = new JLabel("Enter Days");
        
        txt = new JTextField(10);
        add(lbl);
        add(txt);

        btn  =  new JButton("Convert");
        add(btn);

        result = new JLabel("");
        add(result);
        
        btn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed (ActionEvent e){
                int days = Integer.parseInt(txt.getText());
                int years = days/365;
                int hours = days*24;
                int min = hours*60;
            result.setText("Years: " + years + " Hours: " + hours + " Minutes: " + min);

            }
        });
     
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new DaysConverters();
    }
}
