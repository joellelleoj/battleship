package battleship.controller;

import battleship.model.*;
import battleship.Main;
import battleship.view.*;
import java.awt.event.*;

/**
 * \brief Steuerungsklasse für das Spiel
 *
 * Verwaltet den gesamten Spielablauf. Sie steuert die Züge der Spieler, 
 * aktualisiert die Anzeige der Benutzeroberfläche, behandelt die Markierungsmodi und beendet das Spiel, 
 * sobald ein Spieler alle gegnerischen Schiffe versenkt hat.
 * @see Player Die Klasse, die die Informationen über die Spieler enthält.
 * @see GameBoardView Die Ansicht, die das Spielfeld darstellt.
 * @see SeePlacementView Die Ansicht, die die Platzierung der Schiffe eines Spielers zeigt.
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
    private SeePlacementView placementView;
    private boolean isMarkingMode = false;
    private boolean isUndoMarkingMode = false;
    
    /**
     * \brief Konstruktor der GameController Klasse
     *
     * Initialisiert die Spielsteuerung, legt die Spieler und den Startspieler fest und 
     * richtet die Spielfeldansicht ein. Das Spiel beginnt sofort nach der Initialisierung.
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
     * Richtet die Spielfeldansicht ein, indem die Schaltflächenaktionen festgelegt werden,
     * die je nach Spielerzug unterschiedliche Funktionen ausführen. 
     * Steuerungselemente wie Markieren, Rückgängig machen und Ansehen der Platzierung werden ebenfalls eingerichtet.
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
    
    
    // Getter
    private Player getCurrentPlayer() { return player1Turn ? player1 : player2; }
    
    
    /**
     * \brief Handhabt die Schaltflächenklicks der Spieler
     *
     * Die Methode wird aufgerufen, wenn ein Spieler auf ein Feld im Spielfeld klickt. 
     * Sie verarbeitet den Klick basierend auf dem aktuellen Spielzustand und aktualisiert 
     * das Spielfeld entsprechend.
     *
     * @param player Der aktuelle Spieler, der den Klick ausführt
     * @param opponent Der Gegner des aktuellen Spielers
     * @param buttons Das Gitter der Schaltflächen des aktuellen Spielers
     * @param row Die Zeile des geklickten Feldes
     * @param col Die Spalte des geklickten Feldes
     * @pre Das Spiel muss aktiv sein und der Spieler muss an der Reihe sein
     */
    private void playerMoves(Player player, Player opponent, GridButtonView[][] buttons, int row, int col) {        
        Cell cell = opponent.getGrid().getCell(row, col);

        if (isMarkingMode) {
        	if (!cell.isHit()) {
                buttons[row][col].setButtonState(GridButtonView.ButtonState.MARKED, 30, 30);                
                cell.setMarked(true);
        	}
            } else if (isUndoMarkingMode) {
            	if (cell.isMarked()) {
                    buttons[row][col].setButtonState(GridButtonView.ButtonState.DEFAULT, 30, 30);
                    cell.setMarked(false);
            	}
            } else {
            if (cell.isHit()) return;
            handleAttack(player, opponent, buttons[row][col], cell);
            checkGameStatus(player);
        }
    }
    
    /**
     * \brief Handhabt den Angriff auf eine Zelle des Gegners
     *
     * Führt einen Angriff auf das gewählte Feld aus, aktualisiert den Status der Zelle
     * und überprüft, ob das Spiel gewonnen wurde.
     *
     * @param player Der aktuelle Spieler, der den Angriff durchführt
     * @param opponent Der Gegner, dessen Zelle angegriffen wird
     * @param button Die Schaltfläche, die den Status der Zelle anzeigt
     * @param cell Die Zelle, die angegriffen wird
     */
    private void handleAttack(Player player, Player opponent, GridButtonView button, Cell cell) {
        if (cell.isHit()) return;
        
        cell.hit();
        
        if (cell.hasShip()) {
            button.setButtonState(GridButtonView.ButtonState.HIT, 30, 30);
            boardView.setActionDescription(cell.getShip().isSunk() ? player.getName() + " sunk a ship" : player.getName() + " hit a ship");
            player.incrementHitCount();
        } else {
            button.setButtonState(GridButtonView.ButtonState.MISS, 30, 30);
            boardView.setActionDescription("Miss");
        }
    }
    
    
    /**
     * \brief Aktiviert den Markierungsmodus
     */
    private void enterMarkingMode() {
        isMarkingMode = true;
        isUndoMarkingMode = false;
    }
    
    /**
     * \brief Aktiviert den Modus zum Rückgängigmachen von Markierungen
     */
    private void enterUndoMarkingMode() {
        isMarkingMode = false;
        isUndoMarkingMode = true;
    }

    /**
     * \brief Beendet den Markierungsmodus
     */
    private void exitMarkingMode() {
        isMarkingMode = false;
        isUndoMarkingMode = false;
    }

    /**
     * \brief Zeigt die Platzierung der Schiffe des aktuellen Spielers an
     *
     * Öffnet eine neue Ansicht, die die Platzierung der Schiffe des aktuellen Spielers zeigt.
     * Diese Ansicht schließt sich automatisch, wenn der Spielzug gewechselt wird.
     */
    private void showPlacementView(Player player) {
        if (placementView == null) {
            SeePlacementView currentPlacementView = new SeePlacementView(boardView, player.getName());
            new SeePlacementController(currentPlacementView, player);
            placementView = currentPlacementView;

            placementView.getWindow().addWindowListener(new WindowAdapter() {
                public void windowClosing(WindowEvent e) {
                	placementView = null;
                }
            });
        }
    }
   
    /**
     * \brief Überprüft den Spielstatus nach einem Zug
     *
     * Prüft, ob der aktuelle Spieler das Spiel gewonnen hat und wechselt den Spielzug, wenn nicht.
     * Falls der Debug-Modus aktiv ist, erfolgt kein automatischer Zugwechsel.
     * @param currentPlayer Der aktuelle Spieler, der seinen Zug abgeschlossen hat
     */
    protected void checkGameStatus(Player currentPlayer) {
        if (currentPlayer.hasWon()) {
            endGame(currentPlayer.getName() + " Wins");
        } else if (!isDebugOn) {
            switchTurn();
        }
    }
      
    
    /**
     * \brief Wechselt den Spielzug zum anderen Spieler
     *
     * Wechselt die Spielzuganzeige und aktiviert das Gitter des Spielers, 
     * der an der Reihe ist, während das Gitter des anderen Spielers deaktiviert wird.
     * @post Der Spielzug wechselt zum anderen Spieler
     */
    protected void switchTurn() {
        player1Turn = !player1Turn;
        if (placementView != null) {
        	placementView.getWindow().dispose();
        	placementView = null; 
        }
        updateTurnIndicator();
        updateGridStates();
    }

    /**
     * \brief Aktualisiert die Anzeige des aktuellen Spielzugs
     */
    private void updateTurnIndicator() {
        boardView.setTurnIndicator(player1Turn ? "Player 1's Turn" : "Player 2's Turn");
    }

    /**
     * \brief Aktualisiert oder deaktiviert das Spielfeldgitter
     */
    private void updateGridStates() {
        boardView.enablePlayerOneGrid(player1Turn);
        boardView.enablePlayerTwoGrid(!player1Turn);
    }

    /**
     * \brief Beendet das Spiel und zeigt den Gewinner an
     *
     * @param winnerName Der Name des Spielers, der das Spiel gewonnen hat
     */
    protected void endGame(String winnerName) {
        new GameOverController(winnerName);        }
}
