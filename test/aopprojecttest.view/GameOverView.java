package aopprojecttest.view;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.Border;

import aopprojecttest.Main;

public class GameOverView {
	
	private JButton replayButton;
    private JButton reviewButton;
    private JButton exitButton;
    private JFrame window;

	public GameOverView(String winnerName) {
		
		// creates general window
		window = new JFrame();
		window.setTitle("Game Over");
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
	                new StartView(); // closing returns to start window
	            }
	        });
	        
	        // creates winner label
	        JLabel winnerLabel = new JLabel(winnerName + " has won the game!", SwingConstants.CENTER);
	        winnerLabel.setFont(new Font("Monospaced", Font.BOLD, 20));
	        winnerLabel.setForeground(new Color(255, 51, 153));
	        window.add(winnerLabel, BorderLayout.CENTER);
			
		// creates control panel
		JPanel controlPanel = new JPanel();
		controlPanel.setBackground(new Color(255, 204, 229));
	      
	            replayButton = createButton("Replay");
	            reviewButton = createButton("Review");
	            exitButton = createButton("Exit");
			
	        
	        controlPanel.add(exitButton);
	        controlPanel.add(reviewButton);
	        controlPanel.add(replayButton);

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
	
	private JButton createButton(String text) {
		JButton button = new JButton(text);
		button.setFont(new Font("Monospaced", Font.BOLD, 15));
        button.setBackground(new Color(255, 153, 204));
        button.setForeground(new Color(255, 51, 153));
        return button;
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
		    
	    	// draw image along edges
	        g.drawImage(image.getImage(), x, y, null); // top left
	        g.drawImage(image.getImage(), x + width - image.getIconWidth(), y, null); // top right
	        g.drawImage(image.getImage(), x, y + height - image.getIconHeight(), null); // bottom left
	        g.drawImage(image.getImage(), x + width - image.getIconWidth(), y + height - image.getIconHeight(), null); // bottom right
	        
	        // fill edges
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

	public void setReplayButtonAction(ActionListener actionListener) {
        replayButton.addActionListener(actionListener);
    }

    public void setReviewButtonAction(ActionListener actionListener) {
        reviewButton.addActionListener(actionListener);
    }

    public void setExitButtonAction(ActionListener actionListener) {
        exitButton.addActionListener(actionListener);
    }
    
    public void disposeWindow() {
        window.dispose();
    }
}
