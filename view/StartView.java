package aopprojecttest.view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

import aopprojecttest.Main;

/**
 * \brief Darstellung der Startansicht
 *
 * Die Klasse erzeugt die grafische Benutzeroberfläche für die Startansicht des Spiels. 
 * Sie enthält verschiedenen GUI-Komponente wie Schaltflächen zur Auswahl der Spielmodi, 
 * Beschriftungen und Bilder.
 *
 * @see Main Klasse, StartController Klasse, resources
 */
public class StartView {
    private JFrame window;
	private JButton onePlayerButton;
    private JButton twoPlayerButton;
    private JButton debugButton;
    private JButton rulesButton;
    
    	/**
     	* \brief Konstruktor der StartView Klasse
     	*
     	* Initialisiert das Fenster und andere GUI-Komponenten.
     	* Setzt auch das Layout und fügt benutzerdefinierte Ränder hinzu.
     	*/
		public StartView() {
			
			window = new JFrame("Battleship");
			window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			window.setResizable(false);
			window.setSize(1000, 600);
			window.getContentPane().setBackground(new Color(255, 204, 229));
			window.setLocationRelativeTo(null);
			window.setLayout(null);
			
			JLabel titelLabel = new JLabel("BATTLESHIP GAME");
			titelLabel.setFont(new Font("Monospaced", Font.BOLD, 50));
			titelLabel.setForeground(new Color(255,102,178));
			titelLabel.setBounds(400, 70, 800, 50);
			window.add(titelLabel);
			
			JLabel label = new JLabel("Please Select:");
			label.setFont(new Font("Monospaced", Font.BOLD, 28));
			label.setForeground(new Color(255,102,178));
			label.setBounds(530, 150, 800, 40);
			window.add(label);
			
			onePlayerButton = createButton("1 Player", 400, 230);			
	        twoPlayerButton = createButton("2 Players", 400, 350);	        
	        debugButton = createButton("Debug", 680, 230);
	        rulesButton = createButton("Rules", 680, 350);

	        window.add(onePlayerButton);
	        window.add(twoPlayerButton);
	        window.add(debugButton);
	        window.add(rulesButton);
	        
	        JLabel picture = new JLabel(new ImageIcon(Main.class.getResource("/aopproject/resources/icon.png")));
			picture.setBounds(125, 175, 200, 200);
			window.add(picture);
	        
			ImageIcon icon = new ImageIcon(ImageBorder.class.getResource("/aopproject/resources/ha.png"));
	        Image resizedImage = icon.getImage().getScaledInstance(50, 51, Image.SCALE_SMOOTH);
	        ImageIcon resizedIcon = new ImageIcon(resizedImage);
	        ImageBorder border = new ImageBorder(resizedIcon, new Color(255, 204, 229));

	        JPanel panel = (JPanel) window.getContentPane();
	        panel.setBorder(border);
	        
	       	window.setVisible(true);
			
		}	
		
			/**
			 * \brief Erstellt einen Button
			 *
			 * Erstellt einen JButton mit unterschiedlichen Eigenschaften wie Text, Position und Design.
			 *
			 * @param text Der angezeigte Text des Buttons
			 * @param x Die X-Koordinate für die Position des Buttons
			 * @param y Die Y-Koordinate für die Position des Buttons
			 * @return Gibt den erstellten JButton zurück
			 */
			private JButton createButton(String text, int x, int y) {
				JButton button = new JButton(text);
				button.setFont(new Font("Monospaced", Font.BOLD, 30));
				button.setBackground(new Color(255,153,204));
				button.setForeground(new Color(255,51,153));
				button.setBorder(BorderFactory.createLineBorder(new Color(255,102,178), 2));
				button.setBounds(x, y, 220, 80);
				return button;
			}
			
			/**
		     * \brief Zugriff auf den OnePlayerButton
		     *
		     * Gibt den Button für den Einzelspieler-Modus zurück.
		     *
		     * @return Der Button für den Einzelspieler-Modus
		     */
			public JButton getOnePlayerButton() { 
				return onePlayerButton; 
			}
			
			 /**
		     * \brief Zugriff auf den TwoPlayerButton
		     *
		     * Gibt den Button für den Zweispieler-Modus zurück.
		     *
		     * @return Der Button für den Zweispieler-Modus
		     */
		    public JButton getTwoPlayerButton() { 
		    	return twoPlayerButton; 
		    }
		    
		    /**
		     * \brief Zugriff auf den DebugButton
		     *
		     * Gibt den Button für den Debug-Modus zurück.
		     *
		     * @return Der Button für den Debug-Modus
		     */
		    public JButton getDebugButton() { 
		    	return debugButton; 
		    }
		    
		    /**
		     * \brief Zugriff auf den RulesButton
		     *
		     * Gibt den Button für das Beenden des Spiels zurück.
		     *
		     * @return Der Button zum Beenden des Spiels
		     */
		    public JButton getRulesButton() { 
		    	return rulesButton; 
		    }
		    
		    /**
		     * \brief Zugriff auf das Hauptfenster
		     *
		     * Gibt das Hauptfenster der Startansicht zurück.
		     *
		     * @return Das Hauptfenster der Startansicht
		     */
		    public JFrame getWindow() {
		        return window;
		    }
		    
		    /**
		     * \brief Klasse für Bildrand
		     *
		     * Klasse implementiert einen Rand (Border) für das Fenster
		     * aus einem Bild und einer Hintergrundfarbe.
		     *
		     */
		    public class ImageBorder implements Border {
		        private final ImageIcon image;
		        private final Color backgroundColor;
		        
		        /**
		         * \brief Konstruktor für den Bildrand
		         *
		         * Initialisiert den Rand mit dem gegebenen Bild und der Hintergrundfarbe.
		         *
		         * @param image Das Bild, das für den Rand verwendet wird
		         * @param backgroundColor Die Hintergrundfarbe des Randes
		         */
		        public ImageBorder(ImageIcon image, Color backgroundColor) {
		        	this.image = image;
			        this.backgroundColor = backgroundColor;
		        }
		        
		        /**
		         * \brief Zeichnet den Rand
		         *
		         * Zeichnet den Rand um die Komponente.
		         *
		         * @param c Die Komponente, die den Rand verwendet
		         * @param g Das Grafik-Objekt zum Zeichnen des Randes
		         * @param x Die X-Koordinate des Randes
		         * @param y Die Y-Koordinate des Randes
		         * @param width Die Breite des Randes
		         * @param height Die Höhe des Randes
		         */
		        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
			    	g.setColor(backgroundColor);
			        g.fillRect(x, y, width, height);

		            for (int i = x; i < width; i += image.getIconWidth()) {
		            	g.drawImage(image.getImage(), i, y, null);		// Top border
		                g.drawImage(image.getImage(), i, y + height - image.getIconHeight(), null);		// Bottom border
		            }
		            for (int i = y; i < height; i += image.getIconHeight()) {
		            	g.drawImage(image.getImage(), x, i, null);		// Left border
		                g.drawImage(image.getImage(), x + width - image.getIconWidth(), i, null);		// Right border
		            }
		        }
		        
		        /**
		         * \brief Gibt die Randeinsetzung zurück
		         *
		         * Gibt die Einsetzung (Insets) des Randes zurück.
		         *
		         * @param c Die Komponente, die den Rand verwendet
		         * @return Die Insets des Randes
		         */
		        public Insets getBorderInsets(Component c) {
			        return new Insets(image.getIconHeight(), image.getIconWidth(), image.getIconHeight(), image.getIconWidth());
		        }

		        /**
		         * \brief Überprüft die Deckkraft des Randes
		         *
		         * Gibt zurück, ob der Rand undurchsichtig ist.
		         *
		         * @return True, wenn der Rand undurchsichtig ist. Sonst False
		         */
		        public boolean isBorderOpaque() {
		            return true;
		        }
		  }	
	}
