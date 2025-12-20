package GUI;
import javax.swing.*;
import java.awt.*;

public class BorderLayoutExample extends JFrame {

    public BorderLayoutExample() {
        setTitle("BorderLayout Example");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel north = new JPanel();
        north.setBackground(Color.RED);
        north.setPreferredSize(new Dimension(0, 100));

        JPanel south = new JPanel();
        south.setBackground(Color.GREEN);
        south.setPreferredSize(new Dimension(0, 1));

        JPanel west = new JPanel();
        west.setBackground(Color.BLUE);
        west.setPreferredSize(new Dimension(100, 0));

        JPanel east = new JPanel();
        east.setBackground(Color.YELLOW);
        east.setPreferredSize(new Dimension(4000, 0));

        JPanel center = new JPanel();
        center.setBackground(Color.BLACK);

        add(north, BorderLayout.NORTH);
        add(south, BorderLayout.SOUTH);
        add(west, BorderLayout.WEST);
        add(east, BorderLayout.EAST);
        add(center, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        new BorderLayoutExample();
    }
}
