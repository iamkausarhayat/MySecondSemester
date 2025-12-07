package GUI;


    //    Create a JFrame with:
// - Title: "My Configuration Test"
// - Size: 600 x 400
// - Centered on screen
// - Exits program when closed
// - Has a red background (hint: use `getContentPane().setBackground(Color.RED)`)
//     JFrame f = new JFrame("My Configuration Test");

//     JPanel northPanel = new JPanel();
//     northPanel.setBackground(Color.blue);
//     f.add(northPanel, BorderLayout.NORTH);


//     f.setSize(600,400);
//     f.setLocation(200,300);
//     f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//     f.getContentPane().setBackground(Color.RED);
    
//     f.setVisible(true);
//     }
// }

// Create a window with `DISPOSE_ON_CLOSE` instead of `EXIT_ON_CLOSE`.
// Add a button that prints "Program still running!" to console when clicked.
// Close the window with X button - does the console print when you click the button?
// What does this teach you about close operations?
 
//     JFrame frame  =  new JFrame("First dispose Window");
//     frame.setSize(700,500);
//     frame.setLocation(0,0);
//     frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);


//    JButton btn = new JButton("Click Me");

        
//         btn.addActionListener(e -> printMessage());

//         frame.add(btn);
//         frame.setVisible(true);
//     }
//         public static void printMessage(){
//             System.out.println("Programe still running");

// Create a JFrame with BorderLayout and add:
// - A red panel to the NORTH position
// - A blue panel to the CENTER position
// - A green panel to the SOUTH position
//     JFrame f = new JFrame("First Window");
//     f.setSize(300,500);
//     f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//     f.setLocationRelativeTo(null);

//     JPanel north = new JPanel();
//     JPanel south  = new JPanel();
//     JPanel center  = new JPanel();

//     north.setBackground(Color.red);
//     f.add(north,BorderLayout.NORTH);

    
//     south.setBackground(Color.green);
//     f.add(south,BorderLayout.SOUTH );
    
//     center.setBackground(Color.blue);
//     f.add(center,BorderLayout.CENTER);
//     f.setVisible(true);
//     }

// }


public class FirstWindow{

    public static void main(String[] args) {

//         // MAIN WINDOW
//         JFrame main = new JFrame("Main Window");
//         main.setSize(700, 500);
//         main.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         main.setLocationRelativeTo(null);

//         JButton btn = new JButton("Open Second Window");
//         main.add(btn);

//         // Button: open the second window
//         btn.addActionListener(e -> openSecondWindow());

//         main.setVisible(true);
//     }

//     // SIMPLE METHOD to open second window
//     public static void openSecondWindow() {

//         JFrame second = new JFrame("Second Window");
//         second.setSize(400, 300);
//         second.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Independent closing
//         second.setLocationRelativeTo(null);

//         second.setVisible(true);
//     }
// }



    }
}