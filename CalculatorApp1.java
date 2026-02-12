import javax.swing.*;
import java.awt.event.ActionListener;

class Calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }
}

public class CalculatorApp1 {

    private static String firstNumber = "";
    private static String secondNumber = "";
    private static String operator = "";

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        JFrame frame = new JFrame("Calculator");
        frame.setSize(320, 450);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField display = new JTextField();
        display.setBounds(30, 20, 240, 40);
        display.setEditable(false);
        frame.add(display);

        // Number Buttons
        JButton[] numbers = new JButton[10];
        for (int i = 0; i <= 9; i++) {
            numbers[i] = new JButton(String.valueOf(i));
        }

        int x = 30, y = 80, index = 1;

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                numbers[index].setBounds(x + col * 60, y + row * 50, 55, 40);
                frame.add(numbers[index]);
                index++;
            }
        }

        numbers[0].setBounds(30, 230, 55, 40);
        frame.add(numbers[0]);

        JButton dotBtn = new JButton(".");
        dotBtn.setBounds(95, 230, 55, 40);
        frame.add(dotBtn);

        JButton equalsBtn = new JButton("=");
        equalsBtn.setBounds(160, 230, 55, 40);
        frame.add(equalsBtn);

        JButton addBtn = new JButton("+");
        addBtn.setBounds(225, 80, 55, 40);

        JButton subBtn = new JButton("-");
        subBtn.setBounds(225, 130, 55, 40);

        JButton clearBtn = new JButton("C");
        clearBtn.setBounds(225, 180, 55, 40);

        frame.add(addBtn);
        frame.add(subBtn);
        frame.add(clearBtn);

        // Number Action
        ActionListener numberAction = e -> {
            JButton btn = (JButton) e.getSource();
            display.setText(display.getText() + btn.getText());

            if (operator.isEmpty()) {
                firstNumber += btn.getText();
            } else {
                secondNumber += btn.getText();
            }
        };

        for (int i = 0; i <= 9; i++) {
            numbers[i].addActionListener(numberAction);
        }

        // Decimal Action
        dotBtn.addActionListener(e -> {

            if (operator.isEmpty()) {
                if (!firstNumber.contains(".")) {
                    firstNumber += ".";
                    display.setText(display.getText() + ".");
                }
            } else {
                if (!secondNumber.contains(".")) {
                    secondNumber += ".";
                    display.setText(display.getText() + ".");
                }
            }
        });

        // Operator Actions
        addBtn.addActionListener(e -> {
            operator = "+";
            display.setText(display.getText() + "+");
        });

        subBtn.addActionListener(e -> {
            operator = "-";
            display.setText(display.getText() + "-");
        });

        // Equals
        equalsBtn.addActionListener(e -> {

            if (!firstNumber.isEmpty() && !secondNumber.isEmpty()) {

                double a = Double.parseDouble(firstNumber);
                double b = Double.parseDouble(secondNumber);

                double result = operator.equals("+")
                        ? calculator.add(a, b)
                        : calculator.subtract(a, b);

                display.setText(String.valueOf(result));

                firstNumber = String.valueOf(result);
                secondNumber = "";
                operator = "";
            }
        });

        // Clear
        clearBtn.addActionListener(e -> {
            firstNumber = "";
            secondNumber = "";
            operator = "";
            display.setText("");
        });

        frame.setVisible(true);
    }
}
