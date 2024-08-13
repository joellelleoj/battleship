package aopproject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Board {

    private int[][] playerOneShipGrid;
    private int[][] playerTwoShipGrid;
    private int playerOneHits = 0;
    private int playerTwoHits = 0;
    private boolean isPlayerOneTurn;
    private JButton[][] playerOneButtons = new JButton[10][10];
    private JButton[][] playerTwoButtons = new JButton[10][10];
    private JLabel turnIndicator;

    public Board(boolean isPlayerOneStarting) {
        
    	// this all wrong, but need to retrieve grids from placement window, without opening placement window
    	this.isPlayerOneTurn = isPlayerOneStarting;
        ShipPlacement placement = new ShipPlacement(false);     // retrieve saved grids, !!!! change 
        this.playerOneShipGrid = placement.getPlayerOneShipGrid();
        this.playerTwoShipGrid = placement.getPlayerTwoShipGrid();
    	
    	
    	// creates general window
        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("Battleship");
        window.setSize(1000, 600);
        window.getContentPane().setBackground(new Color(255, 204, 229));
        window.setLayout(new GridLayout(1, 2)); // two grids side by side, idk anymore, could maybe delete
        window.setLayout(new BorderLayout());

        turnIndicator = new JLabel("Player " + (isPlayerOneTurn ? "1" : "2") + "'s Turn", SwingConstants.CENTER);
        turnIndicator.setFont(new Font("Monospaced", Font.BOLD, 28));
        turnIndicator.setForeground(new Color(255, 102, 178));
        window.add(turnIndicator, BorderLayout.NORTH);

        JPanel boardPanel = new JPanel(new GridLayout(1, 2)); // two grids side by side
        JPanel playerOneBoard = createGrid("Player 1", playerOneButtons, playerOneShipGrid, isPlayerOneTurn);
        JPanel playerTwoBoard = createGrid("Player 2", playerTwoButtons, playerTwoShipGrid, !isPlayerOneTurn);

        boardPanel.add(playerOneBoard);
        boardPanel.add(playerTwoBoard);
        window.add(boardPanel, BorderLayout.CENTER);

        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }

    private JPanel createGrid(String name, JButton[][] gridButtons, int[][] shipGrid, boolean isEnabled) {     
        
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(255, 204, 229));

        // player name label
        JLabel titleLabel = new JLabel(name, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Monospaced", Font.BOLD, 28));
        titleLabel.setBackground(new Color(255, 204, 229));
        titleLabel.setForeground(new Color(255, 102, 178));
        titleLabel.setOpaque(true);
        panel.add(titleLabel, BorderLayout.NORTH);

        // grid panel and labels
        JPanel gridPanel = new JPanel(new GridBagLayout());
        gridPanel.setBackground(new Color(255, 204, 229));
        GridBagConstraints gbc = new GridBagConstraints();

        // label rows (A-J)
        String[] rowLabels = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J"};
        for (int i = 0; i < 10; i++) {
            JLabel rowLabel = new JLabel(rowLabels[i], SwingConstants.CENTER);
            rowLabel.setFont(new Font("Monospaced", Font.BOLD, 15));
            gbc.gridx = 0;
            gbc.gridy = i + 1;
            gridPanel.add(rowLabel, gbc);
        }

        // label columns (1-10)
        for (int j = 0; j < 10; j++) {
            JLabel colLabel = new JLabel(Integer.toString(j + 1), SwingConstants.CENTER);
            colLabel.setFont(new Font("Monospaced", Font.BOLD, 15));
            gbc.gridx = j + 1;
            gbc.gridy = 0;
            gridPanel.add(colLabel, gbc);
        }

        // buttons (grid cells)
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(37, 37));
                button.setBackground(new Color(255, 255, 255));
                button.setEnabled(isEnabled); // enable or disable the button based on  player's turn
                gridButtons[i][j] = button;

                int row = i;
                int col = j;
                button.addActionListener(e -> handleButtonClick(gridButtons, shipGrid, row, col, button));

                // hover effect
                button.addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) {
                        if (button.getBackground() != Color.GREEN && button.isEnabled()) {
                            button.setBackground(new Color(192, 192, 192));
                        }
                    }

                    public void mouseExited(MouseEvent e) {
                        if (button.getBackground() != Color.GREEN && button.isEnabled()) {
                            button.setBackground(new Color(255, 255, 255));
                        }
                    }
                });

                gbc.gridx = j + 1;
                gbc.gridy = i + 1;
                gridPanel.add(button, gbc);
            }
        }

        panel.add(gridPanel, BorderLayout.CENTER);
        return panel;
    }
    
    // method to uncover buttons, changes marking
    private void handleButtonClick(JButton[][] gridButtons, int[][] shipGrid, int row, int col, JButton button) {
        if (shipGrid[row][col] == 1) { // Hit
            button.setBackground(new Color(255, 51, 153)); // mark as hit --->> change color, combine with Button()
            if (isPlayerOneTurn) {
                playerOneHits++;
            } else {
                playerTwoHits++;
            }
        } else { // Miss
            button.setBackground(new Color(173, 216, 230)); // mark as miss mark as hit --->> change color, combine with Button()
        }
        button.setEnabled(false);
        checkForWin();
        switchTurn();
    }

    // enables and disables grid based on whos turn it is
    private void switchTurn() {
        isPlayerOneTurn = !isPlayerOneTurn;
        turnIndicator.setText("Player " + (isPlayerOneTurn ? "1" : "2") + "'s Turn");

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                playerOneButtons[i][j].setEnabled(isPlayerOneTurn);
                playerTwoButtons[i][j].setEnabled(!isPlayerOneTurn);
            }
        }
    }

    // if all 30 ships are hit, GameOverWindow is called
    private void checkForWin() {
        if (playerOneHits == 30) { // assuming 20 total cells for all ships
            new GameOverWindow("Player 2");
        } else if (playerTwoHits == 30) {
            new GameOverWindow("Player 1");
        }
    }
}