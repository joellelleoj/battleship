package aopprojecttest.controller;

import aopprojecttest.model.Player;
import aopprojecttest.model.Cell;
import aopprojecttest.view.BoardView;
import aopprojecttest.view.DebugModeView;
import aopprojecttest.view.GameOverView;

import java.awt.Color;

import javax.swing.JButton;

public class GameController {
	protected Player playerOne;
	protected Player playerTwo;
    protected BoardView boardView;
    protected boolean playerOneTurn;
    private boolean isDebugon;



    public GameController(Player playerOne, Player playerTwo, boolean playerOneStarts) {
    	this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.playerOneTurn = playerOneStarts;
        this.isDebugon = StartController.getDebugModeon();
        
 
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
    }
    
    


    private void handleButtonClick(Player currentPlayer, Player opponent, JButton[][] currentButtons, int row, int col) {

        Cell cell = opponent.getGrid().getCell(row, col);
        if (cell.isHit()) {
            return; // Cell already hit, do nothing
        }
        if (cell.isOccupied()) {
            currentButtons[row][col].setBackground(Color.RED); // Hit
            cell.setHit(true); // Mark the cell as hit
            currentPlayer.incrementHitCount();
        } else {
            currentButtons[row][col].setBackground(Color.BLUE); // Miss
            cell.setHit(true);
        }
        
        if(!isDebugon){
        	currentButtons[row][col].setEnabled(false); // Disable button after clicking
            currentButtons[row][col].removeMouseListener(currentButtons[row][col].getMouseListeners()[0]);
        	if (currentPlayer.hasAllShipsSunk()) {
        		endGame(currentPlayer.getName() + " Wins!");
        	}else{
        		switchTurn();
        	}
        }
    }

    protected void switchTurn() {
        playerOneTurn = !playerOneTurn;
        updateTurnIndicator();
        updateGridStates();
    }
    


    protected void updateTurnIndicator() {
        String turnText = playerOneTurn ? "Player 1's Turn" : "Player 2's Turn";
        boardView.setTurnIndicator(turnText);
    }

    protected void updateGridStates() {
        boardView.enablePlayerOneGrid(playerOneTurn);
        boardView.enablePlayerTwoGrid(!playerOneTurn);
    }

    private void endGame(String winnerName) {
        new GameOverView(winnerName);
        boardView.disposeWindow();
    }
}
