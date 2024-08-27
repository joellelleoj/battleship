package battleship.view;

import javax.swing.*;
import java.awt.*;

/**
 * \brief Darstellung des Debug-Modus Fensters
 *
 * Erzeugt die grafische Benutzeroberfläche für den Debug-Modus.
 * Sie bietet Schaltflächen, um den Spielerzug zu wechseln, 
 * Nebel (Fog) zu entfernen oder anzuwenden, und das Spiel automatisch zu gewinnen.
 * Zusätzlich wird eine Legende zur Erklärung der Farben und Symbole angezeigt.
 *
 * @see DebugMode Die Klasse zur Steuerung des Debug-Modus Fensters
 * @see GameBoardView Das Spielfeld, neben der dieses Fenster angezeigt wird.
 */
public class DebugModeView {
    private JFrame window;
    private JButton switchTurnButton;
    private JButton removeFogButton;
    private JButton applyFogButton;
    private JButton autoWinButton;

    /**
     * \brief Konstruktor der DebugModeView Klasse
     *
     * Initialisiert das Fenster und die zugehörigen GUI-Komponenten für den Debug-Modus.
     */
    public DebugModeView() {
        window = new JFrame("Debug Options");
        window.setResizable(false); 
        window.setSize(300, 500);
        window.getContentPane().setBackground(new Color(255, 204, 229));
        window.setLayout(new BoxLayout(window.getContentPane(), BoxLayout.Y_AXIS));
    	window.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        
        int x = GameBoardView.getWindow().getX() + GameBoardView.getWindow().getWidth();
        int y = GameBoardView.getWindow().getY();
        window.setLocation(x + 10, y + 50);

        switchTurnButton = createButton("Switch Player");
        applyFogButton = createButton("Apply Fog");
        removeFogButton = createButton("Remove Fog");
        autoWinButton = createButton("Win Game");

        window.add(Box.createRigidArea(new Dimension(0, 10))); 
        window.add(switchTurnButton);
        window.add(Box.createRigidArea(new Dimension(0, 10))); 
        window.add(applyFogButton);
        window.add(Box.createRigidArea(new Dimension(0, 10))); 
        window.add(removeFogButton);
        window.add(Box.createRigidArea(new Dimension(0, 10))); 
        window.add(autoWinButton);
        window.add(Box.createRigidArea(new Dimension(0, 20)));

        window.add(createLegendPanel());
        
        window.setVisible(true);
    }

    /**
	 * \brief Erstellt eine Schaltfläche
	 * 
	 * Erstellt einen JButton mit unterschiedlichen Eigenschaften
	 * 
	 * @param text Der angezeigte Text des Buttons
	 * @see GuiManager.createButton(text, fontSize)
	 * @return Den erstellten JButton 
	 */
    private JButton createButton(String text) {
        JButton button = GuiManager.createButton(text, 15);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        return button;
    }
    
    /**
     * \brief Erstellt das Panel für die Legende
     *
     * Erstellt und konfiguriert das Panel, das die Legende der Farben und Symbole enthält.
     *
     * @return Das erstellte Panel für die Legende
     */
    private JPanel createLegendPanel() {        
    	JPanel legendPanel = new JPanel();
        legendPanel.setLayout(new BoxLayout(legendPanel, BoxLayout.Y_AXIS));
    	legendPanel.setBorder(BorderFactory.createTitledBorder("Color Guide:"));
    	legendPanel.setBackground(new Color(255, 204, 229));
    	
    	legendPanel.add(createLegendItem("Hit Ship", null));
    	legendPanel.add(createLegendItem("Miss", new Color(24, 168, 216)));
    	legendPanel.add(createLegendItem("Hidden/Unknown", Color.white));
    	legendPanel.add(createLegendItem("Marking", new Color(0, 255, 128)));
    	legendPanel.add(createLegendItem("Ship Placement", new Color(255, 153, 204)));
    	legendPanel.add(createLegendItem("Water (Unhit)", new Color(204, 255, 255)));

		return legendPanel;
    }
    
    /**
     * \brief Erstellt ein Element der Legende
     *
     * Erstellt ein einzelnes Element der Legende mit einer Farbkodierung und einer Beschreibung.
     *
     * @param text Die Beschreibung des Elements
     * @param color Die Farbe des Elements (wenn null, wird ein Symbol angezeigt)
     * @return Das erstellte Panel für das Legendenelement
     */
    private JPanel createLegendItem(String text, Color color) {
    	JPanel itemPanel = new JPanel(new BorderLayout());
    	itemPanel.setBackground(new Color(255,204, 229));
    	
    	JLabel colorLabel = new JLabel();
        colorLabel.setPreferredSize(new Dimension(30, 30));
        if (color != null) {
            colorLabel.setOpaque(true);
            colorLabel.setBackground(color);
        } else {
            ImageIcon resizedIcon = GuiManager.createImageIcon(30, 30);
            colorLabel.setIcon(resizedIcon);
            colorLabel.setPreferredSize(new Dimension(30, 30));
        }

    	JLabel descriptionLabel = new JLabel(text);
    	descriptionLabel.setFont(new Font("Monospaced", Font.BOLD, 15));
    	descriptionLabel.setForeground(new Color(255, 51, 153));
    	
    	itemPanel.add(colorLabel, BorderLayout.WEST);
    	itemPanel.add(descriptionLabel, BorderLayout.CENTER);
        itemPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
    	return itemPanel;
    }

    /**
     * \brief Zugriff auf den Switch-Turn-Button 
     *
     * Gibt die Schaltfläche zurück, die verwendet wird, um den Spielerzug zu wechseln.
     *
     * @return Die Schaltfläche zum Spielerwechsel
     * @see DebugModeController
     */
    public JButton getswitchTurnButton() {
        return switchTurnButton;
    }
    
    /**
     * \brief Zugriff auf den Apply-Fog-Button 
     *
     * Gibt die Schaltfläche zurück, die verwendet wird, um die Platzierungen wieder zu verstecken.
     *
     * @return Die Schaltfläche zum Anwenden des Nebels (Fog)
     * @see DebugModeController
     */
    public JButton getApplyFogButton() {
    	return applyFogButton;
    }

    /**
     * \brief Zugriff auf den Remove-Fog-Button
     *
     * Gibt die Schaltfläche zurück, die verwendet wird, um die versteckten Platzierungen aufzudecken.
     *
     * @return Die Schaltfläche zum Entfernen des Nebels (Fog)
     * @see DebugModeController
     */
    public JButton getRemoveFogButton() {
        return removeFogButton;
    }

	/**
     * \brief Zugriff auf den Auto-Win-Button
     *
     * Gibt die Schaltfläche zurück, die verwendet wird, um das Spiel automatisch zu beenden.
     *
     * @return Die Schaltfläche zum automatischen Gewinn des Spiels
     * @see DebugModeController
     */
    public JButton getautoWinButton() {
        return autoWinButton;
    }


    /**
     * \brief Setzt das Debug-Modus Fenster sichtbar
     *
     * Zeigt das Fenster des Debug-Modus an.
     */
    public void setWindowVisible() {
        window.setVisible(true);
    }

    /**
     * \brief Schließt das Debug-Modus Fenster
     *
     * Schließt das Fenster des Debug-Modus.
     *
     * @see DebugModeController
     */
    public void disposeWindow() {
        window.dispose();
    }
}


