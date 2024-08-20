package aopprojecttest.controller;

import aopprojecttest.view.*;
import aopprojecttest.model.Player;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StartController {
    private StartView startView;

    public StartController(StartView startView) {
        this.startView = startView;
        initController();
    }

    private void initController() {
        startView.getOnePlayerButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Player playerOne = new Player("Player 1", false); //@author Reb: added a boolean parameter to all the objects of class Player
                Player computer = new Player("Computer", true); // Assuming a basic Player object, use ComputerPlayer if necessary
                new PlacementController(new ShipPlacementView(playerOne.getName()), playerOne, computer);
                startView.getWindow().dispose();
            }
        });

        startView.getTwoPlayerButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Player playerOne = new Player("Player 1", false);
                Player playerTwo = new Player("Player 2", false);
                new PlacementController(new ShipPlacementView(playerOne.getName()), playerOne, playerTwo);
                startView.getWindow().dispose();
            }
        });

        startView.getRulesButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new RulesView();
            }
        });

        startView.getExitButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }
}
