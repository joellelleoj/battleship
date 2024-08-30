package aopprojecttest.controller;

import java.awt.*;
import java.awt.event.*;

import javax.swing.JButton;

import aopprojecttest.model.*;

import aopprojecttest.view.DebugModeView;
import aopprojecttest.view.GameOverView;

public class DebugMode extends GameController{

	//private boolean isMarkingMode;
	//private boolean isUndoMarkingMode;
	private boolean playerOneTurn;
	private DebugModeView debugmodeview;
	JButton[][] playerOneButtons;
    JButton[][] playerTwoButtons;
	
	
	public DebugMode(Player playerOne, Player playerTwo, boolean playerOneStarts) {
		super(playerOne, playerTwo, playerOneStarts);
		
		this.playerOneTurn = playerOneStarts;
		
		boardView = super.boardView;
		playerOneButtons = boardView.getPlayerOneButtons();
		playerTwoButtons = boardView.getPlayerTwoButtons();
			
		debugmodeview = new DebugModeView();
		debugController();
	}
	
	public void debugController() {
		debugmodeview.getswitchTurnButton().addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				switchTurn();
			}	
		});
		
		debugmodeview.getautoWinButton().addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				if (playerOneTurn) {
					AutoWin(playerOne);
				}else{
					AutoWin(playerTwo);
				}
			}	 
		});
		
		debugmodeview.getremoveFogButton().addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				removeFog(playerOne, playerOneButtons);
				removeFog(playerTwo, playerTwoButtons);
			}	
		});
		
	}
	
	private void AutoWin(Player currentPlayer) {
			 new GameOverView(currentPlayer.getName());
			 boardView.disposeWindow();
			 debugmodeview.disposeWindow();
			
	}
		
	private void removeFog(Player currentPlayer, JButton[][] currentButtons){
		Cell cell = new Cell();
		currentPlayer.getGrid();
		for (int row = 0; row < 10; row++) {
			for (int col = 0; col < 10; col++) {
				cell = currentPlayer.getGrid().getCell(row, col);
				if(cell.isHit()) {
					continue; //do nothing the cell is revealed already
				}else{
					if (cell.isOccupied()) {
			            currentButtons[row][col].setBackground(Color.DARK_GRAY); // reveal ships without hits
			        } else {
			            currentButtons[row][col].setBackground(Color.CYAN); // water w/o hits
			        }
				}
			}
		}	
				
	}
	
	
}
