package aopprojecttest.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import aopprojecttest.controller.StartController;

/**
 * \brief Darstellung der Münzwurf Ansicht
 *
 * Die Klasse erstellt die grafische Benutzeroberfläche für den Münzwurf.
 */
public class CoinTossView {
	private JButton tossButton;
    private JLabel resultLabel;
    private JFrame window;
    
    /**
     * \brief Konstruktor der CoinTossView Klasse
     *
     * Initialisiert das Fenster und die zugehörigen GUI-Komponenten].
     * Dazu gehören die Schaltfläche zum Werfen der Münze und ein Label zur Anzeige des Ergebnisses.
     * 
     * @see StartView Die Startansicht, zu der zurückgekehrt wird, wenn das Fenster geschlossen wird.
     */
    public CoinTossView() {

    	window = new JFrame("Coin Toss");
    	window.setSize(400, 200);
    	window.setResizable(false);
    	window.setLocationRelativeTo(null);
    	window.setLayout(new BorderLayout());
    	window.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

    	window.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
            	window.dispose();
            	StartView startView = new StartView();
                new StartController(startView);
            }
        });

        resultLabel = new JLabel("Click to toss the coin", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Monospaced", Font.BOLD, 23));
        resultLabel.setForeground(new Color(255, 102, 178));
        window.add(resultLabel, BorderLayout.CENTER);

        tossButton = new JButton("Toss Coin");
        tossButton.setFont(new Font("Monospaced", Font.BOLD, 20));
        tossButton.setBackground(new Color(255, 153, 204));
        tossButton.setForeground(new Color(255, 51, 153));
        window.add(tossButton, BorderLayout.SOUTH);
        
        window.setVisible(true);
    }

    /**
     * \brief Setzt die Aktion für den Toss Button
     *
     * Verbindet einen ActionListener mit der Schaltfläche zum Werfen der Münze.
     *
     * @param actionListener Der ActionListener, der beim Klicken auf die Schaltfläche ausgeführt wird
     * @see CoinTossController
     */
    public void setTossButtonAction(ActionListener actionListener) {
        tossButton.addActionListener(actionListener);
    }

    /**
     * \brief Setzt den Ergebnistext
     *
     * Setzt den Text des Labels, das das Ergebnis des Münzwurfs anzeigt.
     *
     * @param text Der Text, der im Ergebnislabel angezeigt werden soll
     * @see CoinTossController
     */
    public void setResultText(String text) {
        resultLabel.setText(text);
    }

    /**
     * \brief Setzt den Text der Toss-Schaltfläche
     *
     * Setzt den Text auf der Schaltfläche zum Werfen der Münze.
     *
     * @param text Der Text, der auf der Schaltfläche angezeigt werden soll
     * @see CoinTossController
     */
    public void setTossButtonText(String text) {
        tossButton.setText(text);
    }

    /**
     * \brief Entfernt alle ActionListener der Toss-Schaltfläche
     *
     * Entfernt alle an die Toss-Schaltfläche gebundenen ActionListener.
     *
     * @see CoinTossController
     */
    public void removeTossButtonActionListeners() {
        for (ActionListener al : tossButton.getActionListeners()) {
            tossButton.removeActionListener(al);
        }
    }
    
    /**
     * \brief Schließt das Münzwurf Fenster
     *
     * Schließt das Fenster der Münzwurf Ansicht. 
     *     
     * @see CoinTossController

     */
    public void disposeWindow() {
        window.dispose();
    }
}