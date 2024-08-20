package aopprojecttest.controller;

import aopprojecttest.model.Player;
import aopprojecttest.model.Ship;
import aopprojecttest.view.ShipPlacementView;
import aopprojecttest.view.CoinTossView;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Stack;

import javax.swing.JButton;
import javax.swing.JOptionPane;

public class PlacementController {
    private ShipPlacementView player1View;
    private ShipPlacementView player2View;
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private ShipPlacementView currentView;

    private Stack<ShipPlacement> placementHistory;
    private boolean isHorizontal = true;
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


    public PlacementController(ShipPlacementView player1View, Player player1, Player player2) {
        this.player1View = player1View;
        this.player1 = player1;
        this.player2 = player2;
        this.currentPlayer = player1;
        this.currentView = player1View;
        this.placementHistory = new Stack<>();
        initController(player1View);
        updateShipDescription();
    }

    private void initController(ShipPlacementView view) {
        JButton[][] gridButtons = view.getGridButtons();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                gridButtons[i][j].addActionListener(new ShipPlacementHandler(i, j));
            }
        }

        view.getRotateButton().addActionListener(e -> isHorizontal = !isHorizontal);
        view.getUndoButton().addActionListener(e -> undoPlacement());
        view.getConfirmButton().addActionListener(e -> confirmPlacement());
    }

    private void undoPlacement() {
        if (!placementHistory.isEmpty()) {
            ShipPlacement lastPlacement = placementHistory.pop();
            for (int[] coord : lastPlacement.getCoordinates()) {
                int row = coord[0];
                int col = coord[1];
                currentPlayer.getGrid().getCell(row, col).setOccupied(false);
                currentView.getGridButtons()[row][col].setBackground(Color.WHITE);
            }
            currentShipIndex--;
            updateShipDescription();
            currentView.getConfirmButton().setVisible(false);
        }
    }

    private void confirmPlacement() {
        currentPlayer.saveGrid();

        if (currentPlayer == player1 && player2 != null) {
            // Close the first player's window and open the second player's window
            currentView.disposeWindow();
            currentPlayer = player2;
            player2View = new ShipPlacementView(player2.getName());
            currentView = player2View;
            currentShipIndex = 0;
            placementHistory.clear();
            initController(player2View);
            updateShipDescription();
        } else {
            // Proceed to the next step, e.g., Coin Toss or Game Start
            currentView.disposeWindow();
            new CoinTossController(player1, player2, player2 == null);        }
    }
    
    private void updateShipDescription() {
        if (currentShipIndex < shipDescriptions.length) {
            currentView.setShipName("Placing: " + shipDescriptions[currentShipIndex]);
            } else {
            currentView.setShipName("All ships placed. Ready to confirm.");
            currentView.showConfirmButton();
        }
    }

    private class ShipPlacementHandler implements ActionListener {
        private int row, col;

        public ShipPlacementHandler(int row, int col) {
            this.row = row;
            this.col = col;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            int shipSize = shipSizes[currentShipIndex];
            if (canPlaceShip(row, col, shipSize)) {
                placeShip(row, col, shipSize);
                currentShipIndex++;
                updateShipDescription();
                if (currentShipIndex >= shipSizes.length) {
                    currentView.showConfirmButton();
                } 
            } else {
                JOptionPane.showMessageDialog(currentView.getWindow(),
                        "Invalid placement. Ships must not overlap and must be within the grid.",
                        "Placement Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        private boolean canPlaceShip(int row, int col, int size) {
            int startRow = Math.max(0, row - 1);
            int endRow = Math.min(9, row + (isHorizontal ? 0 : size - 1) + 1);
            int startCol = Math.max(0, col - 1);
            int endCol = Math.min(9, col + (isHorizontal ? size - 1 : 0) + 1);

            for (int r = startRow; r <= endRow; r++) {
                for (int c = startCol; c <= endCol; c++) {
                    if (currentPlayer.getGrid().getCell(r, c).isOccupied()) {
                        return false;
                    }
                }
            }

            if (isHorizontal) {
                if (col + size > 10) return false;
                for (int i = 0; i < size; i++) {
                    if (currentPlayer.getGrid().getCell(row, col + i).isOccupied()) {
                        return false;
                    }
                }
            } else {
                if (row + size > 10) return false;
                for (int i = 0; i < size; i++) {
                    if (currentPlayer.getGrid().getCell(row + i, col).isOccupied()) {
                        return false;
                    }
                }
            }
            return true;
        }

        private void placeShip(int row, int col, int size) {
            int[][] coordinates = new int[size][2];
            Ship newShip = new Ship(size);
            
            for (int i = 0; i < size; i++) {
                if (isHorizontal) {
                    currentPlayer.getGrid().getCell(row, col + i).setShip(newShip);
                    currentView.getGridButtons()[row][col + i].setBackground(new Color(255, 51, 153));
                    coordinates[i] = new int[]{row, col + i};
                } else {
                    currentPlayer.getGrid().getCell(row + i, col).setShip(newShip);
                    currentView.getGridButtons()[row + i][col].setBackground(new Color(255, 51, 153));
                    coordinates[i] = new int[]{row + i, col};
                }
            }
            newShip.setOccupiedCells(coordinates);
            placementHistory.push(new ShipPlacement(coordinates));
        }
    }

    private static class ShipPlacement {
        private final int[][] coordinates;

        public ShipPlacement(int[][] coordinates) {
            this.coordinates = coordinates;
        }

        public int[][] getCoordinates() {
            return coordinates;
        }
    }
}
