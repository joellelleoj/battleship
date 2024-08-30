package battleship.controller;

import battleship.view.GameOverView;
import battleship.view.StartView;

import java.awt.Window;
import javax.swing.JFrame;


/**
 * \brief Steuerung für das Game-Over-Fenster
 *
 * Verwaltet die Logik und Benutzerinteraktionen im Game-Over-Fenster.
 * Sie bietet eine Schaltfläche zum Beenden des Spiels und zum Neustart des Spiels durch Rückkehr zur Startansicht.
 * @see GameOverView Die Ansichtsklasse für das Game-Over-Fenster.
 */
public class GameOverController {
    private final GameOverView view;

    /**
     * \brief Konstruktor der GameOverController Klasse
     *
     * Initialisiert den Controller mit der Game-Over-Ansicht und verbindet die Aktion der Schaltfläche.
     * @param winnerName Der Name des Spielers, der das Spiel gewonnen hat
     */
    public GameOverController(String winnerName) {
        this.view = new GameOverView(winnerName);
        view.getButton("finishButton").addActionListener(e -> ExitButtonListener());
    }

    
    /**
     * \brief Methode zur Handhabung der Exit-Schaltfläche
     *
     * Die Methode wird ausgeführt, wenn der Benutzer auf die Exit-Schaltfläche klickt.
     * Sie setzt den Debug-Modus zurück, schließt alle offenen Fenster und öffnet die Startansicht.
     */
    private void ExitButtonListener() {
        StartController.setDebugMode(false);
        for (Window window : Window.getWindows()) {
            if (window instanceof JFrame) {
                window.dispose();
            }
        }
        StartView startView = new StartView();
        new StartController(startView);
    }
}

