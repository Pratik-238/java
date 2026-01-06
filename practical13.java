// Develop a Java program that demonstrates basic event handling using 
// buttons. 
// Create a JFrame with two buttons labeled "Button 1" and "Button 2". When "Button 1" is clicked, display a message saying "Button 1 clicked!" and when "Button 2" is clicked, display a message saying "Button 2 clicked!” 

//  Listeners for each button to handle the click events. 

import javax.swing.*;
import java.awt.event.*;

public class practical13 {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Button Event Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);

        JButton button1 = new JButton("Button 1");
        JButton button2 = new JButton("Button 2");

        // Listeners for Button 1
        button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Button 1 clicked!");
            }
        });

        // Listeners for Button 2
        button2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Button 2 clicked!");
            }
        });

        JPanel panel = new JPanel();
        panel.add(button1);
        panel.add(button2);

        frame.add(panel);

        frame.setVisible(true);
    }
}
