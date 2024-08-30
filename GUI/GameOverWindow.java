package aopproject;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.*;

public class GameOverWindow {
	
	public GameOverWindow(String winner) {
		
	// creates general window
	JFrame window = new JFrame("Game Over");
	window.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        window.setSize(400, 260);
        window.setResizable(false);
        window.setLocationRelativeTo(null);
        window.getContentPane().setBackground(new Color(255, 204, 229));
        window.setLayout(new BorderLayout());

        window.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                window.dispose();
                new startWindow(); // closing returns to start window
            }
        });
        
        // creates winner label
        JLabel winnerLabel = new JLabel(winner + " has won the game!", SwingConstants.CENTER);
        winnerLabel.setFont(new Font("Monospaced", Font.BOLD, 20));
        winnerLabel.setForeground(new Color(255, 51, 153));
		window.add(winnerLabel, BorderLayout.CENTER);
		
	// creates control panel
	JPanel controlPanel = new JPanel();
	controlPanel.setBackground(new Color(255, 204, 229));
		
	// creates exit button
	JButton exitButton = new JButton("Exit");
	exitButton.setFont(new Font("Monospaced", Font.BOLD, 15));
        exitButton.setBackground(new Color(255, 153, 204));
        exitButton.setForeground(new Color(255, 51, 153));
        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                window.dispose();
                new startWindow(); // goes back to start window
            }
        });	
        
     	// creates review button
        JButton reviewButton = new JButton("Review");
        reviewButton.setFont(new Font("Monospaced", Font.BOLD, 15));
        reviewButton.setBackground(new Color(255, 153, 204));
        reviewButton.setForeground(new Color(255, 51, 153));
        reviewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
		//    
                // debug mode
                // 
                JOptionPane.showMessageDialog(window, "debug mode under construction.");
            }
        });

		
        // !!!! have to make sure that it goes back to the mode that was previously picked
    	// creates play again button
        JButton playAgainButton = new JButton("Play Again");
        playAgainButton.setFont(new Font("Monospaced", Font.BOLD, 15));
        playAgainButton.setBackground(new Color(255, 153, 204));
        playAgainButton.setForeground(new Color(255, 51, 153));
        playAgainButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	window.dispose();
                new ShipPlacement(false); // starts new game by going back to the placement window
            }
        });

        controlPanel.add(exitButton);
        controlPanel.add(reviewButton);
        controlPanel.add(playAgainButton);

        window.add(controlPanel, BorderLayout.SOUTH);

     	// adds border
        ImageIcon flowerIcon = new ImageIcon(Main.class.getResource("/aopproject/resources/ha.png"));
        Image resizedImage = flowerIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);  // adjust size 
        ImageIcon resizedIcon = new ImageIcon(resizedImage);
      
        Border flowerBorder = new ImageBorder(resizedIcon, new Color(255, 204, 229));
        JPanel contentPanel = (JPanel) window.getContentPane();
        contentPanel.setBorder(flowerBorder);

	window.revalidate();
        window.repaint();
	window.setVisible(true);
	}
	
	
	class ImageBorder implements Border {
	    private final ImageIcon image;
	    private final Color backgroundColor;

	    public ImageBorder(ImageIcon image, Color backgroundColor) {
	        this.image = image;
	        this.backgroundColor = backgroundColor;
	        
	    }
		
	    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
	    	g.setColor(backgroundColor);
	        g.fillRect(x, y, width, height);

		// draw image along  edges
	        g.drawImage(image.getImage(), x, y, null); // top left
	        g.drawImage(image.getImage(), x + width - image.getIconWidth(), y, null); // top right
	        g.drawImage(image.getImage(), x, y + height - image.getIconHeight(), null); // bottom left
	        g.drawImage(image.getImage(), x + width - image.getIconWidth(), y + height - image.getIconHeight(), null); // bottom right
	        
	        // fill  edges
	        for (int i = x + image.getIconWidth(); i < width - image.getIconWidth(); i += image.getIconWidth()) {
	            g.drawImage(image.getImage(), i, y, null); // top
	            g.drawImage(image.getImage(), i, y + height - image.getIconHeight(), null); // bottom
	        }
	        for (int i = y + image.getIconHeight(); i < height - image.getIconHeight(); i += image.getIconHeight()) {
	            g.drawImage(image.getImage(), x, i, null); // left
	            g.drawImage(image.getImage(), x + width - image.getIconWidth(), i, null); // right
	        }
	    }

	    public Insets getBorderInsets(Component c) {
	        return new Insets(image.getIconHeight(), image.getIconWidth(), image.getIconHeight(), image.getIconWidth());
	    }

	    
	    public boolean isBorderOpaque() {
	        return true;
	    }
	}
}