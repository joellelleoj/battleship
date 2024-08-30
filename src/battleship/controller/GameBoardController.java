package battleship.controller;

import battleship.model.Player;
import battleship.Main;
import battleship.model.Cell;
import battleship.view.GameBoardView;
import battleship.view.GameOverView;
import battleship.view.GridButtonView;
import battleship.view.GuiManager;
import battleship.view.SeePlacementView;

import javax.swing.*;
import java.awt.event.*;

/**
 * \brief Steuerungsklasse für das Spiel
 *
 * Die Klasse verwaltet den Spielablauf im Spiel. Sie steuert die Züge der Spieler, 
 * aktualisiert die Anzeige der Benutzeroberfläche, behandelt die Markierungsmodi und beendet das Spiel, 
 * wenn ein Spieler alle gegnerischen Schiffe versenkt hat.
 *
 * @see Player Die Klasse, die die Informationen über die Spieler enthält.
 * @see BoardView Die Ansicht, die das Spielfeld darstellt.
 * @see PlacementView Die Ansicht, die die Platzierung der Schiffe eines Spielers zeigt.
 * @see GameOverView Die Ansicht, die das Spielende anzeigt.
 * @see Cell Die Klasse, die eine Zelle des Spielfelds repräsentiert.
 * @see Main Die Hauptklasse des Spiels, die Ressourcen und den Einstiegspunkt bereitstellt.
 */
public class GameBoardController {
    protected Player player1;
    protected Player player2;
    protected GameBoardView boardView;
    protected boolean player1Turn;
    private boolean isDebugOn;
    private SeePlacementView currentPlacementView;
    private boolean isMarkingMode = false;
    private boolean isUndoMarkingMode = false;
    
    /**
     * \brief Konstruktor der GameController Klasse
     *
     * Initialisiert die Spielsteuerung, setzt die Spieler und den Startspieler fest und 
     * richtet die Spielfeldansicht ein. Das Spiel wird danach sofort gestartet.
     *
     * @param playerOne Der erste Spieler
     * @param playerTwo Der zweite Spieler
     * @param playerOneStarts Boolean-Wert, der angibt, ob Spieler 1 das Spiel beginnt
     */
    public GameBoardController(Player player1, Player player2, boolean playerOneStarts) {
    	this.player1 = player1;
        this.player2 = player2;
        this.player1Turn = playerOneStarts;
        this.isDebugOn = StartController.isDebugOn();
        
        boardView = new GameBoardView(player1.getName(), player2.getName());
        initializeBoardView();
        updateTurnIndicator();
        updateGridStates();
    }

    /**
     * \brief Initialisiert die Spielfeldansicht
     *
     * Richtet die Spielfeldansicht ein, indem sie den Schaltflächen Aktionen zuweist,
     * die je nach Spielerzug unterschiedliche Funktionen ausführen. 
     * Sie richtet auch die Steuerungselemente wie Markieren, Rückgängig machen und Ansehen der Platzierung ein.
     */
    private void initializeBoardView() {
    	GridButtonView[][] player1Buttons = boardView.getPlayerOneButtons();
    	GridButtonView[][] player2Buttons = boardView.getPlayerTwoButtons();

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                int row = i;
                int col = j;

                player1Buttons[i][j].getButton().addActionListener(e -> playerMoves(player1, player2, player1Buttons, row, col));
                player2Buttons[i][j].getButton().addActionListener(e -> playerMoves(player2, player1, player2Buttons, row, col));
            }
        }
        
        boardView.getButton("markButton").addActionListener(e -> enterMarkingMode());
        boardView.getButton("undoMarkButton").addActionListener(e -> enterUndoMarkingMode());
        boardView.getButton("cancelMarkButton").addActionListener(e -> exitMarkingMode());
        boardView.getButton("viewPlacementButton").addActionListener(e -> showPlacementView(getCurrentPlayer()));
        
        boardView.setActionDescription("  ");
    }
    
    /**
     * \brief Aktiviert den Markierungsmodus
     *
     * Aktiviert den Modus, in dem der Spieler Felder markieren kann, um mögliche Ziele hervorzuheben.
     */
    private void enterMarkingMode() {
        isMarkingMode = true;
        isUndoMarkingMode = false;
    }

    /**
     * \brief Aktiviert den Modus zum Rückgängigmachen von Markierungen
     *
     * Aktiviert den Modus, in dem der Spieler zuvor markierte Felder wieder aufheben kann.
     */
    private void enterUndoMarkingMode() {
        isMarkingMode = false;
        isUndoMarkingMode = true;
    }

    /**
     * \brief Beendet den Markierungsmodus
     *
     *Deaktiviert den Markierungs- und Rückgängigmachmodus.
     */
    private void exitMarkingMode() {
        isMarkingMode = false;
        isUndoMarkingMode = false;
    }

    /**
     * \brief Zeigt die Platzierung der Schiffe des aktuellen Spielers an
     *
     * Öffnet eine neue Ansicht, die die Platzierung der Schiffe des aktuellen Spielers zeigt.
     */
    private void showPlacementView(Player player) {
        if (currentPlacementView == null) {
            SeePlacementView placementView = new SeePlacementView(boardView, player.getName());
            new SeePlacementController(placementView, player);
            currentPlacementView = placementView;

            currentPlacementView.getWindow().addWindowListener(new WindowAdapter() {
                public void windowClosing(WindowEvent e) {
                    currentPlacementView = null;
                }
            });
        }
    }
 
    /**
     * \brief Gibt den aktuellen Spieler zurück
     *
     * Hilfsmethode, um den Spieler zu erhalten, der aktuell am Zug ist.
     *
     * @return Der aktuelle Spieler
     */
    private Player getCurrentPlayer() {
        return player1Turn ? player1 : player2;
    }

    /**
     * \brief Handhabt die Schaltflächenklicks der Spieler
     *
     * Die Methode wird aufgerufen, wenn ein Spieler auf ein Feld im Spielfeld klickt. 
     * Sie verarbeitet den Klick basierend auf dem aktuellen Spielzustand und aktualisiert 
     * das Spielfeld entsprechend.
     *
     * @param currentPlayer Der aktuelle Spieler, der den Klick ausführt
     * @param opponent Der Gegner des aktuellen Spielers
     * @param currentButtons Das Gitter der Schaltflächen des aktuellen Spielers
     * @param row Die Zeile des geklickten Feldes
     * @param col Die Spalte des geklickten Feldes
     * @pre Das Spiel muss aktiv sein und der Spieler muss an der Reihe sein
     */
    private void playerMoves(Player currentPlayer, Player opponent, GridButtonView[][] buttons, int row, int col) {        
    	ImageIcon resizedIcon = GuiManager.createImageIcon(35, 35);
        Cell cell = opponent.getGrid().getCell(row, col);

        if (isMarkingMode) {
        	if (!cell.isHit()) {
                buttons[row][col].setButtonState(GridButtonView.ButtonState.MARKED, null);                cell.setMarked(true);
        	}
            } else if (isUndoMarkingMode) {
            	if (cell.isMarked()) {
                    buttons[row][col].setButtonState(GridButtonView.ButtonState.DEFAULT, null);
                    cell.setMarked(false);
            	}
            } else {
            if (cell.isHit()) return;
            hitAction(currentPlayer, opponent, buttons[row][col], cell, resizedIcon);
            checkGameStatus(currentPlayer);
        }
    }

   
    
    private void checkGameStatus(Player currentPlayer) {
        if (currentPlayer.hasWon()) {
            endGame(currentPlayer.getName() + " Wins");
        } else if (!isDebugOn) {
            switchTurn();
        }
    }
    
    private void hitAction(Player currentPlayer, Player opponent, GridButtonView button, Cell cell, ImageIcon icon) {
        if (cell.isHit()) return;
        
        cell.hit();
        
        if (cell.hasShip()) {
            button.setButtonState(GridButtonView.ButtonState.HIT, icon);
            boardView.setActionDescription(cell.getShip().isSunk() ? currentPlayer.getName() + " sunk a ship" : currentPlayer.getName() + " hit a ship");
            currentPlayer.incrementHitCount();
        } else {
            button.setButtonState(GridButtonView.ButtonState.MISS, null);
            boardView.setActionDescription("Miss");
        }
    }
    
    /**
     * \brief Wechselt den Spielzug zum anderen Spieler
     *
     * Wechselt die Spielzuganzeige und aktiviert das Gitter des Spielers, 
     * der an der Reihe ist, während das Gitter des anderen Spielers deaktiviert wird.
     *
     * @post Der Spielzug wechselt zum anderen Spieler
     */
    protected void switchTurn() {
        player1Turn = !player1Turn;
        if (currentPlacementView != null) {
            currentPlacementView.disposeWindow();
            currentPlacementView = null; 
        }
        updateTurnIndicator();
        updateGridStates();
    }

    /**
     * \brief Aktualisiert die Anzeige des aktuellen Spielzugs
     *
     * Aktualisiert das Label, das anzeigt, welcher Spieler an der Reihe ist.
     */
    private void updateTurnIndicator() {
        boardView.setTurnIndicator(player1Turn ? "Player 1's Turn" : "Player 2's Turn");
    }

    /**
     * \brief Aktualisiert den Status der Spielfeldgitter
     *
     * Aktiviert oder deaktiviert die Spielfeldgitter basierend auf dem aktuellen Spielzug.
     */
    private void updateGridStates() {
        boardView.enablePlayerOneGrid(player1Turn);
        boardView.enablePlayerTwoGrid(!player1Turn);
    }

    /**
     * \brief Beendet das Spiel und zeigt den Gewinner an
     *
     * Beendet das Spiel, wenn ein Spieler alle Schiffe des Gegners versenkt hat, 
     * und zeigt das Game-Over-Fenster mit dem Namen des Gewinners an.
     *
     * @param winnerName Der Name des Spielers, der das Spiel gewonnen hat
     * @see GameOverView Die Ansicht, die das Spielende anzeigt
     */
    protected void endGame(String winnerName) {
        new GameOverController(winnerName);        }
}
