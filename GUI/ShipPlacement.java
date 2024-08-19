package aopproject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Stack;     // use different data structure to save grid

public class ShipPlacement {

    private JFrame window;
    private JButton[][] buttons = new JButton[10][10];
    private JButton confirmButton;
    private JLabel shipDescriptionLabel;

    private int[][] playerOneShipGrid = new int[10][10];
    private int[][] playerTwoShipGrid = new int[10][10];
    private int[][] currentShipGrid;

    private boolean isOnePlayerMode;
    private boolean isHorizontal = true;

    private int currentPlayer = 1;
    private int[] shipSizes = {5, 4, 4, 3, 3, 3, 2, 2, 2, 2};
    private int currentShipIndex = 0;
    
    private String[] shipDescriptions = {
    	    "Battleship (5 spaces)",
    	    "Cruiser (4 spaces)",
    	    "Cruiser (4 spaces)",
    	    "Destroyer (3 spaces)",
    	    "Destroyer (3 spaces)",
    	    "Destroyer (3 spaces)",
    	    "Submarine (2 spaces)",
    	    "Submarine (2 spaces)",
    	    "Submarine (2 spaces)",
    	    "Submarine (2 spaces)"
    	};

    private Stack<Placement> placementHistory = new Stack<>();

    public ShipPlacement(boolean isOnePlayerMode) {
        this.isOnePlayerMode = isOnePlayerMode;
        this.currentShipGrid = playerOneShipGrid; // Start with Player 1's grid
        createPlacementWindow();
    }

    private void createPlacementWindow() {
        
        // creates general window 
        window = new JFrame("Player 1: Place Your Ships");
        window.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        window.setSize(500, 625);
        window.setResizable(false);
        window.setLocationRelativeTo(null);
        window.getContentPane().setBackground(new Color(255, 204, 229));
        window.setLayout(new BorderLayout());

        window.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                window.dispose();
                new startWindow();     // closing window returns user to start window
            }
        });
        
        //adds the ship desc text above the grid
        JPanel descriptionPanel = new JPanel();
        descriptionPanel.setBackground(new Color(255, 204, 229));
        shipDescriptionLabel = new JLabel();
        shipDescriptionLabel.setFont(new Font("Monospaced", Font.BOLD, 15));
        shipDescriptionLabel.setForeground(new Color(255, 51, 153));
        descriptionPanel.add(shipDescriptionLabel);
        window.add(descriptionPanel, BorderLayout.NORTH);

        // grid and labels panel
        JPanel gridPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gridPanel.setBackground(new Color(255, 204, 229));

        // creates row and column labels
        String[] rowLabels = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J"};
        for (int a = 0; a < 10; a++) {
            JLabel rowLabel = new JLabel(rowLabels[a], SwingConstants.CENTER);
            rowLabel.setFont(new Font("Monospaced", Font.BOLD, 15));
            gbc.gridx = 0;
            gbc.gridy = a + 1;
            gridPanel.add(rowLabel, gbc);
        }

        for (int b = 0; b < 10; b++) {
            JLabel colLabel = new JLabel(Integer.toString(b + 1), SwingConstants.CENTER);
            colLabel.setFont(new Font("Monospaced", Font.BOLD, 15));
            gbc.gridx = b + 1;
            gbc.gridy = 0;
            gridPanel.add(colLabel, gbc);
        }

        // buttons for grid
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                buttons[i][j] = new JButton();
                buttons[i][j].setPreferredSize(new Dimension(40, 40));
                buttons[i][j].setBorder(BorderFactory.createLineBorder(new Color(255, 102, 178), 1));
                buttons[i][j].setBackground(Color.WHITE);
                buttons[i][j].addActionListener(new ShipPlacementHandler(i, j));

                // hover effect
                buttons[i][j].addMouseListener(new java.awt.event.MouseAdapter() {
                    public void mouseEntered(java.awt.event.MouseEvent evt) {
                        JButton button = (JButton) evt.getSource();
                        if (button.getBackground() != Color.LIGHT_GRAY) {
                            button.setBackground(new Color(255, 153, 204));
                        }
                    }
                    public void mouseExited(java.awt.event.MouseEvent evt) {
                        JButton button = (JButton) evt.getSource();
                        if (button.getBackground() != Color.LIGHT_GRAY) {
                            button.setBackground(Color.WHITE);
                        }
                    }
                });

                gbc.gridx = j + 1;
                gbc.gridy = i + 1;
                gridPanel.add(buttons[i][j], gbc);
            }
        }

        // rotate ship button
        JButton rotateButton = new JButton("Rotate");
        rotateButton.setFont(new Font("Monospaced", Font.BOLD, 15));
        rotateButton.setBackground(new Color(255, 153, 204));
        rotateButton.setForeground(new Color(255, 51, 153));
        rotateButton.addActionListener(e -> rotateShip());

        // undo placement button
        JButton undoButton = new JButton("Undo");
        undoButton.setFont(new Font("Monospaced", Font.BOLD, 15));
        undoButton.setBackground(new Color(255, 153, 204));
        undoButton.setForeground(new Color(255, 51, 153));
        undoButton.addActionListener(e -> undoPlacement());

        // confirm button 
        confirmButton = new JButton("Confirm");
        confirmButton.setFont(new Font("Monospaced", Font.BOLD, 15));
        confirmButton.setBackground(new Color(173, 216, 230));
        confirmButton.setForeground(new Color(255, 51, 153));
        confirmButton.addActionListener(e -> confirmPlacement());
        confirmButton.setVisible(false); // initially invisible 

        // control panel with all control buttons
        JPanel controlPanel = new JPanel();
        controlPanel.add(rotateButton);
        controlPanel.add(undoButton);
        controlPanel.add(confirmButton);
        controlPanel.setBackground(new Color(255, 204, 229));

        window.add(gridPanel, BorderLayout.CENTER);
        window.add(controlPanel, BorderLayout.SOUTH);
        
        updateShipDescription();


        window.setVisible(true);
    }
    
    //@daria -->this method updates the name of the ship according to the placement steps
    private void updateShipDescription() {
        if (currentShipIndex < shipDescriptions.length) {
            shipDescriptionLabel.setText("Placing: " + shipDescriptions[currentShipIndex]);
        } else {
            shipDescriptionLabel.setText("All ships placed. Ready to confirm.");
        }
    }


    private void rotateShip() {
        isHorizontal = !isHorizontal;
    }

    // confirm button action listener
    // button can only be seen after all 10 placements
    // goes to CoinToss() 
    // !!!!! when confirming, the placement grid should be saved/used for board()
    private void confirmPlacement() {
        if (isOnePlayerMode) {
            savePlacement(playerOneShipGrid);
            window.dispose();
            new CoinToss();
        } else {
            savePlacement(currentPlayer == 1 ? playerOneShipGrid : playerTwoShipGrid);

            if (currentPlayer == 1) {
                currentPlayer = 2;
                currentShipGrid = playerTwoShipGrid;
                currentShipIndex = 0;
                placementHistory.clear();
                clearGrid();
                confirmButton.setVisible(false); 
                window.setTitle("Player 2: Place Your Ships");
                updateShipDescription(); //updates for proper text display for Player2
            } else {
                window.dispose();
                new CoinToss();
            }
        }
    }

    // in 2 player mode, to clear grid for second player to place their ships
    private void clearGrid() {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                buttons[i][j].setBackground(Color.WHITE);
                currentShipGrid[i][j] = 0;
            }
        }
    }

    // !!!!!! have to change, save grid to be used in Board()
    private void savePlacement(int[][] grid) {
    	int[][] clonedGrid = new int[grid.length][];
        
        for (int i = 0; i < grid.length; i++) {
            clonedGrid[i] = grid[i].clone();
        }
        
        if (currentPlayer == 1) {
            playerOneShipGrid = clonedGrid;
        } else {
            playerTwoShipGrid = clonedGrid;
        }
    }

    // undo button action listener
    // makes buttons white again
    private void undoPlacement() {
        if (!placementHistory.isEmpty()) {
            Placement lastPlacement = placementHistory.pop();
            int row = lastPlacement.row;
            int col = lastPlacement.col;
            int size = lastPlacement.size;
            boolean wasHorizontal = lastPlacement.isHorizontal;

            if (wasHorizontal) {
                for (int i = 0; i < size; i++) {
                    currentShipGrid[row][col + i] = 0;
                    buttons[row][col + i].setBackground(Color.WHITE);
                }
            } else {
                for (int i = 0; i < size; i++) {
                    currentShipGrid[row + i][col] = 0;
                    buttons[row + i][col].setBackground(Color.WHITE);
                }
            }

            currentShipIndex--; // go back to the previous ship
            updateShipDescription();
            confirmButton.setVisible(false); // hide confirm button after undo
        }
    }

    private class ShipPlacementHandler implements ActionListener {
        private int row, col;

        public ShipPlacementHandler(int row, int col) {
            this.row = row;
            this.col = col;
        }

        public void actionPerformed(ActionEvent e) {
            int shipSize = shipSizes[currentShipIndex];
            if (canPlaceShip(row, col, shipSize)) {
                placeShip(row, col, shipSize);
                placementHistory.push(new Placement(row, col, shipSize, isHorizontal));
                currentShipIndex++;
                if (currentShipIndex >= shipSizes.length) {
                    confirmButton.setVisible(true); // show confirm button when all ships placed
                }updateShipDescription(); //update the desc after each placement
            } else {
                // creates missplacement error window
                UIManager.put("OptionPane.messageFont", new Font("Monospaced", Font.BOLD, 13));
                UIManager.put("OptionPane.messageForeground", new Color(255, 51, 153));
                UIManager.put("Panel.background", new Color(255, 204, 229));
                UIManager.put("OptionPane.background", new Color(255, 204, 229));

                UIManager.put("Button.font", new Font("Monospaced", Font.BOLD, 13));
                UIManager.put("Button.foreground", new Color(255, 51, 153));
                UIManager.put("Button.background", new Color(255, 153, 204));

                JOptionPane.showMessageDialog(window, "Invalid placement. Try again.");
            }
        }

        // !!!!! have to change, can't be adjacent, just for testing
        private boolean canPlaceShip(int row, int col, int size) {
            if (isHorizontal) {
                if (col + size > 10) return false;
                for (int i = 0; i < size; i++) {
                    if (currentShipGrid[row][col + i] != 0) return false;
                }
            } else {
                if (row + size > 10) return false;
                for (int i = 0; i < size; i++) {
                    if (currentShipGrid[row + i][col] != 0) return false;
                }
            }
            return true;
        }

        // marking of the buttons of ship placement
        private void placeShip(int row, int col, int size) {
            if (isHorizontal) {
                for (int i = 0; i < size; i++) {
                    currentShipGrid[row][col + i] = 1;
                    buttons[row][col + i].setBackground(Color.LIGHT_GRAY); 
                }
            } else {
                for (int i = 0; i < size; i++) {
                    currentShipGrid[row + i][col] = 1;
                    buttons[row + i][col].setBackground(Color.LIGHT_GRAY);
                }
            }
        }
    }

    private static class Placement {
        int row, col, size;
        boolean isHorizontal;

        public Placement(int row, int col, int size, boolean isHorizontal) {
            this.row = row;
            this.col = col;
            this.size = size;
            this.isHorizontal = isHorizontal;
        }
    }

    public int[][] getPlayerOneShipGrid() {
        return playerOneShipGrid;
    }

    public int[][] getPlayerTwoShipGrid() {
        return playerTwoShipGrid;
    }
}