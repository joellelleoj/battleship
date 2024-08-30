package aopproject;

import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.*;

/**
* \brief GUI for coin toss window
*
* creates design of coin toss window, is called for when ShipPlacement is confirmed
* determines the player that starts: enables the first players grid and disables the other
*
* @author Joelle 
* @see ShipPlacement(), Board()
*/

public class CoinToss {
	
    private Random random = new Random();
    private int tossResult = random.nextInt(2); 	// 0 for Player 1, 1 for Player 2

    public CoinToss() {

	// creates general window
        JFrame coinTossWindow = new JFrame("Coin Toss");
        coinTossWindow.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        coinTossWindow.setSize(400, 200);
        coinTossWindow.setResizable(false);
        coinTossWindow.setLocationRelativeTo(null);
        coinTossWindow.setLayout(new BorderLayout());

        // label to display result
        JLabel resultLabel = new JLabel("Click the button to toss the coin!", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Monospaced", Font.BOLD, 18));
        resultLabel.setForeground(new Color(255, 102, 178));

        // button for coin toss
        JButton tossButton = new JButton("Toss Coin");
        tossButton.setFont(new Font("Monospaced", Font.BOLD, 20));
        tossButton.setBackground(new Color(255, 153, 204));
        tossButton.setForeground(new Color(255, 51, 153));

        // action listener for button
        tossButton.addActionListener(new ActionListener() {

		public void actionPerformed(ActionEvent e) {
                String resultText;
                if (tossResult == 0) {
                    resultText = "Player 1 starts!";
                } else {
                    resultText = "Player 2 starts!";
                }
		
		// change button to start game
                resultLabel.setText(resultText);
                tossButton.setText("Start Game"); 
                tossButton.removeActionListener(this);
                tossButton.addActionListener(new StartGameAction(coinTossWindow));
            }
        });

        coinTossWindow.add(resultLabel, BorderLayout.CENTER);
        coinTossWindow.add(tossButton, BorderLayout.SOUTH);
        coinTossWindow.setVisible(true);
    }

    private class StartGameAction implements ActionListener {
        private JFrame coinTossWindow;

        public StartGameAction(JFrame coinTossWindow) {
            this.coinTossWindow = coinTossWindow;
        }

        public void actionPerformed(ActionEvent e) {
            boolean isPlayerOneStarting = tossResult == 0;
            coinTossWindow.dispose();
            new Board(isPlayerOneStarting); // start game with the correct player enabled
        }
    }
}