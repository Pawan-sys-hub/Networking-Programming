package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChoiceComp {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Choice Components");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 1));

        // JComboBox
        panel.add(new JLabel("Select Country:"));
        String[] countries = {"India", "USA", "UK"};
        JComboBox<String> combo = new JComboBox<>(countries);
        // panel.add(new JComboBox<>(countries));
        panel.add(combo);

        
        // JLabel selectJLabel = new JLabel("Appears here");


        // JRadioButton
        panel.add(new JLabel("Select Gender:"));
        JRadioButton male = new JRadioButton("Male");
        JRadioButton female = new JRadioButton("Female");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);
        JPanel genderPanel = new JPanel();
        genderPanel.add(male);
        genderPanel.add(female);
        panel.add(genderPanel);

        // JCheckBox
        panel.add(new JLabel("Select Hobbies:"));
        JPanel hobbyPanel = new JPanel();
       // panel.add(selectJLabel);

        hobbyPanel.add(new JCheckBox("Reading"));
        hobbyPanel.add(new JCheckBox("Gaming"));
        hobbyPanel.add(new JCheckBox("Travel"));




          


          //ActionListner
        //   combo.addActionListener(new ActionListener() {
  
        //       @Override
        //       public void actionPerformed(ActionEvent e) {
        //           String fruit = (String) combo.getSelectedItem();
        //           selectJLabel.setText("You selected" + fruit);
        //       }
              
        //   });



        panel.add(hobbyPanel);

      
        

        frame.add(panel);
        frame.setVisible(true);
    }
}
