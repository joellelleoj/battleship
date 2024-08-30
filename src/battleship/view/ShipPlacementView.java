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
public class ShipPlacementView implements ViewIF {
	private JFrame window;
	private GridButtonView[][] gridButtons = new GridButtonView[10][10];
    private JButton rotateButton;
    private JButton undoButton;
    private JButton confirmButton;
    private JLabel shipNameLabel;
    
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

    	shipNameLabel = new JLabel("", SwingConstants.CENTER);
        shipNameLabel.setFont(new Font("Monospaced", Font.BOLD, 18));
        shipNameLabel.setForeground(new Color(255, 102, 178));
        window.add(shipNameLabel, BorderLayout.NORTH);
        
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
    public GridButtonView[][] getGridButtons() {
    	return gridButtons;
    }
    
    public JButton getButton(String text) {
        switch (text) {
            case "rotateButton":
                return rotateButton;
            case "undoButton":
                return undoButton;
            case "confirmButton":
                return confirmButton;
            default:
                return null; 
        }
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
    
   
    public void setShipName(String shipName) {
    	shipNameLabel.setText(shipName);
    }
    
    
    
    


	public void disposeWindow() {
		window.dispose();		
	}


	public JFrame getWindow() {
		return window;
	}


}