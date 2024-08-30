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
 */
public class StartView implements ViewIF {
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
        panel.setBorder(createBorder());
        
       	window.setVisible(true);
		
	}
    
    @Override
    public JFrame getWindow() {
        return window;
    }
    
    @Override
   	public JButton getButton(String text) {
           switch (text) {
               case "playButton":
                   return playButton;
               case "debugButton":
                   return debugButton;
               case "rulesButton":
                   return rulesButton;
               case "exitButton":
                   return exitButton;
               default:
                   return null; 
           }
       }
	
    
	/**
	 * \brief Erstellt eine Schaltfläche
	 * 
	 * Erstellt einen JButton mit unterschiedlichen Eigenschaften
	 * wie Text, Position und Design.
	 * @param text Der angezeigte Text des Buttons
	 * @param x Die x-Koordinate des Buttons
	 * @param y Die y-Koordinate des Buttons
	 * @return Den erstellten JButton 
	 */
	private JButton createButton(String text, int x, int y) {
		JButton button = GuiManager.createButton(text, 30);
		button.setBorder(BorderFactory.createLineBorder(new Color(255,102,178), 2));
		button.setBounds(x, y, 220, 80);
		return button;
	}

	
	/**
	 * \brief Setzt den Text des Debug-Buttons
	 *      
	 * Setzt den angezeigten Text des Debug-Buttons basierend auf dem aktuellen Status.
	 * @param text Der anzuzeigende Text
	 */
	public void toggleDebugButton(String text) {
        debugButton.setText(text);
    }
	
	
	/**
     * \brief Methode für Bildrand
     *
     * Implementiert einen Rand (Border) für das Fenster
     * aus einem Bild.
     */
	private Border createBorder() {
		ImageIcon icon = new ImageIcon(Main.class.getResource("/battleship/resources/heart.png"));
        Image resizedImage = icon.getImage().getScaledInstance(39, 40, Image.SCALE_SMOOTH);
        ImageIcon resizedIcon = new ImageIcon(resizedImage);
        Border border =  BorderFactory.createMatteBorder(40, 40, 40, 40, resizedIcon);
        return border;
	}

}