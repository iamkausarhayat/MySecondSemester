package AssignmentOop;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class First extends JFrame implements ActionListener {

    // -------- Variables (same as your code) --------
    private JTextField txtName;
    private JTextField txtId;
    private JTextField Department;
    private JComboBox EmpStatus;
    private JTextField HrWork;
    private JTextField HrRate;
    private JTextField Result;   // readonly output
    private JButton Submit;

    public First() {

        setTitle("Salary Calculation System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(8, 2, 10, 10));

        // -------- Fields --------
        txtName = new JTextField();
        txtId = new JTextField();
        Department = new JTextField();

        String Status[] = {"Full Time", "Part Time"};
        EmpStatus = new JComboBox(Status);

        HrWork = new JTextField();
        HrRate = new JTextField();

        Result = new JTextField();
        Result.setEditable(false);   // readonly

        Submit = new JButton("Submit");
        Submit.addActionListener(this);

        // -------- Add Components --------
        add(new JLabel("Name:"));
        add(txtName);

        add(new JLabel("ID:"));
        add(txtId);

        add(new JLabel("Department:"));
        add(Department);

        add(new JLabel("Employment Status:"));
        add(EmpStatus);

        add(new JLabel("Hours Worked:"));
        add(HrWork);

        add(new JLabel("Hourly Rate:"));
        add(HrRate);

        add(Submit);
        add(Result);

        setVisible(true);
    }

    // -------- Logic --------
    public void actionPerformed(ActionEvent e) {

        try {
            // Empty field check
            if (txtName.getText().isEmpty() || txtId.getText().isEmpty()
                    || Department.getText().isEmpty()
                    || HrWork.getText().isEmpty()
                    || HrRate.getText().isEmpty()) {

                JOptionPane.showMessageDialog(this, "Please fill all fields");
                return;
            }

            int hours = Integer.parseInt(HrWork.getText());
            double rate = Double.parseDouble(HrRate.getText());

            // Bonus
            int bonus = 100;

            // Overtime calculation
            double overtime = 0;
            if (hours > 40) {
                overtime = (hours - 40) * rate * 1.5;
                hours = 40;
            }

            double GrossSalary = (hours * rate) + overtime + bonus;

            // Display result
            Result.setText(
                    txtName.getText() + " | " +
                    txtId.getText() + " | " +
                    Department.getText() + " | " +
                    EmpStatus.getSelectedItem() +
                    " | Salary: $" + GrossSalary
            );

            // -------- Auto Clear Fields --------
            txtName.setText("");
            txtId.setText("");
            Department.setText("");
            HrWork.setText("");
            HrRate.setText("");
            EmpStatus.setSelectedIndex(0);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter numeric values for Hours and Rate");
        }
    }

    public static void main(String[] args) {
        new First();
    }
}
