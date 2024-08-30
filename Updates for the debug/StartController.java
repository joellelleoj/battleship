package aopprojecttest.controller;

import aopprojecttest.view.*;
import aopprojecttest.model.Player;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StartController {
    private StartView startView;
    private static boolean isDebugon = false;

    public StartController(StartView startView) {
        this.startView = startView;
        initController();
    }

    private void initController() {
        startView.getOnePlayerButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Player playerOne = new Player("Player 1");
                Player computer = new Player("Computer"); // Assuming a basic Player object, use ComputerPlayer if necessary
                new PlacementController(new ShipPlacementView(playerOne.getName()), playerOne, null);
                startView.getWindow().dispose();
            }
        });

        startView.getTwoPlayerButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Player playerOne = new Player("Player 1");
                Player playerTwo = new Player("Player 2");
                new PlacementController(new ShipPlacementView(playerOne.getName()), playerOne, playerTwo);
                startView.getWindow().dispose();
            }
        });

        startView.getRulesButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new RulesView();
            }
        });

        startView.getDebugButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	isDebugon = !isDebugon;
            	System.out.println("Debug mode is now " + (isDebugon ? "ON" : "OFF"));
            }
        });
    }
    
    public static boolean getDebugModeon() {
    	return isDebugon;
    }
}
