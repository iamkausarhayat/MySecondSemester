package GUI;

import javax.swing.*;
import java.awt.*;

class Form1 extends JFrame {

    private JTextField txt;
    private JButton btn1;
    private JPanel panel;
    private JPanel pl;

    public Form1() {
        setTitle("Form 1");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null); // We'll use absolute layout for simplicity

        // PANEL 1
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(20, 20, 350, 100);

        JLabel label = new JLabel("Enter Name:");
        label.setBounds(10, 10, 100, 30);
        panel.add(label);

        txt = new JTextField();
        txt.setBounds(120, 10, 150, 30);
        panel.add(txt);

        btn1 = new JButton("Form 2");
        btn1.setBounds(120, 50, 130, 30);
        panel.add(btn1);

        // Button action to open Form2
        btn1.addActionListener(e -> {
            String name = txt.getText();
            new Form2(name);
            dispose();
        });

        // PANEL 2
        pl = new JPanel();
        pl.setLayout(null);
        pl.setBounds(20, 140, 350, 100);

        JLabel lb = new JLabel("Password:");
        lb.setBounds(10, 10, 100, 30);
        pl.add(lb);

        JTextField text = new JTextField();
        text.setBounds(120, 10, 150, 30);
        pl.add(text);

        // Add panels to frame
        add(panel);
        add(pl);

        setVisible(true);
    }
}

class Form2 extends JFrame {

    private JButton btn2;
    private JPanel panel;

    public Form2(String name) {
        setTitle("Form 2");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(20, 20, 350, 200);

        JLabel lbl = new JLabel("Welcome: " + name);
        lbl.setBounds(60, 20, 250, 40);
        lbl.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(lbl);

        btn2 = new JButton("Back To Form 1");
        btn2.setBounds(90, 80, 170, 30);
        panel.add(btn2);

        btn2.addActionListener(e -> {
            new Form1();
            dispose();
        });

        add(panel);
        setVisible(true);
    }
}

public class Form {
    public static void main(String[] args) {
        new Form1();
    }
}
