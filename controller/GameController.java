package aopprojecttest.controller;

import aopprojecttest.model.Player;
import aopprojecttest.model.Cell;
import aopprojecttest.view.BoardView;
import aopprojecttest.view.GameOverView;
import aopprojecttest.view.PlacementView;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

public class GameController {
    private Player playerOne;
    private Player playerTwo;
    private BoardView boardView;
    private boolean playerOneTurn;

    private boolean isMarkingMode = false;
    private boolean isUndoMarkingMode = false;
    
    public GameController(Player playerOne, Player playerTwo, boolean playerOneStarts) {
    	this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.playerOneTurn = playerOneStarts;
        
        boardView = new BoardView(playerOne.getName(), playerTwo.getName());
        initializeBoardView();

        updateTurnIndicator();
        updateGridStates();
    }

    private void initializeBoardView() {
    	JButton[][] playerOneButtons = boardView.getPlayerOneButtons();
        JButton[][] playerTwoButtons = boardView.getPlayerTwoButtons();

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                int row = i;
                int col = j;

                playerOneButtons[i][j].addActionListener(e -> handleButtonClick(playerOne, playerTwo, playerOneButtons, row, col));
                playerTwoButtons[i][j].addActionListener(e -> handleButtonClick(playerTwo, playerOne, playerTwoButtons, row, col));
            }
        }
        boardView.getMarkButton().addActionListener(e -> enterMarkingMode());
        boardView.getUndoMarkButton().addActionListener(e -> enterUndoMarkingMode());
        boardView.getCancelMarkButton().addActionListener(e -> exitMarkingMode());
    
        boardView.getViewPlacementButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (playerOneTurn) {
                    new PlacementView(playerOne);
                } else {
                    new PlacementView(playerTwo);
                }
            }
        });
    }
    
    private void enterMarkingMode() {
        isMarkingMode = true;
        isUndoMarkingMode = false;
    }

    private void enterUndoMarkingMode() {
        isMarkingMode = false;
        isUndoMarkingMode = true;
    }

    private void exitMarkingMode() {
        isMarkingMode = false;
        isUndoMarkingMode = false;
    }

    

    private void handleButtonClick(Player currentPlayer, Player opponent, JButton[][] currentButtons, int row, int col) {
        Cell cell = opponent.getGrid().getCell(row, col);
        
        if (isMarkingMode) {
            if (!cell.isHit()) {
                currentButtons[row][col].setBackground(Color.GREEN); // Mark the cell
                cell.setMarked(true); 
            }
        } else if (isUndoMarkingMode) {
            if (cell.isMarked()) {
                currentButtons[row][col].setBackground(Color.WHITE); // Undo the mark
                cell.setMarked(false); 
            }
        } else {
        
        
        if (cell.isHit()) {
            return; // Cell already hit, do nothing
        }
        
        String actionDescription;
        
        if (cell.isOccupied()) {
            currentButtons[row][col].setBackground(Color.RED); 
            cell.hit();  // Mark the cell as hit // Mark the cell as hit
            currentPlayer.incrementHitCount();
            
            if (cell.getShip().isSunk()) {
                actionDescription = "You sunk a ship!";
            

            } else {
                actionDescription = "Hit!";
              

            }
        } else {
            currentButtons[row][col].setBackground(Color.BLUE); // Miss
            cell.hit();  // Mark the cell as hit
            actionDescription = "Missed!";
        }
        currentButtons[row][col].setEnabled(false); // Disable button after clicking
        currentButtons[row][col].removeMouseListener(currentButtons[row][col].getMouseListeners()[0]);
       
        boardView.setActionDescription(actionDescription);
        
        if (currentPlayer.hasAllShipsSunk()) {
        	endGame(currentPlayer.getName() + " Wins!");
        } else {
            switchTurn();
        }
    }
    }

    private void switchTurn() {
        playerOneTurn = !playerOneTurn;
        updateTurnIndicator();
        updateGridStates();
    }

    private void updateTurnIndicator() {
        String turnText = playerOneTurn ? "Player 1's Turn" : "Player 2's Turn";
        boardView.setTurnIndicator(turnText);
    }

    private void updateGridStates() {
        boardView.enablePlayerOneGrid(playerOneTurn);
        boardView.enablePlayerTwoGrid(!playerOneTurn);
    }

    private void endGame(String winnerName) {
        new GameOverView(winnerName);
       // boardView.disposeWindow();
    }
}
