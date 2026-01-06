//  Experiment with different layout managers in Java to understand their behavior. Create a JFrame with multiple JButtons arranged using different layout managers such as BorderLayout, FlowLayout, GridLayout, and BoxLayout. a. Create a JFrame. 
// b.	Add multiple JButtons with different labels. 
// c.	Use different layout managers for each button to observe their arrangement. 

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class practical11 {

    public static void main(String[] args) {

        JFrame f = new JFrame("All Layouts Demo");
        f.setSize(600, 500);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabs = new JTabbedPane();

        tabs.add("FlowLayout", createFlowLayoutPanel());
        tabs.add("BorderLayout", createBorderLayoutPanel());
        tabs.add("GridLayout", createGridLayoutPanel());
        tabs.add("BoxLayout", createBoxLayoutPanel());
        tabs.add("GridBagLayout", createGridBagLayoutPanel());
        tabs.add("CardLayout", createCardLayoutPanel());

        f.add(tabs);

        f.setVisible(true);
    }

    // 1. FlowLayout Panel
    private static JPanel createFlowLayoutPanel() {

        JPanel p = new JPanel(new FlowLayout());

        p.add(new JButton("One"));
        p.add(new JButton("Two"));
        p.add(new JButton("Three"));
        p.add(new JButton("Four"));
        p.add(new JButton("Five"));

        return p;
    }

    // 2. BorderLayout Panel
    private static JPanel createBorderLayoutPanel() {

        JPanel p = new JPanel(new BorderLayout());

        p.add(new JButton("North"), BorderLayout.NORTH);
        p.add(new JButton("South"), BorderLayout.SOUTH);
        p.add(new JButton("East"), BorderLayout.EAST);
        p.add(new JButton("West"), BorderLayout.WEST);
        p.add(new JButton("Center"), BorderLayout.CENTER);

        return p;
    }

    // 3. GridLayout Panel
    private static JPanel createGridLayoutPanel() {

        JPanel p = new JPanel(new GridLayout(2, 3));

        for (int i = 1; i <= 6; i++) {
            p.add(new JButton("Button " + i));
        }

        return p;
    }

    // 4. BoxLayout Panel
    private static JPanel createBoxLayoutPanel() {

        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));

        p.add(new JButton("Button A"));
        p.add(new JButton("Button B"));
        p.add(new JButton("Button C"));
        p.add(new JButton("Button D"));

        return p;
    }

    // 5. GridBagLayout Panel
    private static JPanel createGridBagLayoutPanel() {

        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();

        c.insets = new Insets(5, 5, 5, 5);

        c.gridx = 0;
        c.gridy = 0;
        p.add(new JButton("Button 1"), c);

        c.gridx = 1;
        c.gridy = 0;
        p.add(new JButton("Button 2"), c);

        c.gridx = 0;
        c.gridy = 1;
        c.gridwidth = 2;
        p.add(new JButton("Wide Button"), c);

        return p;
    }

    // 6. CardLayout Panel
    private static JPanel createCardLayoutPanel() {

        JPanel cardPanel = new JPanel(new CardLayout());
        CardLayout card = (CardLayout) cardPanel.getLayout();

        JButton card1 = new JButton("Card 1 (Click to Go to Card 2)");
        JButton card2 = new JButton("Card 2 (Click to Go to Card 1)");

        cardPanel.add(card1, "First");
        cardPanel.add(card2, "Second");

        // Switch cards on button click
        card1.addActionListener(e -> card.show(cardPanel, "Second"));

        card2.addActionListener(e -> card.show(cardPanel, "First"));

        return cardPanel;
    }
}
