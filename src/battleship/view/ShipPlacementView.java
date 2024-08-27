package battleship.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import battleship.controller.StartController;

/**
 * \brief Darstellung des Fensters zur Schiffplazierung
 * 
 * Erzeugt die grafische Benutzeroberfläche für das Platzieren der Schiffe.
 * Es stellt ein 10x10 Gitter sowie Schaltflächen für das Drehen, Rückgängigmachen
 * und Bestätigen der Schiffplatzierung bereit.
 * 
 * @see ShipPlacementController Klasse zur Steuerung der Schiffplatzierung
 */
public class ShipPlacementView {
	private JFrame window;
	private JButton[][] gridButtons = new JButton[10][10];
    private JButton rotateButton;
    private JButton undoButton;
    private JButton confirmButton;
    private JLabel shipDescriptionLabel;
    
    /**
     * \brief Konstruktor der ShipPlacementView Klasse
     * 
     * Initialisiert das Fenster und die zugehörigen GUI-Komponenten. 
     * Es wird ein 10x10 Gitter angezeigt mit Beschriftung der x- und y-Achsen, 
     * sowie mehrere Schaltflächen. Setzt das Layout und Design der Komponenten.
     * 
     * @param name Der Name des Spielers, der seine Schiffe platziert
     * @see StartView Die Startansicht, zu der zurückgekehrt wird, wenn das Fenster geschlossen wird.
     * @see StartController Die Steuerungsklasse für die Startansicht.
     */
    public ShipPlacementView(String name) {
    	
    	window = new JFrame(name + ": Place Your Ships");
    	window.setSize(500, 600);
    	window.setResizable(false);
    	window.setLocationRelativeTo(null);
    	window.getContentPane().setBackground(new Color(255, 204, 229));
    	window.setLayout(new BorderLayout());
    	window.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

    	window.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
            	window.dispose();
            	StartController.setDebugMode(false);
            	StartView startView = new StartView();
                new StartController(startView);
            }
        });

    	JPanel descriptionPanel = new JPanel();
        descriptionPanel.setBackground(new Color(255, 204, 229));
        shipDescriptionLabel = new JLabel();
        shipDescriptionLabel.setFont(new Font("Monospaced", Font.BOLD, 18));
        shipDescriptionLabel.setForeground(new Color(255, 51, 153));
        descriptionPanel.add(shipDescriptionLabel);
        window.add(descriptionPanel, BorderLayout.NORTH);
        
        JPanel gridPanel = GuiManager.createGridPanel(gridButtons, 10, 10);
                
         rotateButton = GuiManager.createButton("Rotate", 16);
         undoButton = GuiManager.createButton("Undo", 16);

         confirmButton = GuiManager.createButton("Confirm", 16);
         confirmButton.setBackground(new Color(173, 216, 230));
         confirmButton.setVisible(false);
          
         JPanel controlPanel = new JPanel();
         controlPanel.add(rotateButton);
         controlPanel.add(undoButton);
         controlPanel.add(confirmButton);
         controlPanel.setBackground(new Color(255, 204, 229));

         window.add(gridPanel, BorderLayout.CENTER);
         window.add(controlPanel, BorderLayout.SOUTH);
         
         window.setVisible(true);
    }
    
    
    /**
     * \brief Zugriff auf das Gitter
     * 
     * Gibt das 10x10 Gitter der Schaltflächen zurück, die zur Platzierung der Schiffe verwendet werden.
     * @return Das 10x10 Gitter der Schaltflächen
     * @see ShipPlacementController Klasse
     */
    public JButton[][] getGridButtons() {
    	return gridButtons;
    }
    
    /**
     * \brief Zugriff auf den Rotate-Button
     * 
     * Gibt den Rotate-Button zurück, um Schiffe zu drehen.
     * @return Der Button zum Drehen der Schiffe
     * @see ShipPlacementController Klasse
     */
    public JButton getRotateButton() {
    	return rotateButton;
    }
    
    /**
     * \brief Zugrif auf den Undo-Button
     * 
     * Gibt den Undo-Button zurück, um die Schiffsplatzierung rückgängig zu machen.
     * @return Der Button um Schiffplatzierungen rückgängig zu machen
     * @see ShipPlacementController Klasse
     */
    public JButton getUndoButton() {
    	return undoButton;
    }

    /**
     * \brief Zugriff auf den Confirm-Button
     * 
     * Gibt den Confirm-Button zurück, um die Platzierung der Schiffe zu bestätigen
     * @return Der Button um die Platzierung der Schiffe zu bestätigen.
     * @see ShipPlacementController Klasse
     */
    public JButton getConfirmButton() {
    	return confirmButton;
    }
    
    /**
     * \brief Zeigt den Confirm-Button an
     * 
     * Macht die Confirm-Schaltfläche sichtbar, nachdem alle Schiffe platziert wurden.
     * @see ShipPlacementController Klasse
     */
    public void showConfirmButton() {
    	confirmButton.setVisible(true);
    }
    
    /**
     * \brief Setzt den Namen des zu platzierenden Schiffes
     * 
     * Setzt den Text im Label, das den Namen des aktuell zu platzierenden Schiffes anzeigt.
     * @param shipName Der Name des Schiffes
     * @see ShipPlacementController Klasse
     */
    public void setShipName(String shipName) {
 	    shipDescriptionLabel.setText(shipName);
    }
    
    /**
     * \brief Zugriff auf das Fenster zur Schiffplatzierung
     * 
     * Gibt das Hauptfenster der Schiffsplatzierung zurück.
     * @return Das Fenster zur Schiffplatzierung
     * @see ShipPlacementController Klasse
     */
    public JFrame getWindow() {
        return window;
    }
    
    /**
     * \brief Schließt das Fenster
     * 
     * Schließt das Fenster zur Schiffsplatzierung, wenn die Platzierung abgeschlossen ist.
     * @see ShipPlacementController Klasse
     */
    public void disposeWindow() {
    	window.dispose();
    }
}