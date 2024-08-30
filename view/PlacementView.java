package aopprojecttest.view;

import javax.swing.*;
import java.awt.*;

import aopprojecttest.Main;
import aopprojecttest.model.Player;

/**
 * \brief Darstellung der Platzierungsansicht für einen Spieler
 *
 * Die Klasse erstellt die grafische Benutzeroberfläche für die Platzierung der Schiffe 
 * eines Spielers. Sie zeigt das Spielfeld des Spielers an und markiert 
 * getroffene und ungetroffene Zellen sowie Schiffe auf dem Gitter.
 *
 * @see Player Die Klasse, die die Informationen über den Spieler enthält, dessen Spielfeld angezeigt wird.
 * @see GameController
 */
public class PlacementView {
    private JFrame window;
    private JButton[][] gridButtons = new JButton[10][10];

    /**
     * \brief Konstruktor der PlacementView-Klasse
     *
     * Initialisiert das Fenster und die zugehörigen GUI-Komponenten zur Anzeige des Platzierungsgitters eines Spielers.
     * Das Gitter zeigt den aktuellen Status jeder Zelle, basierend auf den Aktionen während des Spiels.
     *
     * @param player Der Spieler, dessen Spielfeld angezeigt wird
     */
    public PlacementView(Player player) {
        window = new JFrame(player.getName() + "'s Placement");
        window.setSize(420, 420);
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        window.setResizable(false);
        window.getContentPane().setBackground(new Color(255, 204, 229));
        
        int boardViewX = BoardView.getWindow().getX();
        int boardViewY = BoardView.getWindow().getY();
        window.setLocation(boardViewX - window.getWidth() - 10, boardViewY + 50);
        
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
        
        ImageIcon icon = new ImageIcon(Main.class.getResource("/aopproject/resources/z.png"));
        Image resizedImage = icon.getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH);
        ImageIcon resizedIcon = new ImageIcon(resizedImage);

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                gridButtons[i][j] = new JButton();
                gridButtons[i][j].setPreferredSize(new Dimension(35, 35));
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

                gbc.gridx = j + 1;
                gbc.gridy = i + 1;
                gridPanel.add(gridButtons[i][j], gbc);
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
     * @see GameController 
     */
	public JFrame getWindow() {
             return window;
    }
	
    /**
     * \brief Schließt das Platzierungsfenster
     *
     * Schließt das Fenster der Platzierungsansicht.
     *
     * @see GameController 
     */
    public void disposeWindow() {
        window.dispose();
    }

}
