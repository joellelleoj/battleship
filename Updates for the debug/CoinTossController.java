package aopprojecttest.controller;

import aopprojecttest.model.Player;
import aopprojecttest.view.CoinTossView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CoinTossController {
    private CoinTossView coinTossView;
    private Player playerOne;
    private Player playerTwo;
    private boolean isOnePlayerMode;
    private boolean isDebugon;
    
    public CoinTossController(Player playerOne, Player playerTwo, boolean isOnePlayerMode) {
    	this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.isOnePlayerMode = isOnePlayerMode;
        this.coinTossView = new CoinTossView();
        this.isDebugon = StartController.getDebugModeon();
        coinTossView.setTossButtonAction(new TossCoinAction());
    }
    
    
    private class TossCoinAction implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
        	 boolean playerOneStarts = Math.random() < 0.5;
             coinTossView.setResultText(playerOneStarts ? "Player 1 starts!" : "Player 2 starts!");
             coinTossView.setTossButtonText("Start Game");
             coinTossView.removeTossButtonActionListeners();
             coinTossView.setTossButtonAction(new StartGameAction(playerOneStarts));
         }
     }


    private class StartGameAction implements ActionListener {
        private boolean playerOneStarts;

        public StartGameAction(boolean playerOneStarts) {
            this.playerOneStarts = playerOneStarts;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
        	//System.out.println("Start Debug mode is now " + (isDebugon ? "ON" : "OFF"));
        	if(isDebugon) {	
        		new DebugMode(playerOne, playerTwo, playerOneStarts);
        	}else{
        		new GameController(playerOne, playerTwo, playerOneStarts);}
            coinTossView.disposeWindow();
        }
    }
}