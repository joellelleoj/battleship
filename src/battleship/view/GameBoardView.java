package battleship.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import battleship.controller.StartController;

/**
 * \brief Darstellung des Spielfeldes
 *
 * Erstellt die grafische Benutzeroberfläche für das Spielfeld.
 * Sie enthält zwei Gitter für die beiden Spieler, Anzeigen für den aktuellen Spielzug und 
 * verschiedene Steuerungselemente wie Schaltflächen
 *
 * @see GameBoardController Klasse zur Steuerung des Spielfeldes
 */
public class GameBoardView {
    private JButton[][] player1Buttons = new JButton[10][10];
    private JButton[][] player2Buttons = new JButton[10][10];
    private JLabel turnIndicatorLabel;
    private JLabel actionDescriptionLabel;
    private static JFrame window;
    private JButton markButton;
    private JButton undoMarkButton;
    private JButton cancelMarkButton;
    private JButton viewPlacementButton;  
	
    /**
    * \brief Konstruktor der GameBoardView-Klasse
    *
    * Initialisiert das Fenster und die zugehörigen GUI-Komponenten für das Spielfeld.
    * Es werden zwei 10x10-Gitter für die Spieler erstellt, 
    * sowie Schaltflächen und Anzeigen für den Spielverlauf.
    *
    * @param playerOneName Der Name des ersten Spielers
    * @param playerTwoName Der Name des zweiten Spielers
    */
    public GameBoardView(String player1Name, String player2Name) {
    	window = new JFrame("Battleship");
    	window.setSize(1000, 600);
    	window.setResizable(false);
    	window.getContentPane().setBackground(new Color(255, 204, 229));
    	window.setLocationRelativeTo(null);
    	window.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
    	
    	window.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
            	for (Window window : Window.getWindows()) {
                    if (window instanceof JFrame) {
                        window.dispose();
                    }
                }
                StartController.setDebugMode(false);
            	StartView startView = new StartView();
                new StartController(startView);
            }
        });
        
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
        
        markButton = GuiManager.createButton("Mark", 16);
        undoMarkButton = GuiManager.createButton("Undo Mark", 16);
        cancelMarkButton = GuiManager.createButton("Cancel Mark", 16);
        viewPlacementButton = GuiManager.createButton("View Placement", 16);
        
        controlPanel.add(markButton);
        controlPanel.add(undoMarkButton);
        controlPanel.add(cancelMarkButton);
        controlPanel.add(viewPlacementButton);
        window.add(controlPanel, BorderLayout.SOUTH);

        JPanel boardPanel = new JPanel(new GridLayout(1, 2));
        JPanel playerOnePanel = createGridPanel(player1Buttons, "Player 1");
        JPanel playerTwoPanel = createGridPanel(player2Buttons, "Player 2");
        boardPanel.add(playerOnePanel);
        boardPanel.add(playerTwoPanel);
        window.add(boardPanel, BorderLayout.CENTER);

        window.setVisible(true);
        
	}
	
    /**
     * \brief Erstellt ein Gitterpanel für einen Spieler
     *
     * Erstellt ein 10x10 Gitter mit Schaltflächen und Beschriftung 
     * der x- und y-Achsen für das Spielfeld eines Spielers.
     *
     * @param gridButtons Das Gitter der Schaltflächen, das für den Spieler erstellt wird
     * @param playerName Der Name des Spielers, dessen Gitter erstellt wird
     * @return Gibt das erstellte Gitter zurück
     */
    private JPanel createGridPanel(JButton[][] gridButtons, String playerName) {    	
    	JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(255, 204, 229));

        JLabel titleLabel = new JLabel(playerName, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Monospaced", Font.BOLD, 24));
        titleLabel.setForeground(new Color(255, 102, 178));
        panel.add(titleLabel, BorderLayout.NORTH);        		
		
        JPanel gridPanel = GuiManager.createGridPanel(gridButtons, 10, 10);
		
		panel.add(gridPanel, BorderLayout.CENTER);
        return panel;
    }
    
    /**
     * \brief Zugriff auf das Gitter für Spieler 1 
     *
     * Gibt das 10x10-Gitter der Schaltflächen zurück, das für Spieler 1 verwendet wird.
     *
     * @return Das Gitter der Schaltflächen für Spieler 1
     * @see GameBoardController
     */
    public JButton[][] getPlayerOneButtons() {
        return player1Buttons;
    }

    /**
     * \brief Zugriff auf das Gitter für Spieler 2
     *
     * Gibt das 10x10-Gitter der Schaltflächen zurück, das für Spieler 2 verwendet wird.
     *
     * @return Das Gitter der Schaltflächen für Spieler 2
     * @see GameBoardController
     */
    public JButton[][] getPlayerTwoButtons() {
        return player2Buttons;
    }

    /**
     * \brief Setzt den Text für den Zuganzeiger
     *
     * Setzt den Text des Labels, das den aktuellen Spielerzug anzeigt.
     *
     * @param text Der anzuzeigende Text
     * @see GameBoardController
     */
    public void setTurnIndicator(String text) {
        turnIndicatorLabel.setText(text);
    }
    
    /**
     * \brief Setzt den Text für die Aktionsbeschreibung
     *
     * Setzt den Text des Labels, das die aktuelle Aktion beschreibt.
     *
     * @param text Der anzuzeigende Text
     * @see GameBoardController
     */
    public void setActionDescription(String text) {
        actionDescriptionLabel.setText(text);
    }
    
    /**
     * \brief Zugriff auf den Mark-Button
     *
     * Gibt die Schaltfläche zurück, die zum Markieren von Zügen verwendet wird.
     *
     * @return Der Button um Zellen zu markieren
     * @see GameBoardController
     */
    public JButton getMarkButton() {
        return markButton;
    }

    /**
     * \brief Zugriff auf den Undo-Button
     *
     * Gibt die Schaltfläche zurück, die verwendet wird, um eine Markierung rückgängig zu machen.
     *
     * @return Der Button um Markierung rückgängig zu machen.
     * @see GameBoardController
     */
    public JButton getUndoMarkButton() {
        return undoMarkButton;
    }

    /**
     * \brief Zugriff auf den Cancel-Mark-Button
     *
     * Gibt die Schaltfläche zurück, die verwendet wird, um eine Markierung abzubrechen.
     *
     * @return Der Button um Markierungen abzubrechen.
     * @see GameBoardController
     */
    public JButton getCancelMarkButton() {
        return cancelMarkButton;
    }
    
    /**
     * \brief Zugriff auf den View-Placement-Button
     *
     * Gibt die Schaltfläche zurück, die verwendet wird, um das Platzierungsgitter anzusehen.
     *
     * @return Der Button um das Platzierungsgitter anzusehen
     * @see GameBoardController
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
     * @see GameBoardController
     */
    public void enablePlayerOneGrid(boolean enabled) {
        setGridEnabled(player1Buttons, enabled);
    }

    /**
     * \brief Aktiviert oder deaktiviert das Gitter für Spieler 2
     *
     * Aktiviert oder deaktiviert das 10x10-Gitter der Schaltflächen für Spieler 2.
     *
     * @param enabled True, um das Gitter zu aktivieren, False um es zu deaktivieren
     * @see GameBoardController
     */
    public void enablePlayerTwoGrid(boolean enabled) {
        setGridEnabled(player2Buttons, enabled);
    }

    /**
     * \brief Aktiviert oder deaktiviert ein Gitter von Schaltflächen
     *
     * Die Methode durchläuft das angegebene 10x10-Gitter von Schaltflächen und aktiviert 
     * oder deaktiviert jede Schaltfläche basierend auf dem übergebenen Boolean-Wert.
     *
     * @param buttons Das 10x10-Gitter von Schaltflächen, das aktiviert oder deaktiviert werden soll
     * @param enabled True, um alle Schaltflächen zu aktivieren, False um sie zu deaktivieren
     * @see GameBoardController
     */
    private void setGridEnabled(JButton[][] buttons, boolean enabled) {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                buttons[i][j].setEnabled(enabled);
            }
        }
    }

    /**
     * \brief Zugriff auf das Hauptfenster
     *
     * Gibt das Hauptfenster der Spielfeldansicht zurück.
     *
     * @return Das Hauptfenster der Spielfeldansicht
     * @see GameBoardController 
     */
    public static JFrame getWindow() {
        return window;
    }
    
    /**
     * \brief Schließt das Spielfeldfenster
     *
     * Schließt das Fenster der Spielfeldansicht.
     *
     * @see GameBoardController
     */
    public void disposeWindow() {
        window.dispose();
    }
}