package battleship;

import battleship.controller.StartController;
import battleship.view.StartView;

/**
 * \brief Hauptklasse des Spiels
 *
 * Diese Klasse dient als Einstiegspunkt für das Spiel. 
 * Sie initialisiert das Startfenster und die zugehörige Steuerung.
 */
public class Main {
	
	/**
     * \brief Hauptmethode des Spiels
     *
     * Der Einstiegspunkt der Anwendung, die die Startansicht und den Controller initialisiert.
     */
	public static void main(String[] args) {
		StartView startView = new StartView();
	    new StartController(startView);
	} 
}
