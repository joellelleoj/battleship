package aopprojecttest.controller;

import aopprojecttest.view.GameOverView;
import aopprojecttest.view.ShipPlacementView;
import aopprojecttest.view.StartView;
import aopprojecttest.model.Player;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameOverController {
    private GameOverView view;
    private Player playerOne;
    private Player playerTwo;
    private boolean isOnePlayerMode;

    public GameOverController(String winnerName, Player playerOne, Player playerTwo, boolean isOnePlayerMode) {
        this.view = new GameOverView(winnerName);
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.isOnePlayerMode = isOnePlayerMode;

        this.view.setReplayButtonAction(new ReplayButtonListener());
        this.view.setReviewButtonAction(new ReviewButtonListener());
        this.view.setExitButtonAction(new ExitButtonListener());
    }

    class ReplayButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Restart the game, beginning with the ship placement phase
            if (isOnePlayerMode) {
                playerOne = new Player("Player 1", false);
                playerTwo = new Player("Computer", true);

                ShipPlacementView placementView = new ShipPlacementView(playerOne.getName());
                new PlacementController(placementView, playerOne, null);

                placementView.getConfirmButton().addActionListener(ev -> {
                    placementView.getWindow().dispose();
                    playerTwo.getBot().placeShipsAutomatically();
                    new CoinTossController(playerOne, playerTwo, true);
                });
            } else {
                // Two-player mode
                playerOne = new Player("Player 1", false);
                playerTwo = new Player("Player 2", false);

                ShipPlacementView placementView1 = new ShipPlacementView(playerOne.getName());
                new PlacementController(placementView1, playerOne, playerTwo);

                placementView1.getConfirmButton().addActionListener(ev -> {
                    placementView1.getWindow().dispose();
                    ShipPlacementView placementView2 = new ShipPlacementView(playerTwo.getName());
                    new PlacementController(placementView2, playerTwo, null);
                    placementView2.getConfirmButton().addActionListener(ev2 -> {
                        placementView2.getWindow().dispose();
                        new CoinTossController(playerOne, playerTwo, false);
                    });
                });
            }
            view.disposeWindow();
        }
    }

    class ReviewButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Implement the logic to review the game moves
            // This could involve showing the sequence of hits/misses on a grid or something similar
        }
    }

    class ExitButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.disposeWindow();
            StartView startView = new StartView();
            new StartController(startView);
        }
    }
}
