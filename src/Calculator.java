
import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Calculator {

    // Calculator window dimensions
    int boardWidth = 360;
    int boardHeight = 540;

    // Custom calculator colours
    Color customLightGray = new Color(212, 212, 210);
    Color customDarkGrey = new Color(80, 80, 80);
    Color customBlack = new Color(28, 28, 28);
    Color customOrange = new Color(255, 149, 0);

    // All calculator button values
    String[] buttonValues = {
            "AC", "+/-", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "√", "="
    };

    // Separating calculator buttons into groups
    String[] rightSymbols = {"÷", "×", "-", "+", "="};
    String[] topSymbols = {"AC", "+/-", "%"};

    // Creating calculator components
    JFrame frame = new JFrame("Calculator");
    JLabel displayLabel = new JLabel();
    JPanel displayPanel = new JPanel();
    JPanel buttonsPanel = new JPanel();

    // Variables used for calculations
    String A = "0";
    String operator = null;
    String B = null;

    // Tracks whether the next digit replaces the display
    boolean startNewNumber = false;

    Calculator() {

        // Setting up the calculator window
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Setting up the calculator display
        displayLabel.setBackground(customBlack);
        displayLabel.setForeground(Color.white);
        displayLabel.setFont(new Font("Arial", Font.PLAIN, 80));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel, BorderLayout.NORTH);

        // Setting up the buttons panel
        buttonsPanel.setLayout(new GridLayout(5, 4));
        buttonsPanel.setBackground(customBlack);
        frame.add(buttonsPanel, BorderLayout.CENTER);

        // Creating buttons using a for loop
        for (int i = 0; i < buttonValues.length; i++) {

            JButton button = new JButton();

            // Getting the current button value
            String buttonValue = buttonValues[i];

            button.setFont(new Font("Arial", Font.PLAIN, 30));
            button.setText(buttonValue);
            button.setFocusable(false);
            button.setBorder(new LineBorder(customBlack));

            // Applying colours to the top buttons
            if (Arrays.asList(topSymbols).contains(buttonValue)) {
                button.setBackground(customLightGray);
                button.setForeground(customBlack);
            }

            // Applying orange to arithmetic operators
            else if (Arrays.asList(rightSymbols).contains(buttonValue)) {
                button.setBackground(customOrange);
                button.setForeground(customBlack);
            }

            // Applying dark grey to number buttons and square root
            else {
                button.setBackground(customDarkGrey);
                button.setForeground(Color.white);
            }

            // Adding the button to the panel
            buttonsPanel.add(button);

            // Detecting button clicks
            button.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    String buttonValue = button.getText();

                    // Checking arithmetic operators
                    if (Arrays.asList(rightSymbols).contains(buttonValue)) {

                        // Handling the equals button
                        if (buttonValue.equals("=")) {

                            // Checking whether an operator was selected
                            if (operator != null) {

                                // Storing the second number
                                B = displayLabel.getText();

                                // Converting Strings into numbers
                                double numA = Double.parseDouble(A);
                                double numB = Double.parseDouble(B);

                                // Performing the selected calculation
                                if (operator.equals("+")) {
                                    displayLabel.setText(
                                            removeZeroDecimal(numA + numB));
                                }

                                else if (operator.equals("-")) {
                                    displayLabel.setText(
                                            removeZeroDecimal(numA - numB));
                                }

                                else if (operator.equals("×")) {
                                    displayLabel.setText(
                                            removeZeroDecimal(numA * numB));
                                }

                                else if (operator.equals("÷")) {

                                    // Preventing division by zero
                                    if (numB == 0) {
                                        displayLabel.setText("Error");
                                    }

                                    else {
                                        displayLabel.setText(
                                                removeZeroDecimal(numA / numB));
                                    }
                                }

                                // Saving the answer for another calculation
                                A = displayLabel.getText();
                                operator = null;
                                B = null;

                                // Next digit starts a new number
                                startNewNumber = true;
                            }
                        }

                        // Handling +, -, × and ÷
                        else {

                            // Saving the first number
                            if (operator == null) {
                                A = displayLabel.getText();
                            }

                            operator = buttonValue;

                            // Resetting the display for the second number
                            displayLabel.setText("0");

                            startNewNumber = false;
                        }
                    }

                    // Handling special buttons
                    else if (Arrays.asList(topSymbols).contains(buttonValue)) {

                        // AC: Clearing everything
                        if (buttonValue.equals("AC")) {

                            clearAll();
                            displayLabel.setText("0");
                        }

                        // +/-: Changing positive to negative or vice versa
                        else if (buttonValue.equals("+/-")) {

                            if (!displayLabel.getText().equals("Error")) {

                                double numDisplay = Double.parseDouble(
                                        displayLabel.getText());

                                numDisplay *= -1;

                                displayLabel.setText(
                                        removeZeroDecimal(numDisplay));
                            }
                        }

                        // %: Converting number into percentage
                        else if (buttonValue.equals("%")) {

                            if (!displayLabel.getText().equals("Error")) {

                                double numDisplay = Double.parseDouble(
                                        displayLabel.getText());

                                numDisplay /= 100;

                                displayLabel.setText(
                                        removeZeroDecimal(numDisplay));
                            }
                        }
                    }

                    // Handling square root
                    else if (buttonValue.equals("√")) {

                        if (!displayLabel.getText().equals("Error")) {

                            double numDisplay = Double.parseDouble(
                                    displayLabel.getText());

                            // Square root of a negative number is invalid
                            if (numDisplay < 0) {
                                displayLabel.setText("Error");
                            }

                            else {
                                numDisplay = Math.sqrt(numDisplay);

                                displayLabel.setText(
                                        removeZeroDecimal(numDisplay));
                            }

                            // Next digit starts a new number
                            startNewNumber = true;
                        }
                    }

                    // Handling decimal and number buttons
                    else {

                        // Handling decimal point
                        if (buttonValue.equals(".")) {

                            if (startNewNumber) {
                                displayLabel.setText("0.");
                                startNewNumber = false;
                            }

                            else if (!displayLabel.getText().contains(".")) {
                                displayLabel.setText(
                                        displayLabel.getText() + ".");
                            }
                        }

                        // Handling digits 0 to 9
                        else if ("0123456789".contains(buttonValue)) {

                            if (startNewNumber ||
                                    displayLabel.getText().equals("Error")) {

                                displayLabel.setText(buttonValue);
                                startNewNumber = false;
                            }

                            else if (displayLabel.getText().equals("0")) {
                                displayLabel.setText(buttonValue);
                            }

                            else {
                                displayLabel.setText(
                                        displayLabel.getText() + buttonValue);
                            }
                        }
                    }
                }
            });
        }

        // Displaying the completed calculator
        frame.setVisible(true);
    }

    // Resetting calculator variables
    void clearAll() {

        A = "0";
        operator = null;
        B = null;
        startNewNumber = false;
    }

    // Removing unnecessary decimal zeros
    String removeZeroDecimal(double numDisplay) {

        if (numDisplay % 1 == 0) {
            return Integer.toString((int) numDisplay);
        }

        return Double.toString(numDisplay);
    }

    // Starting the calculator application
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new Calculator());
    }
}
