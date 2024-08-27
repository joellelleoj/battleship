package battleship.view;

import java.awt.*;
import javax.swing.*;
import battleship.model.Player;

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
    private JButton[][] gridButtons = new JButton[10][10];

    /**
     * \brief Konstruktor der SeePlacementView-Klasse
     *
     * Initialisiert das Fenster und die zugehörigen GUI-Komponenten 
     * zur Anzeige des Platzierungsgitters eines Spielers.
     *
     * @param player Der Spieler, dessen Spielfeld angezeigt wird
     */
    public SeePlacementView(Player player) {
        window = new JFrame(player.getName() + "'s Placement");
        window.setSize(420, 420);
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        window.setResizable(false);
        window.getContentPane().setBackground(new Color(255, 204, 229));
        
        int x = GameBoardView.getWindow().getX();
        int y = GameBoardView.getWindow().getY();
        window.setLocation(x - window.getWidth() - 10, y + 50);

        JPanel gridPanel = GuiManager.createGridPanel(gridButtons, 10, 10);

        ImageIcon resizedIcon = GuiManager.createImageIcon(30, 30);

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                gridButtons[i][j].setPreferredSize(new Dimension(30, 30));
                gridButtons[i][j].setBorder(BorderFactory.createLineBorder(new Color(255,51,153), 1));

                if (player.getGrid().getCell(i, j).isHit()) {
                    if (player.getGrid().getCell(i, j).hasShip()) {
                        gridButtons[i][j].setIcon(resizedIcon); 
                        gridButtons[i][j].setBackground(new Color(255,153,204)); 

                    } else {
                        gridButtons[i][j].setBackground(new Color(24,168, 216)); 
                    }
                } else if (player.getGrid().getCell(i, j).isOccupied()) {
                    gridButtons[i][j].setBackground(new Color(255,153,204));
                } else {
                    gridButtons[i][j].setBackground(Color.WHITE);
                }
            }
        }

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

}