package aopprojecttest.view;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class RulesView {

	public RulesView() {
		
		// creates general Window
		JFrame window = new JFrame();
		window.setResizable(true);
		window.setTitle("Game Rules");
		window.setSize(600, 400);
		window.getContentPane().setBackground(new Color(255, 204, 229));
		window.setLocationRelativeTo(null);
			
		// creates text area
		JTextArea rulesTextArea = new JTextArea();
	        rulesTextArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
	        rulesTextArea.setBackground(new Color(255, 204, 229)); 
	        rulesTextArea.setForeground(Color.BLACK);
	        rulesTextArea.setLineWrap(true);
	        rulesTextArea.setWrapStyleWord(true);
	        rulesTextArea.setEditable(false); 

	        // text in text area (gotta rewrite)
	        String rulesText = "Game Rules:\n\n"
			+ "- The game can be played against a computer generated opponent or by two players playing on one screen.\n\n"
	                + "- The game is played on two grids: one for each player.\n\n"
	                + "- Each player places 10 ships of varying sizes on their grid.\n\n"
	                + "   - 1 Battleship (5 cells)\n"
	                + "   - 2 Cruisers (4 cells each)\n"
	                + "   - 3 Destroyers (3 cells each)\n"
	                + "   - 4 Submarines (2 cells each)\n\n"
	                + "- Ships will be placed in decreasing size order.\n\n"
	                + "- Ships must be placed horizontally or vertically, not diagonally.\n\n"
	                + "- Ships cannot overlap or be adjacent to each other.\n\n"
	                + "- Players take turns guessing the location of their opponent's ships by selecting grid coordinates.\n\n"
	                + "- A hit is marked with red, and a miss with water.\n\n"
	                + "- The game ends when one player sinks all of their opponent's ships.\n\n"
	                + "- The player to sink all of their opponent's ships first wins the game.\n\n"
					+"- Debug button toggles the debug mode(press once for debug on, twice for debug off).\n\n"
					+"- During the debug mode the extra window with extra game features will pop up.\n\n"
					+"- During the debug mode the automatic turn switching and winning is disabled.\n\n"
					+"- A single player will continue guessing until the <Switch player> button is pressed.\n\n"
					+"- The game will continue until the <Win> button is pressed.\n\n"
					+"- Player that is currently taking a turn is announced winner.\n\n"
					+"- <Remove Fog> reveals position of everything on the grid (irreversible).\n\n"
	                + "Good luck and have fun!";

	        rulesTextArea.setText(rulesText);
	        window.add(rulesTextArea);

	        // creates scroll bar and scroll pane
	        JScrollPane scrollPane = new JScrollPane(rulesTextArea);
	        JScrollBar scrollBar = scrollPane.getVerticalScrollBar();
	        scrollBar.setUI(new javax.swing.plaf.basic.BasicScrollBarUI() {
	            protected void configureScrollBarColors() {
	                this.thumbColor = new Color(255, 102, 178); 
	                this.trackColor = new Color(255, 153, 204); 
	            }
	        });        
	        window.add(scrollPane);

	        window.setVisible(true);
	    }

	}
