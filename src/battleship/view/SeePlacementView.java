package battleship.view;

import java.awt.*;
import javax.swing.*;


/**
 * \brief Darstellung des Fensters zur Ansicht der Schiffsplatzierung
 *
 * Erstellt die grafische Benutzeroberfläche zur Anzeige des Platzierungsgitters 
 * eines Spielers während des Spiels. Das Gitter zeigt den aktuellen Status jeder Zelle 
 * basierend auf den Aktionen während des Spiels.
 * @see GameBoardView Die Hauptspielfeldansicht.
 * @see GameBoardController Die Steuerungsklasse für das Hauptspielfeld.
 */
public class SeePlacementView implements ViewIF {
	private JFrame window;
    private GridButtonView[][] gridButtons = new GridButtonView[10][10];
    
    /**
     * \brief Konstruktor der SeePlacementView-Klasse
     *
     * Initialisiert das Fenster und die zugehörigen GUI-Komponenten 
     * zur Anzeige des Platzierungsgitters eines Spielers.
     * @param gameBoardView Die Ansicht des Hauptspielfeldes, um die Position des Fensters festzulegen.
     * @param name Der Name des Spielers, dessen Schiffsplatzierung angezeigt wird.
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

    @Override
    public JFrame getWindow() {
        return window;
    }
    
    @Override
    public JButton getButton(String text) {
        return null;
    }
    
    /**
     * \brief Gibt das 10x10-Gitter der Schaltflächen zurück.
     * 
     * @return Das Gitter der Schaltflächen für die Platzierung der Schiffe.
     */
    public GridButtonView[][] getGridButtons() {
        return gridButtons;
    }
}