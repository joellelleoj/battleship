package battleship.controller;

import battleship.model.Cell;
import battleship.model.Player;
import battleship.view.GridButtonView;
import battleship.view.GuiManager;
import battleship.view.SeePlacementView;

import javax.swing.*;

public class SeePlacementController {
    private SeePlacementView view;
    private Player player;

    public SeePlacementController(SeePlacementView view, Player player) {
        this.view = view;
        this.player = player;
        updateView();
    }

    private void updateView() {
        ImageIcon icon = GuiManager.createImageIcon(30, 30);
        GridButtonView[][] gridButtons = view.getGridButtons();

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                Cell cell = player.getGrid().getCell(i, j);
                GridButtonView buttonView = gridButtons[i][j];
                if (cell.isHit()) {
                    if (cell.hasShip()) {
                        buttonView.setButtonState(GridButtonView.ButtonState.HIT, icon);;
                        buttonView.setButtonState(GridButtonView.ButtonState.SHIP, null);
                        } else {
                            buttonView.setButtonState(GridButtonView.ButtonState.MISS, null);
                            }
                } else if (cell.hasShip()) {
                    buttonView.setButtonState(GridButtonView.ButtonState.SHIP, null);
                    } else {
                        buttonView.setButtonState(GridButtonView.ButtonState.DEFAULT, null);
                        }
            }
        }
    }
}

