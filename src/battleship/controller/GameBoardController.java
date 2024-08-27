package battleship.controller;

import battleship.model.Player;
import battleship.Main;
import battleship.model.Cell;
import battleship.view.GameBoardView;
import battleship.view.GameOverView;
import battleship.view.GuiManager;
import battleship.view.SeePlacementView;

import java.awt.*;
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
    	JButton[][] player1Buttons = boardView.getPlayerOneButtons();
        JButton[][] player2Buttons = boardView.getPlayerTwoButtons();

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                int row = i;
                int col = j;

                player1Buttons[i][j].addActionListener(e -> handleButtonClick(player1, player2, player1Buttons, row, col));
                player2Buttons[i][j].addActionListener(e -> handleButtonClick(player2, player1, player2Buttons, row, col));
            }
        }
        
        boardView.getMarkButton().addActionListener(e -> enterMarkingMode());
        boardView.getUndoMarkButton().addActionListener(e -> enterUndoMarkingMode());
        boardView.getCancelMarkButton().addActionListener(e -> exitMarkingMode());
        boardView.getViewPlacementButton().addActionListener(e -> showPlacementView());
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
    private void showPlacementView() {
        if (currentPlacementView == null) {
            if (player1Turn) {
                currentPlacementView = new SeePlacementView(player1);
            } else {
                currentPlacementView = new SeePlacementView(player2);
            }

            currentPlacementView.getWindow().addWindowListener(new WindowAdapter() {
                public void windowClosing(WindowEvent e) {
                    currentPlacementView = null;
                }
            });
        }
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
    private void handleButtonClick(Player currentPlayer, Player opponent, JButton[][] currentButtons, int row, int col) {
        ImageIcon resizedIcon = GuiManager.createImageIcon(40, 40);

        Cell cell = opponent.getGrid().getCell(row, col);

        if (isMarkingMode) {
            if (!cell.isHit()) {
                currentButtons[row][col].setBackground(new Color(0, 255, 128)); 
                cell.setMarked(true); 
            }
        } else if (isUndoMarkingMode) {
            if (cell.isMarked()) {
                currentButtons[row][col].setBackground(Color.WHITE); 
                cell.setMarked(false); 
            }
        } else {

            if (cell.isHit()) {
                return; 
            }

            String actionDescription;
            if (cell.isOccupied()) {
                currentButtons[row][col].setIcon(resizedIcon); 
                currentButtons[row][col].setBackground(Color.WHITE);
                cell.hit();
                currentPlayer.incrementHitCount();            
                if (cell.getShip().isSunk()) {
                    actionDescription = currentPlayer.getName() + " sunk a ship";
                } else {
                    actionDescription = currentPlayer.getName() + " hit a ship";
                }
            } else {
                currentButtons[row][col].setBackground(new Color(24, 168, 216));
                cell.hit();
                actionDescription = "Miss";
            }
            currentButtons[row][col].setEnabled(false); 
            currentButtons[row][col].removeMouseListener(currentButtons[row][col].getMouseListeners()[0]);

            boardView.setActionDescription(actionDescription);

            if (currentPlayer.hasAllShipsSunk()) {
                endGame(currentPlayer.getName() + " Wins");
            } else if (!isDebugOn) {
                switchTurn();
            }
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
        String turnText = player1Turn ? "Player 1's Turn" : "Player 2's Turn";
        boardView.setTurnIndicator(turnText);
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
