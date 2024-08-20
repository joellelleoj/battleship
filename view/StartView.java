package aopprojecttest.view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

import aopprojecttest.Main;


public class StartView {
    private JFrame window;
	private JButton onePlayerButton;
    private JButton twoPlayerButton;
    private JButton rulesButton;
    private JButton exitButton;
			
		public StartView() {
			window = new JFrame();
			window.setTitle("Battleship");
			window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			window.setResizable(false);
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
			
			onePlayerButton = createButton("1 Player", 400, 230);			
	        twoPlayerButton = createButton("2 Players", 400, 350);	        
	        rulesButton = createButton("Rules", 680, 230);
	        exitButton = createButton("Exit", 680, 350);


	        window.add(onePlayerButton);
	        window.add(twoPlayerButton);
	        window.add(rulesButton);
	        window.add(exitButton);
	        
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
		
			private JButton createButton(String text, int x, int y) {
				JButton button = new JButton(text);
				button.setFont(new Font("Monospaced", Font.BOLD, 30));
				button.setBackground(new Color(255,153,204));
				button.setForeground(new Color(255,51,153));
				//setBorder(BorderFactory.createLineBorder(new Color(255,102,178), 2));
				button.setBounds(x, y, 220, 80);
				return button;
			}
			
			
			public JButton getOnePlayerButton() { 
				return onePlayerButton; 
			}
			
			
		    public JButton getTwoPlayerButton() { 
		    	return twoPlayerButton; 
		    }
		    
		    public JButton getRulesButton() { 
		    	return rulesButton; 
		    }
		    
		    public JButton getExitButton() { 
		    	return exitButton; 
		    }
		    
		    public JFrame getWindow() {
		        return window;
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
