/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package app;



import javax.swing.*; // Imports GUI components like JFrame, JButton, JPanel
import java.awt.*;    // Imports Layout Managers and Colors
import java.awt.event.*; // Imports ActionListener for button clicks

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;


public class ScientificCalculator extends JFrame implements ActionListener {
    // UI component for the number screen
    private JTextField display;
    
    // Logic variables
    private double firstNum = 0;      // Stores the first number for binary operations (like + or *)
    private String operator = "";     // Stores the selected operator
    private boolean startNewNumber = true; // Flag to check if we should clear the screen for a new entry

    public ScientificCalculator() {
        // Basic window settings
        setTitle("Java Scientific Calculator");
        setSize(450, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(33, 33, 33)); // Dark theme background
        setLayout(new BorderLayout(10, 10)); // Outer layout with 10px gaps

        // --- 1. Display Screen Configuration ---
        display = new JTextField("0");
        display.setEditable(false); // Prevents user from typing with keyboard
        display.setFont(new Font("Monospaced", Font.BOLD, 35));
        display.setBackground(new Color(20, 20, 20));
        display.setForeground(Color.GREEN); // Retro "matrix" green text
        display.setHorizontalAlignment(JTextField.RIGHT); // Numbers align to the right
        display.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10)); // Padding
        add(display, BorderLayout.NORTH); // Place display at the top

        // --- 2. Buttons Panel Configuration ---
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 5, 8, 8)); // 6 rows, 5 columns grid
        panel.setBackground(new Color(33, 33, 33));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Array defining the order of buttons in the grid
        String[] buttons = {
            "sin", "cos", "tan", "AC", "DEL",
            "log", "ln", "^", "sqrt", "/",
            "pi", "7", "8", "9", "*",
            "e", "4", "5", "6", "-",
            "exp", "1", "2", "3", "+",
            "x²", "0", ".", "=", "±"
        };

        // Loop to create and add each button to the panel
        for (String text : buttons) {
            JButton btn = createStyledButton(text);
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER); // Place button panel in the middle
        setLocationRelativeTo(null); // Center window on user's screen
        setVisible(true);
    }

    /**
     * Helper method to style buttons based on their function
     */
    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setFocusPainted(false); // Removes the annoying focus box around text
        btn.addActionListener(this); // Tell the button to use this class's actionPerformed

        // Styling logic: Numbers get one color, Actions (AC/DEL) another, Operators a third
        if ("0123456789.".contains(text)) {
            btn.setBackground(new Color(66, 66, 66));
            btn.setForeground(Color.WHITE);
        } else if ("ACDEL=".contains(text)) {
            btn.setBackground(new Color(211, 47, 47)); // Red for "Danger/Reset" actions
            btn.setForeground(Color.WHITE);
        } else {
            btn.setBackground(new Color(55, 71, 79)); // Blue-grey for scientific/math functions
            btn.setForeground(new Color(144, 202, 249));
        }
        return btn;
    }

    /**
     * Main event listener that routes button clicks to the correct logic
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand(); // Get the text of the button clicked

        try {
            // Check if user clicked a number or decimal
            if (Character.isDigit(cmd.charAt(0)) || cmd.equals(".")) {
                handleNumber(cmd);
            } 
            // All Clear: Reset everything
            else if (cmd.equals("AC")) {
                display.setText("0");
                firstNum = 0;
                operator = "";
                startNewNumber = true;
            } 
            // Delete: Remove last character
            else if (cmd.equals("DEL")) {
                String str = display.getText();
                if (str.length() > 1) display.setText(str.substring(0, str.length() - 1));
                else display.setText("0");
            } 
            // Constants
            else if (cmd.equals("pi")) {
                display.setText(String.valueOf(Math.PI));
            } else if (cmd.equals("e")) {
                display.setText(String.valueOf(Math.E));
            } 
            // Result calculation
            else if (cmd.equals("=")) {
                calculate(Double.parseDouble(display.getText()));
                operator = "";
                startNewNumber = true;
            } 
            // Instant Math: One-click functions (no need for a second number)
            else if ("sin cos tan log ln sqrt x² ±".contains(cmd)) {
                handleInstantMath(cmd);
            } 
            // Binary Operators: Wait for the next number entry
            else {
                firstNum = Double.parseDouble(display.getText());
                operator = cmd;
                startNewNumber = true;
            }
        } catch (Exception ex) {
            display.setText("Error"); // Handles invalid inputs or math errors
        }
    }

    /**
     * Appends numbers to the display or starts a new entry
     */
    private void handleNumber(String cmd) {
        if (startNewNumber) {
            display.setText(cmd);
            startNewNumber = false;
        } else {
            // Prevent multiple decimal points in one number
            if (cmd.equals(".") && display.getText().contains(".")) return;
            display.setText(display.getText() + cmd);
        }
    }

    /**
     * Handles functions that provide an immediate result (Trigonometry, Logs, etc.)
     */
    private void handleInstantMath(String cmd) {
        double val = Double.parseDouble(display.getText());
        double result = 0;
        switch (cmd) {
            case "sin": result = Math.sin(Math.toRadians(val)); break; // Convert degrees to radians
            case "cos": result = Math.cos(Math.toRadians(val)); break;
            case "tan": result = Math.tan(Math.toRadians(val)); break;
            case "log": result = Math.log10(val); break; // Base 10
            case "ln":  result = Math.log(val); break;   // Natural log
            case "sqrt": result = Math.sqrt(val); break;
            case "x²": result = Math.pow(val, 2); break;
            case "±": result = val * -1; break; // Toggle positive/negative
        }
        display.setText(String.valueOf(result));
        startNewNumber = true; // Next number typed should clear this result
    }

    /**
     * Performs calculations requiring two numbers (A operator B)
     */
    private void calculate(double secondNum) {
        double result = 0;
        switch (operator) {
            case "+": result = firstNum + secondNum; break;
            case "-": result = firstNum - secondNum; break;
            case "*": result = firstNum * secondNum; break;
            case "/": result = (secondNum != 0) ? firstNum / secondNum : Double.NaN; break;
            case "^": result = Math.pow(firstNum, secondNum); break; // Power
            case "exp": result = firstNum * Math.pow(10, secondNum); break; // Scientific Notation
            default: return;
        }
        display.setText(String.valueOf(result));
    }

    public static void main(String[] args) {
        // Runs the constructor to launch the app
        new ScientificCalculator();
    }
}