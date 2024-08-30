package battleship.controller;

import battleship.model.Cell;
import battleship.model.Player;
import battleship.view.GridButtonView;
import battleship.view.SeePlacementView;

/**
 * \brief Steuerungsklasse für die Platzierungsansicht
 *
 * Verwaltet die Logik zur Anzeige der Schiffsplatzierung eines Spielers.
 * @see SeePlacementView Die Ansichtsklasse, die die Schiffsplatzierung darstellt.
 * @see Player Die Klasse, die die Informationen über den Spieler enthält.
 */
public class SeePlacementController {
    private SeePlacementView view;
    private Player player;

    
    /**
     * \brief Konstruktor der SeePlacementController-Klasse
     *
     * Initialisiert den Controller mit der angegebenen Ansicht und dem Spieler und
     * aktualisiert die Ansicht basierend auf dem aktuellen Spielzustand.
     * @param view Die Ansicht, die die Schiffsplatzierung des Spielers darstellt
     * @param player Der Spieler, dessen Schiffsplatzierung angezeigt wird
     */
    public SeePlacementController(SeePlacementView view, Player player) {
        this.view = view;
        this.player = player;
        updateView();
    }

    /**
     * \brief Aktualisiert den Zustand der Schaltflächen basierend auf dem Zustand der Zelle
     *
     * Durchläuft das Spielfeld des Spielers und aktualisiert den Zustand der Schaltflächen
     * abhängig davon, ob die Zelle getroffen wurde, ein Schiff enthält oder leer ist.
     * @param cell Die Zelle, deren Zustand angezeigt werden soll
     * @param buttonView Die Schaltfläche, die aktualisiert wird
     */
    private void updateView() {
        GridButtonView[][] gridButtons = view.getGridButtons();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                Cell cell = player.getGrid().getCell(i, j);
                GridButtonView buttonView = gridButtons[i][j];
                if (cell.isHit()) {
                    if (cell.hasShip()) {
                        buttonView.setButtonState(GridButtonView.ButtonState.HIT_SHIP, 35, 35);;
                        } else {
                            buttonView.setButtonState(GridButtonView.ButtonState.MISS, 35, 35);
                            }
                } else if (cell.hasShip()) {
                    buttonView.setButtonState(GridButtonView.ButtonState.SHIP, 35, 35);
                    } else {
                        buttonView.setButtonState(GridButtonView.ButtonState.DEFAULT, 35, 35);
                    }
            	}
        	}
    	}
	}

