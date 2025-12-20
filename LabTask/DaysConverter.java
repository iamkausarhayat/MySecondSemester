package LabTask;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DaysConverter extends JFrame implements ActionListener {

    JTextField daysField;
    JLabel result;

    DaysConverter() {
        setTitle("Days Converter");
        setSize(400, 200);
        setLayout(new FlowLayout());

        add(new JLabel("Enter Days:"));
        daysField = new JTextField(10);
        add(daysField);

        JButton btn = new JButton("Convert");
        add(btn);

        result = new JLabel("");
        add(result);

        btn.addActionListener(this);

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        int days = Integer.parseInt(daysField.getText());

        int years = days / 365;
        int hours = days * 24;
        int minutes = hours * 60;

        result.setText("Years: " + years + " Hours: " + hours + " Minutes: " + minutes);
    }

    public static void main(String[] args) {
        new DaysConverter();
    }
}