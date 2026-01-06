// Design a simple GUI application using Swing components that includes a JFrame with a JLabel, a JTextField, and a JButton. When the button is clicked, the text entered in the text field should be displayed in the label • 	Create a JFrame. 
// •	Add a JLabel to display instructions. 
// •	Add a JTextField for user input. 
// •	Add a JButton to trigger the action. 
// •	Implement an ActionListener for the button to update the label with the • 	text from the text field. 

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class practical10 {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {

                JFrame frame = new JFrame("Simple Swing Application");
                frame.setSize(400, 200);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setLayout(new FlowLayout());

                // Add a JLabel to display instructions
                JLabel instructionLabel = new JLabel("Enter text and click the button:");
                frame.add(instructionLabel);

                // Add a JTextField for user input
                JTextField textField = new JTextField(20);
                frame.add(textField);

                // Add a JLabel to display the entered text
                JLabel displayLabel = new JLabel("Your text will appear here.");
                frame.add(displayLabel);

                // Add a JButton to trigger the action
                JButton button = new JButton("Display Text");
                frame.add(button);

                // Implement ActionListener for the button
                button.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        String inputText = textField.getText();
                        displayLabel.setText(inputText);
                    }
                });

                frame.setVisible(true);
            }
        });
    }
}
