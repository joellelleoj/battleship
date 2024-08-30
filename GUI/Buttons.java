package aopproject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Buttons extends JButton {
	
    private boolean isShip;
    private static final Color missColor = new Color(173, 216, 230);
    private static final ImageIcon hitIcon = new ImageIcon(Main.class.getResource("/aopproject/resources/x.png"));

    public Buttons(boolean isShip) {
        this.isShip = isShip;
        this.setBackground(Color.WHITE);
        this.addActionListener(new ButtonClickListener());
    }

    // marks button as ship or water accordingly
    private class ButtonClickListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (isShip) {
                setIcon(resizeIcon(hitIcon, getWidth(), getHeight()));
            } else {
                setBackground(missColor);
            }
            // setEnabled(false);
        }
    }

    // resizes png to fit button
    private ImageIcon resizeIcon(ImageIcon icon, int width, int height) {
        Image image = icon.getImage(); // transform it 
        Image resizedImage = image.getScaledInstance(width, height,  java.awt.Image.SCALE_SMOOTH); // scale it smoothly
        return new ImageIcon(resizedImage);  // transform it back
    }
}