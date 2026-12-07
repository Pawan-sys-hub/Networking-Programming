package GUI;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.*;

public class Test{

    public static void main(String[] args){

          // Create a new JFrame (window)
        JFrame frame = new JFrame("BorderLayout Example");
        
 // Set the default close operation so the program exits when the window is closed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
 // Set the layout of the JFrame to BorderLayout
 frame.setLayout(null);
        frame.setLayout(new BorderLayout());

         // Create buttons for each region
        JButton northButton = new JButton("North");
        JButton southButton = new JButton("South");
        JButton eastButton = new JButton("East");
        JButton westButton = new JButton("West");
        JButton centerButton = new JButton("Center");


         // Add the buttons to the respective regions of the BorderLayout
         frame.add(northButton, BorderLayout.NORTH);
         frame.add(southButton, BorderLayout.SOUTH);
         frame.add(eastButton, BorderLayout.EAST);
         frame.add(westButton, BorderLayout.WEST);
         frame.add(centerButton, BorderLayout.CENTER);  

         // Set the size of the window
        frame.setSize(400, 300);

        // Make the window visible
               frame.setVisible(true);
        
    }
}