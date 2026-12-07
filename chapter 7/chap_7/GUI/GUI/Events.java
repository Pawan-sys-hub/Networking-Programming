package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Events {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Event Demo");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();

        JButton button = new JButton("Click Me");
        JTextField textField = new JTextField(10);
        JCheckBox checkBox = new JCheckBox("Subscribe");
        JComboBox<String> comboBox = new JComboBox<>(new String[]{"Red", "Green", "Blue"});

        // Add events
        button.addActionListener(e -> System.out.println("Button clicked"));
        textField.addActionListener(e -> System.out.println("Text: " + textField.getText()));
        checkBox.addItemListener(e -> System.out.println("Subscribed: " + checkBox.isSelected()));
        comboBox.addActionListener(e -> System.out.println("Color: " + comboBox.getSelectedItem()));

        panel.add(button);
        panel.add(textField);
        panel.add(checkBox);
        panel.add(comboBox);

        frame.add(panel);
        frame.setVisible(true);
    }
}

