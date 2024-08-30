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
 * @see ShipPlacementController Klasse zur Steuerung der Schiffsplatzierung.
 * @see StartView Die Startansicht, zu der zurückgekehrt wird, wenn das Fenster geschlossen wird.
 * @see StartController Die Steuerungsklasse für die Startansicht.
 */
public class ShipPlacementView implements ViewIF {
	private JFrame window;
	private GridButtonView[][] gridButtons;
    private JButton rotateButton;
    private JButton undoButton;
    private JButton confirmButton;
    private JLabel shipNameLabel;
    
    
    /**
     * \brief Konstruktor der ShipPlacementView-Klasse
     * 
     * Initialisiert das Fenster und die GUI-Komponenten für die Schiffsplatzierung. 
     * Das Fenster enthält ein 10x10-Gitter und Steuerungselemente für die Platzierung.
     * @param name Der Name des Spielers, der seine Schiffe platziert.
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
    
    @Override
    public JFrame getWindow() {
        return window;
    }
    
    @Override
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
     * \brief Zugriff auf das Gitter
     * 
     * @return Das Gitter der Schaltflächen für die Schiffsplatzierung.
     */
    public GridButtonView[][] getGridButtons() {
    	return gridButtons;
    }
    
    /**
     * \brief Zeigt den Confirm-Button an
     * 
     * Macht die Confirm-Schaltfläche sichtbar, nachdem alle Schiffe platziert wurden.
     */
    public void showConfirmButton() {
    	confirmButton.setVisible(true);
    }
    
    /**
     * \brief Setzt den Namen des aktuellen Schiffes im Label.
     * 
     * @param shipName Der Name des Schiffes, das platziert wird.
     */
    public void setShipName(String shipName) {
    	shipNameLabel.setText(shipName);
    }
}