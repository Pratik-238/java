// Develop a menu-driven GUI application using Swing components. The 
// application should include a menu bar with options for File (with sub-options New, Open, Save, Save As, Exit) and Edit (with sub-options Cut, Copy, Paste). Implement basic functionalities for each menu option. 

//  -options under each menu. 

// respective actions (e.g., display a dialog for New/Open, save a file for Save, exit the application for Exit, etc.). 

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class practical12 {

    public static void main(String[] args) {

        // Run GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
    }

    private static void createAndShowGUI() {

        JFrame frame = new JFrame("Menu Driven GUI Application");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        frame.setLayout(new BorderLayout());

        // Main text area for experimenting with Edit menu
        JTextArea textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        JMenuBar menuBar = new JMenuBar();

        // -------- File Menu --------
        JMenu fileMenu = new JMenu("File");

        JMenuItem newItem = new JMenuItem("New");
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem saveAsItem = new JMenuItem("Save As");
        JMenuItem exitItem = new JMenuItem("Exit");

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.add(saveAsItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        // -------- Edit Menu --------
        JMenu editMenu = new JMenu("Edit");

        JMenuItem cutItem = new JMenuItem("Cut");
        JMenuItem copyItem = new JMenuItem("Copy");
        JMenuItem pasteItem = new JMenuItem("Paste");

        editMenu.add(cutItem);
        editMenu.add(copyItem);
        editMenu.add(pasteItem);

        menuBar.add(fileMenu);
        menuBar.add(editMenu);

        frame.setJMenuBar(menuBar);

        // -------- Implement Actions --------

        // New File Action
        newItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.setText("");
                JOptionPane.showMessageDialog(frame, "New File Created");
            }
        });

        // Open File Action
        openItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                JFileChooser chooser = new JFileChooser();

                int result = chooser.showOpenDialog(frame);

                if (result == JFileChooser.APPROVE_OPTION) {

                    File file = chooser.getSelectedFile();

                    try {
                        BufferedReader reader = new BufferedReader(new FileReader(file));

                        textArea.setText("");

                        String line;

                        while ((line = reader.readLine()) != null) {
                            textArea.append(line + "\n");
                        }

                        reader.close();

                        JOptionPane.showMessageDialog(frame, "File Opened Successfully");

                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(frame, "Error Opening File");
                    }
                }
            }
        });

        // Save File Action
        saveItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                JFileChooser chooser = new JFileChooser();

                int result = chooser.showSaveDialog(frame);

                if (result == JFileChooser.APPROVE_OPTION) {

                    File file = chooser.getSelectedFile();

                    try {
                        FileWriter writer = new FileWriter(file);

                        writer.write(textArea.getText());

                        writer.close();

                        JOptionPane.showMessageDialog(frame, "File Saved Successfully");

                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(frame, "Error Saving File");
                    }
                }
            }
        });

        // Save As Action (Same as Save for demo purpose)
        saveAsItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Use Save option to Save As a new file.");
            }
        });

        // Exit Action
        exitItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Exiting Application");
                System.exit(0);
            }
        });

        // -------- Edit Menu Functionalities --------

        cutItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.cut();
            }
        });

        copyItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.copy();
            }
        });

        pasteItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.paste();
            }
        });

        frame.setVisible(true);
    }
}
