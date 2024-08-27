package battleship.view;

import java.awt.*;
import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;

/**
 * \brief Darstellung des Regel-Fensters
 *
 * Erzeugt die grafische Benutzeroberfläche zur Anzeige der Spielregeln.
 * Die Regeln werden in einem Textbereich (JTextArea) angezeigt, der innerhalb eines ScrollPane liegt,
 * um das Scrollen durch die Regeln zu ermöglichen.
 * @see StartView Die Startansichtsklasse, von der aus diese Ansicht aufgerufen werden kann.
 */
public class RulesView {

	/**
     * \brief Konstruktor der RulesView Klasse
     *
     * Initialisiert das Fenster und andere GUI-Komponenten.
     * Setzt das Layout und Design der Komponenten.
     * Die Regeln werden in einem TextArea mit Scrolleiste angezeigt.
     */
	public RulesView() {
		
		JFrame window = new JFrame("Battelship Rules");
		window.setSize(800, 600);
		window.getContentPane().setBackground(new Color(255, 204, 229));
		window.setResizable(true);
		window.setLocationRelativeTo(null);
			
		JTextArea rulesTextArea = new JTextArea();
	    rulesTextArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
	    rulesTextArea.setBackground(new Color(255, 204, 229)); 
	    rulesTextArea.setForeground(Color.BLACK);
	    rulesTextArea.setLineWrap(true);
	    rulesTextArea.setEditable(false); 

	    String rulesText = "The game is designed to be played on one screen.\n\n\n"

		+ "Placement Rules:\n\n"
	    + "- Before the game, each player must place 10 ships on a grid.\n"
	    + "   - 1 Battleship (5 cells)\n"
	    + "   - 2 Cruisers (4 cells each)\n"
	    + "   - 3 Destroyers (3 cells each)\n"
	    + "   - 4 Submarines (2 cells each)\n\n"
	    + "- Ships will be placed automatically in decreasing size order.\n\n"
	    + "- Players can use the <Rotate> button to place ships horizontally or vertically, not diagonally.\n\n"
	    + "- Ships cannot overlap or be adjacent to each other.\n\n"
	    + "- Players can undo their last placement using the <Undo> button.\n\n"
	    + "- Once all 10 ships have been placed, players must confirm their placement using the <Confirm> button.\n\n\n"
	    
	    + "Game Rules:\n\n"
	    + "- The game is played on two grids: one for each player.\n\n"
	    + "- A coin toss will randomly decide which player starts.\n\n"
	    + "- Players take turns guessing the location of their opponent's ships by selecting grid coordinates.\n\n"
	    + "- A hit is marked with an 'X', and a miss with water.\n\n"
	    + "- Players are also able to mark coordinates and view their placement grid when it is their turn.\n\n"
	    + "- The game ends when one player sinks all of their opponent's ships.\n\n"
	    + "- The player to sink all of their opponent's ships first wins the game.\n\n\n"
	   
	    + "Debug Mode:\n\n"
	    + "- The <Debug> button toggles the debug mode.\n\n"
	    + "- During the debug mode, an extra window with extra game features will pop up.\n\n"
		+ "- Automatic turn switching and winning are disabled.\n\n"
	    + "- A player can continuesly make guesses. Only pressing the <Switch Player> button changes the player's turn.\n\n"
	    + "- The <Remove Fog> button reveals the hidden ship placements, ignoring the marks made.\n\n"
	    + "- The <Add Fog> button hides the undiscovered ship placements.\n\n"
		+ "- The game will continue until the <Win> button is pressed.\n\n"
		+ "- The player that is currently taking a turn is announced as the winner.\n\n\n";	

	    rulesTextArea.setText(rulesText);
	    window.add(rulesTextArea);

	    JScrollPane scrollPane = new JScrollPane(rulesTextArea);
	    JScrollBar scrollBar = scrollPane.getVerticalScrollBar();
	    scrollBar.setUI(new BasicScrollBarUI() {
            protected void configureScrollBarColors() {
            	this.thumbColor = new Color(255, 102, 178); 
	            this.trackColor = new Color(255, 153, 204); 
	            }
	        });        
	    window.add(scrollPane);

	    window.setVisible(true);
	    
	    }

	}
