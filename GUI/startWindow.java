package aopproject;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;

/**
* \brief GUI for starting window
*
* creates design of starting window
*
* @author Joelle 
* @see Board(), GameOverWindow(), ShipPlacement()
*/

public class startWindow {
	
	public startWindow() {
		
		// creates general window
		JFrame window = new JFrame();
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setResizable(false);
		window.setTitle("Battleship");
		window.setSize(1000, 600);
		window.getContentPane().setBackground(new Color(255, 204, 229));
		window.setLocationRelativeTo(null);
		window.setLayout(null);
		
		// creates labels
		JLabel titelLabel = new JLabel("BATTLESHIP GAME");
		titelLabel.setFont(new Font("Monospaced", Font.BOLD, 50));
		titelLabel.setForeground(new Color(255,102,178));
		titelLabel.setBounds(400, 70, 800, 50);
		window.add(titelLabel);
		
		JLabel label = new JLabel("Please Select ");
		label.setFont(new Font("Monospaced", Font.BOLD, 28));
		label.setForeground(new Color(255,102,178));
		label.setBounds(530, 150, 800, 40);
		window.add(label);
		
		
		// creates button for one player mode
		JButton onePlayer = new JButton("1 Player");
		onePlayer.setBounds(400, 230, 220, 80);
		onePlayer.setFont(new Font("Monospaced", Font.BOLD, 30));
		onePlayer.setBackground(new Color(255,153,204));
		onePlayer.setForeground(new Color(255,51,153));
		onePlayer.setBorder(BorderFactory.createLineBorder(new Color(255,102,178), 2));
		onePlayer.addActionListener(e -> onePlayerMode());
		onePlayer.addActionListener(e -> window.dispose());
		window.add(onePlayer);

		// creates button for two player mode
		JButton twoPlayer = new JButton("2 Players");
		twoPlayer.setBounds(400, 350, 220, 80);
		twoPlayer.setFont(new Font("Monospaced", Font.BOLD, 30));
		twoPlayer.setBackground(new Color(255,153,204));
		twoPlayer.setForeground(new Color(255,51,153));
		twoPlayer.setBorder(BorderFactory.createLineBorder(new Color(255,102,178), 2));
		twoPlayer.addActionListener(e -> twoPlayerMode());
		twoPlayer.addActionListener(e -> window.dispose());
		window.add(twoPlayer);

		// creates button to show rules window/class
		JButton rules = new JButton("Rules");
		rules.setBounds(680, 230, 220, 80);
		rules.setFont(new Font("Monospaced", Font.BOLD, 30));
		rules.setBackground(new Color(255,153,204));
		rules.setForeground(new Color(255,51,153));
		rules.setBorder(BorderFactory.createLineBorder(new Color(255,102,178), 2));
		rules.addActionListener(e -> new Rules());
		window.add(rules);

		// creates button to close window
		JButton exit = new JButton("Exit");
		exit.setBounds(680, 350, 220, 80);
		exit.setFont(new Font("Monospaced", Font.BOLD, 30));
		exit.setBackground(new Color(255,153,204));
		exit.setForeground(new Color(255,51,153));
		exit.setBorder(BorderFactory.createLineBorder(new Color(255,102,178), 2));
		exit.addActionListener(e->{System.exit(0);});
		window.add(exit);
		
		// adds picture
       		JLabel picture = new JLabel(new ImageIcon(Main.class.getResource("/aopproject/resources/icon.png")));
		picture.setBounds(125, 175, 200, 200);
		window.add(picture);
		
		// adds flower border
       		ImageIcon flowerIcon = new ImageIcon(Main.class.getResource("/aopproject/resources/ha.png"));
        	Image resizedImage = flowerIcon.getImage().getScaledInstance(50, 51, Image.SCALE_SMOOTH);  // adjust size 
        	ImageIcon resizedIcon = new ImageIcon(resizedImage);
        	Border flowerBorder = new ImageBorder(resizedIcon, new Color(255, 204, 229));
        	JPanel contentPanel = (JPanel) window.getContentPane();
        	contentPanel.setBorder(flowerBorder);

		window.revalidate();
        window.repaint();
		window.setVisible(true);
	}

	// could directly rewrite into button action listener?
	private void onePlayerMode() {
		new ShipPlacement(true);
	}
	
	private void twoPlayerMode() {
		new ShipPlacement(false);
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
}