package aopprojecttest.view;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class CoinTossView {
	private JButton tossButton;
    private JLabel resultLabel;
    private JFrame window;
    
    public CoinTossView() {

	// creates general window
    	window = new JFrame();
    	window.setTitle("Coin Toss");
    	window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    	window.setSize(400, 200);
    	window.setResizable(false);
    	window.setLocationRelativeTo(null);
    	window.setLayout(new BorderLayout());

        // label to display result
        resultLabel = new JLabel("Click the button to toss the coin!", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Monospaced", Font.BOLD, 18));
        resultLabel.setForeground(new Color(255, 102, 178));

        // button for coin toss
        tossButton = new JButton("Toss Coin");
        tossButton.setFont(new Font("Monospaced", Font.BOLD, 20));
        tossButton.setBackground(new Color(255, 153, 204));
        tossButton.setForeground(new Color(255, 51, 153));

        window.add(resultLabel, BorderLayout.CENTER);
        window. add(tossButton, BorderLayout.SOUTH);
        window.setVisible(true);
    }

    public void setTossButtonAction(ActionListener actionListener) {
        tossButton.addActionListener(actionListener);
    }

    public void setResultText(String text) {
        resultLabel.setText(text);
    }

    public void setTossButtonText(String text) {
        tossButton.setText(text);
    }

    public void removeTossButtonActionListeners() {
        for (ActionListener al : tossButton.getActionListeners()) {
            tossButton.removeActionListener(al);
        }
    }
    
    public void disposeWindow() {
        window.dispose();
    }
}