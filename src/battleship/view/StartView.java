package battleship.view;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.*;
import battleship.Main;

/**
 * \brief Darstellung des Startfensters
 * 
 * Erzeugt die grafische Benutzeroberfläche für das Startfenster des Spiels. 
 * Es stellt die Benutzeroptionen bereit, um das Spiel zu starten, den Debug-Modus
 * zu aktivieren, die Spielregeln anzuzeigen oder das Spiel zu beenden.
 * 
 * @see Main Hauptklasse des Spiels
 * @see StartController Klasse zur Steuerung des Startfensters
 */
public class StartView {
	private JFrame window;
	private JButton playButton;
	private JButton debugButton;
	private JButton rulesButton;
	private JButton exitButton;
	
	/**
	 * \brief Konstruktor der StartView Klasse
	 * 
	 * Initialisiert das Fenster und andere GUI-Komponenten, wie Beschriftungen
	 * und Schaltflächen. Setzt das Layout und Design der Komponenten.
	 * Fügt ein Bild und einen Rand aus einem Bild hinzu.
	 */
	public StartView() {
		
		window = new JFrame("Battleship");
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setSize(1000, 600);
		window.setResizable(false);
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
		
		playButton = createButton("Play", 400, 230);		
		debugButton = createButton("Debug Off", 400, 350);
		rulesButton = createButton("Rules", 680, 230);
		exitButton = createButton("Exit", 680, 350);
		
		window.add(playButton);
		window.add(debugButton);
		window.add(rulesButton);
		window.add(exitButton);
		
		JLabel picture = new JLabel(new ImageIcon(Main.class.getResource("/battleship/resources/boat.png")));
		picture.setBounds(125, 175, 200, 200);
		window.add(picture);
        
		ImageIcon icon = new ImageIcon(ImageBorder.class.getResource("/battleship/resources/heart.png"));
        Image resizedImage = icon.getImage().getScaledInstance(50, 51, Image.SCALE_SMOOTH);
        ImageIcon resizedIcon = new ImageIcon(resizedImage);
        ImageBorder border = new ImageBorder(resizedIcon, new Color(255, 204, 229));

        JPanel panel = (JPanel) window.getContentPane();
        panel.setBorder(border);
        
       	window.setVisible(true);
		
	}
	
	/**
	 * \brief Erstellt eine Schaltfläche
	 * 
	 * Erstellt einen JButton mit unterschiedlichen Eigenschaften
	 * wie Text, Position und Design.
	 * 
	 * @param text Der angezeigte Text des Buttons
	 * @param x Die x-Koordinate des Buttons
	 * @param y Die y-Koordinate des Buttons
	 * @return Den erstellten JButton 
	 * @see GuiManager.createButton(text, fontSize)
	 */
	private JButton createButton(String text, int x, int y) {
		JButton button = GuiManager.createButton(text, 30);
		button.setBorder(BorderFactory.createLineBorder(new Color(255,102,178), 2));
		button.setBounds(x, y, 220, 80);
		return button;
	}
	
	/**
	 * \brief Zugriff auf den Play-Button
	 * 
	 * Gibt den Play-Button zurück, um auf Benutzeraktionen reagieren zu können.
	 * @see StartController Klasse
	 * @return Der Button zum Starten des Spiels
	 */
	public JButton getPlayButton() {
		return playButton;
	}
	
	/**
	 * \brief Zugriff auf den Debug-Button
	 * 
	 * Gibt den Debug-Button zurück, um auf Benutzeraktionen reagieren zu können.
	 * @see StartController Klasse
	 * @return Der Button zum Umschalten des Debug-Modus
	 */
	public JButton getDebugButton() {
		return debugButton;
	}
	
	/**
	 * \brief Setzt den Text des Debug-Buttons
	 *      
	 * Setzt den angezeigten Text des Debug-Buttons basierend auf dem aktuellen Status.
	 * @param text Der anzuzeigende Text
	 * @see StartController Klasse
	 */
	public void toggleDebugButton(String text) {
        debugButton.setText(text);
    }
	
	/**
     * \brief Zugriff auf den Rules-Button
     * 
     * Gibt den Rules-Button zurück, um auf Benutzeraktionen reagieren zu können.
     * @see StartController Klasse
     * @return Der Button zum Anzeigen der Spielregeln
     */
	public JButton getRulesButton() {
		return rulesButton;
	}
	
	/**
     * \brief Zugriff auf den Exit-Button
     *
     * Gibt den Exit-Button zurück, um auf Benutzeraktionen reagieren zu können.
     * @see StartController Klasse
     * @return Der Button zum Beenden des Spiels
     */
	public JButton getExitButton() {
		return exitButton;
	}
	
	/**
	 * \briet Zugriff auf das Startfenster
	 * 
	 * Gibt das Hauptfenster zurück, um auf Benutzeraktionen reagieren zu können.
	 * @see StartController Klasse
	 * @return Das Fenster der Startansicht
	 */
	public JFrame getWindow() {
		return window;
	}
	
	/**
     * \brief Klasse für Bildrand
     *
     * Implementiert einen Rand (Border) für das Fenster
     * aus einem Bild und einer Hintergrundfarbe.
     */
	public class ImageBorder implements Border {
		private final ImageIcon image;
		private final Color backgroundColor;
		
		 /**
         * \brief Konstruktor der ImageBorder Klasse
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
         * @param x Die x-Koordinate des Randes
         * @param y Die y-Koordinate des Randes
         * @param width Die Breite des Randes
         * @param height Die Höhe des Randes
         */
		public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
	    	g.setColor(backgroundColor);
	        g.fillRect(x, y, width, height);

            for (int i = x; i < width; i += image.getIconWidth()) {
            	g.drawImage(image.getImage(), i, y, null);		// oben
                g.drawImage(image.getImage(), i, y + height - image.getIconHeight(), null);		// unten
            }
            for (int i = y; i < height; i += image.getIconHeight()) {
            	g.drawImage(image.getImage(), x, i, null);		// links
                g.drawImage(image.getImage(), x + width - image.getIconWidth(), i, null);		// rechts
            }
        }
	        
        /**
         * \brief Gibt die Randeinsetzung zurück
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
         * Gibt an, ob der Rand undurchsichtig ist
         * @return True, wenn der Rand undurchsichtig ist, sonst False
         */
        public boolean isBorderOpaque() {
            return true;
        }
	}
}