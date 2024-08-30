package aopprojecttest.view;

import java.awt.*;
import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;

/**
 * \brief Darstellung der Spielregelnansicht
 *
 * Die Klasse erstellt die grafische Benutzeroberfläche zur Anzeige der Spielregeln.
 * 
 * @see StartView Die Startansichtsklasse, von der aus diese Ansicht aufgerufen werden kann.
 */
public class RulesView {

	/**
     * \brief Konstruktor der RulesView Klasse
     *
     * Initialisiert das Fenster und die zugehörigen GUI-Komponenten.
     * Die Regeln werden in einem Textbereich mit Scrolleiste angezeigt.
     * 
     * @see https://stackoverflow.com/questions/55454479/how-to-change-the-color-of-scrollbar-in-jscrollpane 
     * 		Für die Anpassung der Scrollleistenfarbe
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

	    String rulesText = "The game can be played against a computer generated opponent or by two players playing on one screen.\n\n\n"

		+ "Placement Rules:\n\n"
	    + "- Before the game, each player must place 10 ships on a grid.\n"
	    + "   - 1 Battleship (5 cells)\n"
	    + "   - 2 Cruisers (4 cells each)\n"
	    + "   - 3 Destroyers (3 cells each)\n"
	    + "   - 4 Submarines (2 cells each)\n\n"
	    + "- Ships will be placed automatically in decreasing size order.\n\n"
	    + "- Players can use the ROTATE-Button to place ships horizontally or vertically, not diagonally.\n\n"
	    + "- Ships cannot overlap or be adjacent to each other.\n\n"
	    + "- Players can undo their last placement using the UNDO-button.\n\n"
	    + "- Once all 10 ships have been placed, players must confirm their placement using the CONFIRM-button.\n\n\n"
	    
	    + "Game Rules:\n\n"
	    + "- The game is played on two grids: one for each player.\n\n"
	    + "- A coin toss will randomly decide which player starts.\n\n"
	    + "- Players take turns guessing the location of their opponent's ships by selecting grid coordinates.\n\n"
	    + "- A hit is marked with an 'X', and a miss with water.\n\n"
	    + "- Players are also able to mark coordinates and view their placement grid when it is their turn.\n\n"
	    + "- The game ends when one player sinks all of their opponent's ships.\n\n"
	    + "- The player to sink all of their opponent's ships first wins the game.";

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
