package Revisions;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class calculatorFromDeepSeek extends JFrame implements ActionListener {
    private final JTextField display;
    private double firstNumber = 0;
    private String currentOperator = "";
    private boolean isNewNumber = true;

    public calculatorFromDeepSeek() {
        setTitle("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 400);
        setLayout(new BorderLayout());

        // Display setup
        display = new JTextField("0");
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.PLAIN, 24));
        add(display, BorderLayout.NORTH);

        // Button panel setup
        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 5, 5));
        String[] buttons = {
                "C", "", "", "/",
                "7", "8", "9", "*",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "0", ".", "=", ""
        };

        for (String buttonText : buttons) {
            JButton button = new JButton(buttonText);
            button.addActionListener(this);
            button.setFont(new Font("Arial", Font.PLAIN, 18));

            if (buttonText.isEmpty()) {
                button.setEnabled(false);
            }
            buttonPanel.add(button);
        }

        add(buttonPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.matches("[0-9]")) {
            handleNumberInput(command);
        } else if (command.equals(".")) {
            handleDecimalPoint();
        } else if (command.matches("[+\\-*/]")) {
            handleOperator(command);
        } else if (command.equals("=")) {
            handleEquals();
        } else if (command.equals("C")) {
            clearCalculator();
        }
    }

    private void handleNumberInput(String number) {
        if (isNewNumber) {
            display.setText(number);
            isNewNumber = false;
        } else {
            display.setText(display.getText() + number);
        }
    }

    private void handleDecimalPoint() {
        String currentText = display.getText();
        if (isNewNumber) {
            display.setText("0.");
            isNewNumber = false;
        } else if (!currentText.contains(".")) {
            display.setText(currentText + ".");
        }
    }

    private void handleOperator(String operator) {
        if (!isNewNumber) {
            compute();
        }
        currentOperator = operator;
        firstNumber = Double.parseDouble(display.getText());
        isNewNumber = true;
    }

    private void handleEquals() {
        compute();
        currentOperator = "";
        isNewNumber = true;
    }

    private void clearCalculator() {
        display.setText("0");
        currentOperator = "";
        firstNumber = 0;
        isNewNumber = true;
    }

    private void compute() {
        if (currentOperator.isEmpty()) return;

        double secondNumber;
        try {
            secondNumber = Double.parseDouble(display.getText());
        } catch (NumberFormatException e) {
            display.setText("Error");
            reset();
            return;
        }

        double result = 0;
        switch (currentOperator) {
            case "+":
                result = firstNumber + secondNumber;
                break;
            case "-":
                result = firstNumber - secondNumber;
                break;
            case "*":
                result = firstNumber * secondNumber;
                break;
            case "/":
                if (secondNumber == 0) {
                    display.setText("Error");
                    reset();
                    return;
                }
                result = firstNumber / secondNumber;
                break;
        }

        display.setText(formatResult(result));
        firstNumber = result;
        isNewNumber = true;
    }

    private String formatResult(double result) {
        return result % 1 == 0 ? String.format("%d", (long) result) : String.valueOf(result);
    }

    private void reset() {
        firstNumber = 0;
        currentOperator = "";
        isNewNumber = true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(calculatorFromDeepSeek::new);
    }
}
