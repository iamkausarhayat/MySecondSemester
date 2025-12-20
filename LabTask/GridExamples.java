package LabTask;
import javax.swing.*;
import java.awt.*;

public class GridExamples {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Grid Layout");
        frame.setSize(300, 200);
        frame.setLayout(new GridLayout(2, 2));

        frame.add(new JLabel("Name:"));
        frame.add(new JTextField());

        frame.add(new JLabel("Age:"));
        frame.add(new JTextField());

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}