package battleship.controller;

import battleship.model.Player;
import battleship.view.RulesView;
import battleship.view.ShipPlacementView;
import battleship.view.StartView;

/**
 * \brief Steuerung für das Startfenster
 * 
 * Verwalter die Logik und Benutzerinteraktionen im Startfenster. 
 * Verbindet die Schaltlächen mit den entsprechenden Aktionen, wie Spielstart, 
 * Umschalten des Debug-Modus, Anzeigen der Spielregeln und Beenden des Spiels
 *
 * @see StartView Die Ansichtsklasse für das Startfenster.
 * @see PlacementController Die Steuerungsklasse für die Platzierung der Schiffe.
 * @see Player Die Modellklasse, die einen Spieler repräsentiert.
 * @see RulesView Die Ansichtsklasse zur Anzeige der Spielregeln.
 */
public class StartController {
	private StartView startView;
	private static boolean isDebugOn = false;
	
	/**
	 * \brief Konstruktor der StartController Klasse
	 * 
	 * Initialisiert den StartController und verknüpft die Aktionen der Schaltflächen 
     * im Startfenster mit den entsprechenden Methoden.
   	 * @param startView Das StartView Objekt, was gesteuert wird
	 */
	public StartController(StartView startView) {
		this.startView = startView;
		setDebugMode(false);
        initialize();	
    }
		
	
	/**
	 * \brief Initialisiert die Steuerung
	 * 
	 * Verbindet die Schaltflächen mit den entsprechenden Aktionen.
	 */
	public void initialize() {
		startView.getButton("playButton").addActionListener(e -> startGame());
		startView.getButton("debugButton").addActionListener(e -> DebugMode());
		startView.getButton("rulesButton").addActionListener(e -> showRules());
		startView.getButton("exitButton").addActionListener(e -> System.exit(0));
	}
	
		
	/**
	 * \brief Started das Spiel
	 * 
	 * Erstellt zwei Spieler und öffnet die Schiffplatzierungsansicht.
	 */
	private void startGame() {
		Player player1 = new Player("Player 1");
        Player player2 = new Player("Player 2");
        new ShipPlacementController(new ShipPlacementView(player1.getName()), player1, player2);
		startView.getWindow().dispose();
	}
		
	
	/**
	 * \brief Schaltet den Debug-Modus um
	 * 
     * Aktiviert oder deaktiviert den Debug-Modus und aktualisiert den Text der Debug-Schaltfläche.
  	 */
	private void DebugMode() {
		isDebugOn = !isDebugOn;
		startView.toggleDebugButton(isDebugOn ? "Debug On" : "Debug Off");
	}
		
	
	/**
	 * Zeigt die Spielregeln an
	 * 
	 * Öffnet ein neues Fenster mit den Spielregeln angezeigt.
	 */
	private void showRules() {
		new RulesView();
	}
		

	 /**
     * \brief Überprüft, ob der Debug-Modus aktiviert ist
     * 
     * @return True, wenn der Debug-Modus aktiviert ist, sonst False
     */
    public static boolean isDebugOn() {
        return isDebugOn;
    }
	
	 /**
     * \brief Setzt den Debug-Modus
     * 
     * Aktiviert oder deaktiviert den Debug-Modus basierend auf dem übergebenen Parameter.
     * @param isEnabled True, um den Debug-Modus zu aktivieren, sonst False
     */
	public static void setDebugMode(boolean isEnabled) {
		isDebugOn = isEnabled;
    }
}