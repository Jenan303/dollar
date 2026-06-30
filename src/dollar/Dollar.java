package dollar;
import javax.swing.*;

import java.awt.*;



public class Dollar{



    public static void main(String[] args) {

 JFrame frame = new JFrame("Currency Converter");

        frame.setSize(400, 100);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField usdField = new JTextField(10);
 JLabel usdLabel = new JLabel(" US Dollar ");

        JLabel sarLabel = new JLabel(" = 0 SAR"); 
        JPanel panel = new JPanel();
        panel.add(usdField);
        panel.add(usdLabel);
        panel.add(sarLabel);

frame.add(panel, BorderLayout.CENTER);

        frame.setVisible(true);

        usdField.addActionListener(e -> {

            try {

                double usdAmount = Double.parseDouble(usdField.getText());

                double sarAmount = usdAmount * 3.75;

                sarLabel.setText(" = " + sarAmount + " SAR");

            } catch (NumberFormatException ex) {

                sarLabel.setText(" Invalid input");

            }

        });

    }

}

