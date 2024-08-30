package aopprojecttest.view;

import javax.swing.*;

import aopprojecttest.controller.StartController;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ShipPlacementView {
    private JFrame window;
	private JButton[][] gridButtons = new JButton[10][10];
    private JButton rotateButton;
    private JButton undoButton;
    private JButton confirmButton;
    private JLabel shipDescriptionLabel;
    
    public ShipPlacementView(String name) {
    	window = new JFrame();
    	window.setTitle(name + ": Place Your Ships");
    	window.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
    	window.setSize(500, 600);
    	window.setResizable(false);
    	window.setLocationRelativeTo(null);
    	window.getContentPane().setBackground(new Color(255, 204, 229));
    	window.setLayout(new BorderLayout());
        
    	window.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
            	window.dispose();
            	StartView startView = new StartView();
                new StartController(startView);     // closing window returns user to start window
            }
        });
    	
    	// ship name label
    	JPanel descriptionPanel = new JPanel();
        descriptionPanel.setBackground(new Color(255, 204, 229));
        shipDescriptionLabel = new JLabel();
        shipDescriptionLabel.setFont(new Font("Monospaced", Font.BOLD, 15));
        shipDescriptionLabel.setForeground(new Color(255, 51, 153));
        descriptionPanel.add(shipDescriptionLabel);
        window.add(descriptionPanel, BorderLayout.NORTH);

        
     // grid and labels panel
        JPanel gridPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gridPanel.setBackground(new Color(255, 204, 229));

        // creates row and column labels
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

        // buttons for grid
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
            	gridButtons[i][j] = new JButton();
            	gridButtons[i][j].setPreferredSize(new Dimension(40, 40));
            	gridButtons[i][j].setBorder(BorderFactory.createLineBorder(new Color(255, 102, 178), 1));
            	gridButtons[i][j].setBackground(Color.WHITE);

                gbc.gridx = j + 1;
                gbc.gridy = i + 1;
                gridPanel.add(gridButtons[i][j], gbc);
            }   
        }
                
         rotateButton = createButton("Rotate");
         undoButton = createButton("Undo");
         confirmButton = createButton("Confirm");
         confirmButton.setVisible(false);
          
         JPanel controlPanel = new JPanel();
         controlPanel.add(rotateButton);
         controlPanel.add(undoButton);
         controlPanel.add(confirmButton);
         controlPanel.setBackground(new Color(255, 204, 229));

         window. add(gridPanel, BorderLayout.CENTER);
         window.add(controlPanel, BorderLayout.SOUTH);
         
         window.setVisible(true);
         
            }
                
         private JButton createButton(String text) {
				JButton button = new JButton(text);
				button.setFont(new Font("Monospaced", Font.BOLD, 15));
		        button.setBackground(new Color(255, 153, 204));
		        button.setForeground(new Color(255, 51, 153));
		        return button;
         }
         
         public JButton[][] getGridButtons() {
             return gridButtons;
         }

         public JButton getRotateButton() {
             return rotateButton;
         }

         public JButton getUndoButton() {
             return undoButton;
         }

         public JButton getConfirmButton() {
             return confirmButton;
         }

         public JFrame getWindow() {
             return window;
         }
         
         public void showConfirmButton() {
             confirmButton.setVisible(true);
         }

         public void disposeWindow() {
             window.dispose();
         }
         
         public void setShipName(String shipName) {
        	    shipDescriptionLabel.setText(shipName);
        	}
     }

