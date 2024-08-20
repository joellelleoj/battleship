package aopprojecttest.view;

import javax.swing.*;
import java.awt.*;

public class BoardView {
    private JButton[][] playerOneButtons = new JButton[10][10];
    private JButton[][] playerTwoButtons = new JButton[10][10];
    private JLabel turnIndicatorLabel;
    private JLabel actionDescriptionLabel;
    private JFrame window;
    
    private JButton markButton;
    private JButton undoMarkButton;
    private JButton cancelMarkButton;
    private JButton viewPlacementButton;  
	
    public BoardView(String playerOneName, String playerTwoName) {
    	window = new JFrame();
    	window.setTitle("Battleship");
    	window.setSize(1000, 600);
    	window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    	window.setResizable(false);
    	window.getContentPane().setBackground(new Color(255, 204, 229));
    	window.setLocationRelativeTo(null);
        
    	 JPanel northPanel = new JPanel();
    	 northPanel.setLayout(new BoxLayout(northPanel, BoxLayout.Y_AXIS)); // Vertical BoxLayout
    	 northPanel.setBackground(new Color(255, 204, 229));
    	    northPanel.setAlignmentX(Component.CENTER_ALIGNMENT); // Center the panel horizontally
    	    
    	 	turnIndicatorLabel = new JLabel("", SwingConstants.CENTER);
    	    turnIndicatorLabel.setFont(new Font("Monospaced", Font.BOLD, 28));
    	    turnIndicatorLabel.setForeground(new Color(255, 102, 178));
    	    turnIndicatorLabel.setAlignmentX(Component.CENTER_ALIGNMENT); // Center the label horizontally
    	    northPanel.add(turnIndicatorLabel);
        
    	    actionDescriptionLabel = new JLabel("", SwingConstants.CENTER);
    	    actionDescriptionLabel.setFont(new Font("Monospaced", Font.BOLD, 18));
    	    actionDescriptionLabel.setForeground(new Color(0, 102, 255));
    	    actionDescriptionLabel.setAlignmentX(Component.CENTER_ALIGNMENT); // Center the label horizontally
    	    northPanel.add(actionDescriptionLabel);
    	    
    	    JPanel northContainer = new JPanel(new FlowLayout(FlowLayout.CENTER));
    	    northContainer.setBackground(new Color(255, 204, 229)); // Match background color
    	    northContainer.add(northPanel);

    	    // Add the panel to the NORTH region
    	    window.add(northContainer, BorderLayout.NORTH);
    	    
        JPanel controlPanel = new JPanel();
        controlPanel.setBackground(new Color(255, 204, 229));
        
        markButton = new JButton("Mark");
        undoMarkButton = new JButton("Undo Mark");
        cancelMarkButton = new JButton("Cancel Mark");
        viewPlacementButton = new JButton("View Placement");
        
        controlPanel.add(markButton);
        controlPanel.add(undoMarkButton);
        controlPanel.add(cancelMarkButton);
        controlPanel.add(viewPlacementButton);
        
        window.add(controlPanel, BorderLayout.SOUTH);

        
        JPanel boardPanel = new JPanel(new GridLayout(1, 2));
        JPanel playerOnePanel = createGridPanel(playerOneButtons, "Player 1");
        JPanel playerTwoPanel = createGridPanel(playerTwoButtons, "Player 2");

        boardPanel.add(playerOnePanel);
        boardPanel.add(playerTwoPanel);
        window.add(boardPanel, BorderLayout.CENTER);

        window.setVisible(true);
        
	}
	
    private JPanel createGridPanel(JButton[][] gridButtons, String playerName) {    	
    	JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(255, 204, 229));

        JLabel titleLabel = new JLabel(playerName, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Monospaced", Font.BOLD, 28));
        titleLabel.setForeground(new Color(255, 102, 178));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        JPanel gridPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gridPanel.setBackground(new Color(255, 204, 229));		
		
        String[] rowLabels = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J"};
        for (int a = 0; a < 10; a++) {
            JLabel rowLabel = new JLabel(rowLabels[a], SwingConstants.CENTER);
            rowLabel.setFont(new Font("Monospaced", Font.BOLD, 15));
            gbc.gridx = a + 1;
            gbc.gridy = 0;
            gridPanel.add(rowLabel, gbc);
        }

        for (int b = 0; b < 10; b++) {
            JLabel colLabel = new JLabel(Integer.toString(b + 1), SwingConstants.CENTER);
            colLabel.setFont(new Font("Monospaced", Font.BOLD, 15));
            gbc.gridx = 0;
            gbc.gridy = b + 1;
            gridPanel.add(colLabel, gbc);
        }
        
        
		for (int i = 0; i < 10; i++) {
			for (int j = 0; j < 10; j++) {
				gridButtons[i][j] = new JButton();
				gridButtons[i][j].setBackground(Color.WHITE);
				gridButtons[i][j].setPreferredSize(new Dimension(40, 40));
				gridButtons[i][j].setBorder(BorderFactory.createLineBorder(new Color(255, 102, 178), 1));
				
                gbc.gridx = j + 1;
                gbc.gridy = i + 1;
                gridPanel.add(gridButtons[i][j], gbc);
			}
		}
		panel.add(gridPanel, BorderLayout.CENTER);
        return panel;
    }
    

    public JButton[][] getPlayerOneButtons() {
        return playerOneButtons;
    }

    public JButton[][] getPlayerTwoButtons() {
        return playerTwoButtons;
    }

    public void setTurnIndicator(String text) {
        turnIndicatorLabel.setText(text);
    }
    
    public JButton getMarkButton() {
        return markButton;
    }

    public JButton getUndoMarkButton() {
        return undoMarkButton;
    }

    public JButton getCancelMarkButton() {
        return cancelMarkButton;
    }
    
    public JButton getViewPlacementButton() {
    	return viewPlacementButton;
    }

    public void enablePlayerOneGrid(boolean enabled) {
        setGridEnabled(playerOneButtons, enabled);
    }

    public void enablePlayerTwoGrid(boolean enabled) {
        setGridEnabled(playerTwoButtons, enabled);
    }

    private void setGridEnabled(JButton[][] buttons, boolean enabled) {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                buttons[i][j].setEnabled(enabled);
            }
        }
    }
    
    public void setActionDescription(String text) {
        actionDescriptionLabel.setText(text);
    }

    public void disposeWindow() {
        window.dispose();
    }
}