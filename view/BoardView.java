package aopprojecttest.view;

import javax.swing.*;
import java.awt.*;

/**
 * \brief Darstellung der Spielfeldansicht
 *
 * Die Klasse erstellt die grafische Benutzeroberfläche für das Spielfeld.
 * Sie enthält zwei Gitter für die beiden Spieler, Anzeigen für den aktuellen Spielzug und 
 * verschiedene Steuerungselemente wie Schaltflächen zum Markieren und Rückgängig machen von Zügen.
 *
 * @see ShipPlacementView Die Ansicht zur Platzierung der Schiffe vor dem Start des Spiels.
 */
public class BoardView {
    private JButton[][] playerOneButtons = new JButton[10][10];
    private JButton[][] playerTwoButtons = new JButton[10][10];
    private JLabel turnIndicatorLabel;
    private JLabel actionDescriptionLabel;
    private static JFrame window;
    private JButton markButton;
    private JButton undoMarkButton;
    private JButton cancelMarkButton;
    private JButton viewPlacementButton;  
	
    /**
    * \brief Konstruktor der BoardView-Klasse
    *
    * Initialisiert das Fenster und die zugehörigen GUI-Komponenten für das Spielfeld.
    * Es werden zwei 10x10-Gitter für die Spieler erstellt, sowie Schaltflächen und Anzeigen für den Spielverlauf.
    *
    * @param playerOneName Der Name des ersten Spielers
    * @param playerTwoName Der Name des zweiten Spielers
    */
    public BoardView(String playerOneName, String playerTwoName) {
    	window = new JFrame("Battleship");
    	window.setSize(1000, 600);
    	window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    	window.setResizable(false);
    	window.getContentPane().setBackground(new Color(255, 204, 229));
    	window.setLocationRelativeTo(null);
        
    	JPanel northPanel = new JPanel();
    	northPanel.setLayout(new BoxLayout(northPanel, BoxLayout.Y_AXIS)); 
    	northPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
    	northPanel.setBackground(new Color(255, 204, 229));

    	turnIndicatorLabel = new JLabel("", SwingConstants.CENTER);
    	turnIndicatorLabel.setFont(new Font("Monospaced", Font.BOLD, 28));
        turnIndicatorLabel.setForeground(new Color(255, 102, 178));
        turnIndicatorLabel.setAlignmentX(Component.CENTER_ALIGNMENT); 
        northPanel.add(turnIndicatorLabel);
        
        actionDescriptionLabel = new JLabel("", SwingConstants.CENTER);
        actionDescriptionLabel.setFont(new Font("Monospaced", Font.BOLD, 22));
        actionDescriptionLabel.setForeground(new Color(96, 96, 96));
    	actionDescriptionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
    	northPanel.add(actionDescriptionLabel);
    	    
    	JPanel northContainer = new JPanel(new FlowLayout(FlowLayout.CENTER));
    	northContainer.setBackground(new Color(255, 204, 229));
    	northContainer.add(northPanel);
    	window.add(northContainer, BorderLayout.NORTH);
    	    
        JPanel controlPanel = new JPanel();
        controlPanel.setBackground(new Color(255, 204, 229));
        
        markButton = createButton("Mark");
        undoMarkButton = createButton("Undo Mark");
        cancelMarkButton = createButton("Cancel Mark");
        viewPlacementButton = createButton("View Placement");
        
        controlPanel.add(markButton);
        controlPanel.add(undoMarkButton);
        controlPanel.add(cancelMarkButton);
        controlPanel.add(viewPlacementButton);
        window.add(controlPanel, BorderLayout.SOUTH);

        JPanel boardPanel = new JPanel(new GridLayout(1, 2));
        JPanel playerOnePanel = createGridPanel(playerOneButtons, "Player 1");
        JPanel playerTwoPanel = createGridPanel(playerTwoButtons, "Player 2");
        boardPanel.add(playerOnePanel);
        boardPanel.add(playerTwoPanel);
        window.add(boardPanel, BorderLayout.CENTER);

        window.setVisible(true);
        
	}
	
    /**
     * \brief Erstellt ein Gitterpanel für einen Spieler
     *
     * Erstellt ein Gitterpanel mit Schaltflächen für die Spielfeldansicht eines Spielers.
     *
     * @param gridButtons Das Gitter der Schaltflächen, das für den Spieler erstellt wird
     * @param playerName Der Name des Spielers, dessen Gitter erstellt wird
     * @return Gibt das erstellte Gitterpanel zurück
     */
    private JPanel createGridPanel(JButton[][] gridButtons, String playerName) {    	
    	JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(255, 204, 229));

        JLabel titleLabel = new JLabel(playerName, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Monospaced", Font.BOLD, 24));
        titleLabel.setForeground(new Color(255, 102, 178));
        panel.add(titleLabel, BorderLayout.NORTH);
        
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
				gridButtons[i][j].setBackground(Color.WHITE);
				gridButtons[i][j].setPreferredSize(new Dimension(40, 40));
				gridButtons[i][j].setBorder(BorderFactory.createLineBorder(new Color(255,51,153), 1));
                gbc.gridx = j + 1;
                gbc.gridy = i + 1;
                gridPanel.add(gridButtons[i][j], gbc);
			}
		}
		panel.add(gridPanel, BorderLayout.CENTER);
        return panel;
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
     * \brief Gibt das Gitter der Schaltflächen für Spieler 1 zurück
     *
     * Gibt das 10x10-Gitter der Schaltflächen zurück, das für Spieler 1 verwendet wird.
     *
     * @return Das Gitter der Schaltflächen für Spieler 1
     * @see GameController
     */
    public JButton[][] getPlayerOneButtons() {
        return playerOneButtons;
    }

    /**
     * \brief Gibt das Gitter der Schaltflächen für Spieler 2 zurück
     *
     * Gibt das 10x10-Gitter der Schaltflächen zurück, das für Spieler 2 verwendet wird.
     *
     * @return Das Gitter der Schaltflächen für Spieler 2
     * @see GameController
     */
    public JButton[][] getPlayerTwoButtons() {
        return playerTwoButtons;
    }

    /**
     * \brief Setzt den Text für den Zuganzeiger
     *
     * Setzt den Text des Labels, das den aktuellen Spielerzug anzeigt.
     *
     * @param text Der anzuzeigende Text
     * @see GameController
     */
    public void setTurnIndicator(String text) {
        turnIndicatorLabel.setText(text);
    }
    
    /**
     * \brief Gibt die Mark-Schaltfläche zurück
     *
     * Gibt die Schaltfläche zurück, die zum Markieren von Zügen verwendet wird.
     *
     * @return Die Mark-Schaltfläche
     * @see GameController
     */
    public JButton getMarkButton() {
        return markButton;
    }

    /**
     * \brief Gibt die Undo Mark-Schaltfläche zurück
     *
     * Gibt die Schaltfläche zurück, die verwendet wird, um eine Markierung rückgängig zu machen.
     *
     * @return Die Undo Mark-Schaltfläche
     * @see GameController
     */
    public JButton getUndoMarkButton() {
        return undoMarkButton;
    }

    /**
     * \brief Gibt die Cancel Mark-Schaltfläche zurück
     *
     * Ggibt die Schaltfläche zurück, die verwendet wird, um eine Markierung abzubrechen.
     *
     * @return Die Cancel Mark-Schaltfläche
     * @see GameController
     */
    public JButton getCancelMarkButton() {
        return cancelMarkButton;
    }
    
    /**
     * \brief Gibt die View Placement-Schaltfläche zurück
     *
     * Gibt die Schaltfläche zurück, die verwendet wird, um das Platzierungsgitter anzusehen.
     *
     * @return Die View Placement-Schaltfläche
     * @see GameController
     */
    public JButton getViewPlacementButton() {
    	return viewPlacementButton;
    }

    /**
     * \brief Aktiviert oder deaktiviert das Gitter für Spieler 1
     *
     * Aktiviert oder deaktiviert das 10x10-Gitter der Schaltflächen für Spieler 1.
     *
     * @param enabled True, um das Gitter zu aktivieren, False um es zu deaktivieren
     * @see GameController
     */
    public void enablePlayerOneGrid(boolean enabled) {
        setGridEnabled(playerOneButtons, enabled);
    }

    /**
     * \brief Aktiviert oder deaktiviert das Gitter für Spieler 2
     *
     * Aktiviert oder deaktiviert das 10x10-Gitter der Schaltflächen für Spieler 2.
     *
     * @param enabled True, um das Gitter zu aktivieren, False um es zu deaktivieren
     * @see GameController
     */
    public void enablePlayerTwoGrid(boolean enabled) {
        setGridEnabled(playerTwoButtons, enabled);
    }

    /**
     * \brief Aktiviert oder deaktiviert ein Gitter von Schaltflächen
     *
     * Die Methode durchläuft das angegebene 10x10-Gitter von Schaltflächen und aktiviert 
     * oder deaktiviert jede Schaltfläche basierend auf dem übergebenen Boolean-Wert.
     *
     * @param buttons Das 10x10-Gitter von Schaltflächen, das aktiviert oder deaktiviert werden soll
     * @param enabled True, um alle Schaltflächen zu aktivieren, False um sie zu deaktivieren
     * @see GameController
     */
    private void setGridEnabled(JButton[][] buttons, boolean enabled) {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                buttons[i][j].setEnabled(enabled);
            }
        }
    }
    
    /**
     * \brief Setzt den Text für die Aktionsbeschreibung
     *
     * Setzt den Text des Labels, das die aktuelle Aktion beschreibt.
     *
     * @param text Der anzuzeigende Text
     * @see GameController
     */
    public void setActionDescription(String text) {
        actionDescriptionLabel.setText(text);
    }

    /**
     * \brief Gibt das Hauptfenster zurück
     *
     * Gibt das Hauptfenster der Spielfeldansicht zurück.
     *
     * @return Das Hauptfenster der Spielfeldansicht
     * @see GameController 
     */
    public static JFrame getWindow() {
        return window;
    }
    
    /**
     * \brief Schließt das Spielfeldfenster
     *
     * Schließt das Fenster der Spielfeldansicht.
     *
     * @see GameController
     */
    public void disposeWindow() {
        window.dispose();
    }
}