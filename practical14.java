// Develop a Java program that demonstrates custom events and listeners. 
// Create a scenario where an alarm system is triggered when a button is pressed. Implement custom event classes and listeners to handle the alarm eventCreate a JFrame. 

// interface (e.g., AlarmListener).  t the AlarmListener interface in a class responsible for handling 
// the alarm event. 

import java.util.EventObject;
import java.util.EventListener;

import javax.swing.*;
import java.awt.FlowLayout;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;

// -------- Custom Event Class --------
class AlarmEvent extends EventObject {

    private String message;

    public AlarmEvent(Object source, String message) {
        super(source);
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}

// -------- Custom Listener Interface --------
interface AlarmListener extends EventListener {
    void alarmRaised(AlarmEvent e);
}

// -------- Custom Button that Fires AlarmEvent --------
class AlarmButton extends JButton {

    private List<AlarmListener> listeners = new ArrayList<>();

    public AlarmButton(String text) {
        super(text);

        // Normal anonymous inner class listener
        this.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                fireAlarm();
            }
        });
    }

    public void addAlarmListener(AlarmListener l) {
        listeners.add(l);
    }

    private void fireAlarm() {

        AlarmEvent event = new AlarmEvent(this, "Alarm has been triggered!");

        for (AlarmListener l : listeners) {
            l.alarmRaised(event);
        }
    }
}

// -------- Handler Class Implementing AlarmListener --------
class AlarmHandler implements AlarmListener {

    public void alarmRaised(AlarmEvent e) {

        JOptionPane.showMessageDialog(null,
                "ALARM RECEIVED!\nMessage: " + e.getMessage());
    }
}

// -------- Main GUI Application --------
public class practical14 {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Custom Event - Alarm System");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        AlarmButton alarmButton = new AlarmButton("Trigger Alarm");

        // Register custom listener
        alarmButton.addAlarmListener(new AlarmHandler());

        frame.add(alarmButton);

        frame.setVisible(true);
    }
}
