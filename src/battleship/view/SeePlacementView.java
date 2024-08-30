package battleship.view;

import java.awt.*;
import javax.swing.*;


/**
 * \brief Darstellung des Fensters zur Ansicht der Schiffsplatzierung
 *
 * Erstellt die grafische Benutzeroberfläche zur Anzeige des Platzierungsgitters 
 * eines Spielers während des Spiels. Das Gitter zeigt den aktuellen Status jeder Zelle 
 * basierend auf den Aktionen während des Spiels.
 *
 * @see GameBoardView Klasse zur Darstellung des Hauptspielfelds.
 * @see GameBoardController Klasse zur Steuerung des Hauptspielfelds.
 */
public class SeePlacementView {
	private JFrame window;
    private GridButtonView[][] gridButtons = new GridButtonView[10][10];

    /**
     * \brief Konstruktor der SeePlacementView-Klasse
     *
     * Initialisiert das Fenster und die zugehörigen GUI-Komponenten 
     * zur Anzeige des Platzierungsgitters eines Spielers.
     *
     * @param player Der Spieler, dessen Spielfeld angezeigt wird
     */
    public SeePlacementView(GameBoardView gameBoardView, String name) {
        window = new JFrame(name + "'s Placement");
        window.setSize(420, 420);
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        window.setResizable(false);
        window.getContentPane().setBackground(new Color(255, 204, 229));
        
        int x = gameBoardView.getWindow().getX();
        int y = gameBoardView.getWindow().getY();
        window.setLocation(x - window.getWidth() - 10, y + 50);

        JPanel gridPanel = GuiManager.createGridPanel(gridButtons, 10, 10);

        window.add(gridPanel, BorderLayout.CENTER);
        window.setVisible(true);
    }
    

    /**
     * \brief Gibt das Platzierungsfenster zurück
     *
     * Gibt das Hauptfenster der Platzierungsfensteransicht zurück.
     *
     * @return Das Hauptfenster der Platzierungsfensteransicht
     * @see GameBoardController Steuerungsklasse für das Spielfeld.
     */
	public JFrame getWindow() {
             return window;
    }
	
    /**
     * \brief Schließt das Platzierungsfenster
     *
     * Schließt das Fenster der Platzierungsansicht.
     *
     * @see GameBoardController Steuerungsklasse für das Spielfeld. 
     */
    public void disposeWindow() {
        window.dispose();
    }
    
    public GridButtonView[][] getGridButtons() {
        return gridButtons;
    }

}