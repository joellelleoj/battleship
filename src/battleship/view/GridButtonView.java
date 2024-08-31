package battleship.view;

import javax.swing.*;
import java.awt.*;

/**
 * \brief Darstellung einer Schaltfläche des Spielbretts
 * 
 * Die Klasse repräsentiert eine Schaltfläche auf dem Spielfeld,
 * die verschidene Zustände annehmen kann.
 */
public class GridButtonView {
    private final JButton button;    

    
    /**
     * \brief Konstruktor der GridButtonView-Klasse
     * 
     * Initialisiert die Schaltfläche mit Standard-Eigenschaften.
     */
    public GridButtonView() {
        button = new JButton();
        button.setBackground(Color.WHITE);
		button.setPreferredSize(new Dimension(35, 35));
		button.setBorder(BorderFactory.createLineBorder(new Color(255,51,153), 1));
    }
    
    /**
     * \brief Möglichen Zustände einer Schaltfläche
     */
    public enum ButtonState { HIT, MISS, SHIP, MARKED, WATER, HIT_SHIP, DEFAULT }
    
    
    /**
     * \brief Gibt die Schaltfläche zurück
     * 
     * @return die JButton-Instanz
     */
    public JButton getButton() {
        return button;
    }

    
    /**
     * \brief Setzt den Zustand der Schaltfläche
     *
     * Basierend auf dem übergebenen Zustand und Symbol, wird das Aussehen der Schaltfläche angepasst.
     * @param state Der Zustand der Schaltfläche
     * @param width Die Breite des Icons.
     * @param height Die Höhe des Icons
     */
    public void setButtonState(ButtonState state, int width, int height) {
    	button.setIcon(null);
        switch (state) {
            case HIT:
                button.setIcon(GuiManager.createImageIcon(width, height));
                button.setBackground(Color.WHITE);
                button.setEnabled(false);
                break;
            case MISS:
                button.setBackground(new Color(24, 168, 216));
                button.setEnabled(false);
                break;
            case SHIP:
                button.setBackground(new Color(255, 153, 204));
                break;
            case MARKED:
                button.setBackground(new Color(0, 255, 128));
                break;
            case WATER:
                button.setBackground(new Color(204, 255, 255));
                break;
            case HIT_SHIP:		// for seePlacement and Debug
                button.setIcon(GuiManager.createImageIcon(width, height));
                button.setBackground(new Color(255, 153, 204));
                break;
            default:
                button.setBackground(Color.WHITE);
                break;
        }
    }
}
