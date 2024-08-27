package battleship.view;

import javax.swing.*;
import java.awt.*;
import battleship.Main;


/**
 * \brief Klasse für wiederverwendbare GUI-Elemente
 *
 * Diese Klasse enthält statische Methoden zum Erstellen und Konfigurieren 
 * von wiederverwendbaren GUI-Elementen, wie Schaltflächen, Gitterpanels 
 * und das Laden von Bildressourcen, die in verschiedenen Teilen der Anwendung verwendet werden.
 */
public class GuiManager {
	
	/**
     * \brief Erstellt eine Schaltfläche
     *
     * Erstellt einen JButton mit einem einheitlichen Design.
     *
     * @param text Der Text, der auf der Schaltfläche angezeigt wird.
     * @param fontSize Die Schriftgröße des Schaltflächentextes
     * @return Die erstellte Schaltfläche.
     */
    public static JButton createButton(String text, int fontSize) {
        JButton button = new JButton(text);
        button.setFont(new Font("Monospaced", Font.BOLD, fontSize));
        button.setBackground(new Color(255, 153, 204));
        button.setForeground(new Color(255, 51, 153));
        return button;
    }
	
	 /**
     * \brief Erstellt ein Gitterpanel
     *
     * Erstellt ein 10x10 Gitterpanel mit Beschriftungen für die Reihen und Spalten 
     * sowie Schaltflächen, die als Spielfeldzellen dienen.
     *
     * @param buttons Das Gitter der Schaltflächen, das dem Panel hinzugefügt wird.
     * @param rows Die Anzahl der Zeilen des Gitters.
     * @param cols Die Anzahl der Spalten des Gitters.
     * @return Das erstellte Panel mit dem Schaltflächengitter.
     */
    public static JPanel createGridPanel(JButton[][] buttons, int rows, int cols) {
        JPanel gridPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gridPanel.setBackground(new Color(255, 204, 229));		
		
        String[] rowLabels = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J"};
        for (int a = 0; a < rows; a++) {
            JLabel rowLabel = new JLabel(rowLabels[a], SwingConstants.CENTER);
            rowLabel.setFont(new Font("Monospaced", Font.BOLD, 15));
            gbc.gridx = a + 1;
            gbc.gridy = 0;
            gridPanel.add(rowLabel, gbc);
        }

        for (int b = 0; b < cols; b++) {
            JLabel colLabel = new JLabel(Integer.toString(b + 1), SwingConstants.CENTER);
            colLabel.setFont(new Font("Monospaced", Font.BOLD, 15));
            gbc.gridx = 0;
            gbc.gridy = b + 1;
            gridPanel.add(colLabel, gbc);
        }
        
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				buttons[i][j] = new JButton();
				buttons[i][j].setBackground(Color.WHITE);
				buttons[i][j].setPreferredSize(new Dimension(40, 40));
				buttons[i][j].setBorder(BorderFactory.createLineBorder(new Color(255,51,153), 1));
                gbc.gridx = j + 1;
                gbc.gridy = i + 1;
                gridPanel.add(buttons[i][j], gbc);
			}
		}
		return gridPanel;
    }   
    
    /**
     * \brief Konfiguriert die UIManager-Eigenschaften für JOptionPane-Dialoge.
     *
     * Setzt die Schriftart, Farben und das Layout für JOptionPane-Nachrichten und -Schaltflächen.
     */
    public static void optionPane() {
    	UIManager.put("OptionPane.messageFont", new Font("Monospaced", Font.BOLD, 15));
        UIManager.put("OptionPane.messageForeground", new Color(255, 51, 153));
        UIManager.put("Panel.background", null);
        UIManager.put("OptionPane.background", null);

        UIManager.put("Button.font", new Font("Monospaced", Font.BOLD, 15));
        UIManager.put("Button.foreground", new Color(204, 51, 153));
        UIManager.put("Button.background", new Color(204, 153, 204)); 
    }
    
    /**
     * \brief Erstellt ein Image-Icon
     *
     * Lädt ein Bild, skaliert es und gibt ein ImageIcon mit der angegebenen Größe zurück.
     *
     * @param width Die Breite des Bildes.
     * @param height Die Höhe des Bildes.
     * @return Das erstellte ImageIcon.
     */
    public static ImageIcon createImageIcon(int width, int height) {
    	ImageIcon icon = new ImageIcon(Main.class.getResource("/battleship/resources/x.png"));
        Image resizedImage = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(resizedImage);
    }

}
