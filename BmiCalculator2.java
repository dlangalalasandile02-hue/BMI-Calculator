import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BmiCalculator2 {

    public static void main(String[] args) {
        new BmiCalculator2();
    }

    // Constructor = builds the GUI
    public BmiCalculator2() {

        JFrame frame = new JFrame("BMI Calculator");
        frame.setSize(400, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(8, 2, 5, 5));

        // Components
        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel unitLabel = new JLabel("Unit:");
        String[] units = {"Metric (kg, m)", "Imperial (lbs, in)"};
        JComboBox<String> unitBox = new JComboBox<>(units);

        JLabel weightLabel = new JLabel("Weight:");
        JTextField weightField = new JTextField();

        JLabel heightLabel = new JLabel("Height:");
        JTextField heightField = new JTextField();

        JButton calculateButton = new JButton("Calculate BMI");

        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);

        // Add components to frame
        frame.add(nameLabel); frame.add(nameField);
        frame.add(unitLabel); frame.add(unitBox);
        frame.add(weightLabel); frame.add(weightField);
        frame.add(heightLabel); frame.add(heightField);
        frame.add(new JLabel()); frame.add(calculateButton);
        frame.add(new JLabel("Result:")); frame.add(resultArea);

        // Button action
        calculateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String name = nameField.getText();
                    double weight = Double.parseDouble(weightField.getText());
                    double height = Double.parseDouble(heightField.getText());
                    int unitChoice = unitBox.getSelectedIndex() + 1;

                    double bmi = calculateBMI(unitChoice, weight, height);
                    String category = determineBMICategory(bmi);
                    String advice = getAdvice(category);

                    resultArea.setText(
                            "Hello " + name + "\n\n" +
                            "BMI: " + String.format("%.2f", bmi) + "\n" +
                            "Category: " + category + "\n\n" +
                            "Advice: " + advice
                    );

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter valid numbers!",
                            "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        frame.setVisible(true);
    }

    // BMI Calculation
    public static double calculateBMI(int unitChoice, double weight, double height) {
        if (unitChoice == 1) {
            return weight / (height * height);
        } else {
            return (703 * weight) / (height * height);
        }
    }

    // BMI Category
    public static String determineBMICategory(double bmi) {
        if (bmi < 18.5) return "Underweight";
        else if (bmi < 25) return "Normal weight";
        else if (bmi < 30) return "Overweight";
        else if (bmi < 35) return "Obese";
        else return "Severely obese";
    }

    // Advice
    public static String getAdvice(String category) {
        switch (category) {
            case "Underweight":
                return "Consider a balanced diet.";
            case "Normal weight":
                return "Maintain your healthy lifestyle.";
            case "Overweight":
                return "Exercise regularly.";
            case "Obese":
                return "Seek medical advice.";
            default:
                return "Consult a healthcare professional.";
        }
    }
}