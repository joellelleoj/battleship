package battleship.view;

import javax.swing.*;


/**
 * \brief Schnittstelle für die View-Klassen
 *
 * Definiert die grundlegenden Methoden, die die 
 * View-Klassen im MVC-Pattern implementieren müssen.
 */
public interface ViewIF {
	
	 /**
     * \brief Gibt das Hauptfenster der Ansicht zurück.
     * 
     * @return Das JFrame, das das Hauptfenster repräsentiert.
     */
    JFrame getWindow();
    
    
	/**
     * \brief Gibt einen JButton basierend auf dem übergebenen Text zurück.
     * 
     * @param text Der Text, der verwendet wird, um den Button zu identifizieren.
     * @return Der entsprechende JButton oder null, wenn keiner gefunden wurde.
     */
    JButton getButton(String text);
    
}
