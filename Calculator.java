package calculatorSwing;


	public class Calculator extends JFrame implements ActionListener {
	    // Text field to display input and output
	    private JTextField textField;

	    // Store first number, operator, and result
	    private double num1 = 0, num2 = 0, result = 0;
	    private char operator;

	    public Calculator() {
	        setTitle("Calculator");
	        setSize(400, 500);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);
	        setLayout(new BorderLayout());

	        textField = new JTextField();
	        textField.setEditable(false);
	        textField.setFont(new Font("Arial", Font.BOLD, 30));
	        textField.setHorizontalAlignment(SwingConstants.RIGHT);
	        add(textField, BorderLayout.NORTH);

	        JPanel panel = new JPanel();
	        panel.setLayout(new GridLayout(5, 4, 10, 10));

	        // Buttons
	        String[] buttons = {
	            "7", "8", "9", "/",
	            "4", "5", "6", "*",
	            "1", "2", "3", "-",
	            "0", ".", "=", "+",
	            "C"
	        };

	        for (String text : buttons) {
	            JButton button = new JButton(text);
	            button.setFont(new Font("Arial", Font.BOLD, 25));
	            button.addActionListener(this);
	            panel.add(button);
	        }

	        add(panel, BorderLayout.CENTER);
	        setVisible(true);
	    }

	    @Override
	    public void actionPerformed(ActionEvent e) {
	        String command = e.getActionCommand();

	        if (command.charAt(0) >= '0' && command.charAt(0) <= '9' || command.equals(".")) {
	            textField.setText(textField.getText() + command);
	        } else if (command.equals("C")) {
	            textField.setText("");
	            num1 = num2 = result = 0;
	        } else if (command.equals("=")) {
	            num2 = Double.parseDouble(textField.getText());
	            switch (operator) {
	                case '+': result = num1 + num2; break;
	                case '-': result = num1 - num2; break;
	                case '*': result = num1 * num2; break;
	                case '/': 
	                    if(num2 != 0) result = num1 / num2; 
	                    else { 
	                        textField.setText("Error"); 
	                        return; 
	                    }
	                    break;
	            }
	            textField.setText(String.valueOf(result));
	            num1 = result;
	        } else {
	            if (!textField.getText().isEmpty()) {
	                num1 = Double.parseDouble(textField.getText());
	                operator = command.charAt(0);
	                textField.setText("");
	            }
	        }
	    }

	    public static void main(String[] args) {
	        SwingUtilities.invokeLater(() -> new Calculator());
	    }
	}

