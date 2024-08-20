package aopprojecttest.view;

import javax.swing.*;
import java.awt.*;
import aopprojecttest.model.Player;

public class PlacementView {
    private JFrame window;
    private JButton[][] gridButtons = new JButton[10][10];

    public PlacementView(Player player) {
        window = new JFrame(player.getName() + "'s Placement");
        window.setSize(400, 450);
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        window.setResizable(false);
        window.getContentPane().setBackground(new Color(255, 204, 229));
        window.setLocationRelativeTo(null);

        JPanel gridPanel = new JPanel(new GridLayout(10, 10));
        gridPanel.setBackground(new Color(255, 204, 229));

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                gridButtons[i][j] = new JButton();
                gridButtons[i][j].setPreferredSize(new Dimension(35, 35));
                gridButtons[i][j].setBorder(BorderFactory.createLineBorder(new Color(255, 102, 178), 1));

                // Check the player's grid for hits, misses, and ships
                if (player.getGrid().getCell(i, j).isHit()) {
                    if (player.getGrid().getCell(i, j).hasShip()) {
                        gridButtons[i][j].setBackground(Color.RED); // Hit ship
                    } else {
                        gridButtons[i][j].setBackground(Color.BLUE); // Missed
                    }
                } else if (player.getGrid().getCell(i, j).isOccupied()) {
                    gridButtons[i][j].setBackground(new Color(255, 51, 153)); // Ship placement
                } else {
                    gridButtons[i][j].setBackground(Color.WHITE); // Empty
                }

                gridPanel.add(gridButtons[i][j]);
            }
        }

        window.add(gridPanel, BorderLayout.CENTER);
        window.setVisible(true);
    }

    public void disposeWindow() {
        window.dispose();
    }
}
