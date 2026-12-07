import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Border {
    public static void main(String[] args) {
        JFrame f =  new JFrame("KBC");
        f.setSize(500, 100);
        f.setVisible(true);
                JPanel loginPanel = new JPanel();
loginPanel.setBorder(BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

// Border outer = BorderFactory.createLineBorder(Color.BLACK);
// Border inner = BorderFactory.createEmptyBorder(10, 10, 10, 10);
// loginPanel.setBorder(BorderFactory.createCompoundBorder(outer, inner));

loginPanel.add(new JLabel("Username:"));
loginPanel.add(new JTextField(10));


loginPanel.add(new JLabel("Password:"));
loginPanel.add(new JPasswordField(10));
f.add(loginPanel);

    }
}
