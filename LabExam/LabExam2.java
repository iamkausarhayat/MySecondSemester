package LabExam;
import javax.swing.*;
import java.awt.*;



public class LabExam2 extends JFrame{
    private JLabel lbl;
    private JTextField txt;
    public LabExam2(){
        setTitle("Spring Form");
        setSize(400,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 5));

        lbl = new JLabel("Name:");
        txt = new JTextField();
        add(lbl);
        add(txt);


        JLabel lbl1  = new JLabel("Fax:");
        txt = new JTextField();
        add(lbl1);
        add(txt);

        lbl  = new JLabel("Email:");
        txt = new JTextField();
        add(lbl);
        add(txt);

        

        lbl  = new JLabel("Address:");
        txt = new JTextField();
        add(lbl);
        add(txt);

       setVisible(true);
    }
    public static void main(String[] args) {
         new LabExam2();
    }
}

