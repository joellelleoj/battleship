package aopprojecttest.view;

import javax.swing.*;
import java.awt.*;


public class DebugModeView{
	private JFrame window;
	  //Buttons for Debug mode
    private JButton switchTurnButton;
    private JButton autoWinButton;
    private JButton removeFogButton;


	public DebugModeView() {
		window = new JFrame();
		window.setResizable(false);
		window.setTitle("Debug options");
		window.setSize(200, 400);
		window.getContentPane().setBackground(new Color(255, 204, 229));
		window.setLocation(1270, 200);
		window.setLayout(new BorderLayout());
		
		JLabel titelLabel = new JLabel("Debug Options");
		titelLabel.setFont(new Font("Monospaced", Font.BOLD, 18));
		titelLabel.setForeground(new Color(255,102,178));
		titelLabel.setHorizontalAlignment(JLabel.CENTER);
		window.add(titelLabel, BorderLayout.NORTH);
		
		JPanel panel = new JPanel();
	    panel.setLayout(null);
		
		switchTurnButton = createButton("Switch Player", 52);
		removeFogButton = createButton("Remove Fog", 165);
	    autoWinButton = createButton("Win Game", 277);
	    
	    
	    
	    panel.add(switchTurnButton);
	    panel.add(removeFogButton);
	    panel.add(autoWinButton);
		
	    window.setVisible(true);
	    
	    window.add(panel);
    	//window.revalidate();
    	window.repaint();
    	
    	
	}
	
	private JButton createButton(String text, int y) {
		JButton button = new JButton(text);
		button.setFont(new Font("Monospaced", Font.BOLD, 15));
		button.setBackground(new Color(255,153,204));
		button.setForeground(new Color(255,51,153));
		//setBorder(BorderFactory.createLineBorder(new Color(255,102,178), 2));
		button.setBounds(20, y, 150, 50);
		return button;
	}
	
	public JButton getswitchTurnButton() {
		return switchTurnButton;
	}
	
	public JButton getremoveFogButton() {
		return removeFogButton;
	}
	
	public JButton getautoWinButton () {
		return autoWinButton;
	}
	
	public void setWindowVisible() {
		window.setVisible(true);
	}
	
	public void disposeWindow() {
        window.dispose();
    }
	
}
