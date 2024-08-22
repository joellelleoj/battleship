package aopprojecttest.view;

import aopprojecttest.controller.StartController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * \brief Darstellung der Schiffsplatzierungsansicht
 *
 * Die Klasse erstellt die grafische Benutzeroberfläche für die Platzierung der Schiffe im Spiel.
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
     * Initialisiert das Fenster und die zugehörigen GUI-Komponenten für die Platzierung der Schiffe.
     * Es wird ein 10x10-Gitter angezeigt, auf dem die Schiffe platziert werden können, sowie 
     * Schaltflächen zum Drehen der Schiffe, Rückgängigmachen der Platzierung und Bestätigen der Platzierung.
     *
     * @param name Der Name des Spielers, der seine Schiffe platziert
     * @see StartView Die Startansicht, zu der zurückgekehrt wird, wenn das Fenster geschlossen wird.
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
        
        JPanel gridPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gridPanel.setBackground(new Color(255, 204, 229));

        String[] rowLabels = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J"};
        for (int a = 0; a < 10; a++) {
            JLabel rowLabel = new JLabel(rowLabels[a], SwingConstants.CENTER);
            rowLabel.setFont(new Font("Monospaced", Font.BOLD, 15));
            gbc.gridx = a + 1;
            gbc.gridy = 0;
            gridPanel.add(rowLabel, gbc);
        }

        for (int b = 0; b < 10; b++) {
            JLabel colLabel = new JLabel(Integer.toString(b + 1), SwingConstants.CENTER);
            colLabel.setFont(new Font("Monospaced", Font.BOLD, 15));
            gbc.gridx = 0;
            gbc.gridy = b + 1;
            gridPanel.add(colLabel, gbc);
        }

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
            	gridButtons[i][j] = new JButton();
            	gridButtons[i][j].setPreferredSize(new Dimension(40, 40));
            	gridButtons[i][j].setBorder(BorderFactory.createLineBorder(new Color(255,51,153), 1));
            	gridButtons[i][j].setBackground(Color.WHITE);

                gbc.gridx = j + 1;
                gbc.gridy = i + 1;
                gridPanel.add(gridButtons[i][j], gbc);
            }   
        }
                
         rotateButton = createButton("Rotate");
         undoButton = createButton("Undo");
         
         confirmButton = createButton("Confirm");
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
     	* \brief Erstellt eine Schaltfläche
     	*
     	* Erstellt eine Schaltfläche mit dem angegebenen Text und setzt das Design der Schaltfläche.
     	*
     	* @param text Der Text, der auf der Schaltfläche angezeigt werden soll
     	* @return Gibt die erstellte Schaltfläche zurück
     	*/
         private JButton createButton(String text) {
				JButton button = new JButton(text);
				button.setFont(new Font("Monospaced", Font.BOLD, 16));
		        button.setBackground(new Color(255, 153, 204));
		        button.setForeground(new Color(255, 51, 153));
		        return button;
         }
         
         /**
          * \brief Gibt das Gitter der Schaltflächen zurück
          *
          * Diese Methode gibt das 10x10-Gitter der Schaltflächen zurück, die zur Platzierung der Schiffe verwendet werden.
          *
          * @return Das Gitter der Schaltflächen
          * @since 1.0
          * @author Entwickler der Funktion
          */
         public JButton[][] getGridButtons() {
             return gridButtons;
         }

         /**
          * \brief Gibt die Rotate-Schaltfläche zurück
          *
          * Gibt die Schaltfläche zurück, die zum Drehen der Schiffe verwendet wird.
          *
          * @return Die Rotate-Schaltfläche
          * @see PlacementController Klasse
          */
         public JButton getRotateButton() {
             return rotateButton;
         }

         /**
          * \brief Gibt die Undo-Schaltfläche zurück
          *
          * Gibt die Schaltfläche zurück, die verwendet wird, um die letzte Schiffsplatzierung rückgängig zu machen.
          *
          * @return Die Undo-Schaltfläche
          * @see PlacementController Klasse
          */
         public JButton getUndoButton() {
             return undoButton;
         }

         /**
          * \brief Gibt die Confirm-Schaltfläche zurück
          *
          * Gibt die Schaltfläche zurück, die verwendet wird, um die Platzierung der Schiffe zu bestätigen.
          *
          * @return Die Confirm-Schaltfläche
          * @see PlacementController Klasse
          */
         public JButton getConfirmButton() {
             return confirmButton;
         }
         
         /**
          * \brief Zeigt die Confirm-Schaltfläche an
          *
          * Macht die Confirm-Schaltfläche sichtbar, nachdem alle Schiffe platziert wurden.
          *
          * @see PlacementController Klasse
          */
         public void showConfirmButton() {
             confirmButton.setVisible(true);
         }
         
         /**
          * \brief Setzt den Namen des zu platzierenden Schiffes
          *
          * Setzt den Text im Label, das den Namen des aktuell zu platzierenden Schiffes anzeigt.
          *
          * @param shipName Der Name des zu platzierenden Schiffes
          * @see PlacementController Klasse
          */
         public void setShipName(String shipName) {
     	    shipDescriptionLabel.setText(shipName);
         }
         
         /**
          * \brief Gibt das Hauptfenster zurück
          *
          * Gibt das Hauptfenster der Schiffsplatzierungsansicht zurück.
          *
          * @return Das Hauptfenster der Schiffsplatzierungsansicht
          * @see PlacementController Klasse
          */
         public JFrame getWindow() {
             return window;
         }

         /**
          * \brief Schließt das Schiffsplatzierungsfenster
          *
          * Schließt das Fenster der Schiffsplatzierungsansicht.
          *
          * @see PlacementController Klasse
          */
         public void disposeWindow() {
             window.dispose();
         }
         
     }

