package battleship.view;

import javax.swing.*;
import java.awt.*;

public class GridButtonView {
    private JButton button;

    public GridButtonView() {
        button = new JButton();
        button.setBackground(Color.WHITE);
		button.setPreferredSize(new Dimension(35, 35));
		button.setBorder(BorderFactory.createLineBorder(new Color(255,51,153), 1));
    }

    public JButton getButton() {
        return button;
    }


    public void setButtonState(ButtonState state, ImageIcon icon) {
        switch (state) {
            case HIT:
                button.setIcon(icon);
                button.setBackground(Color.WHITE);
                button.setEnabled(true);
                break;
            case MISS:
                button.setBackground(new Color(24, 168, 216));
                button.setEnabled(true);
                break;
            case SHIP:
                button.setBackground(new Color(255, 153, 204));
                break;
            case MARKED:
                button.setBackground(new Color(0, 255, 128));
                break;
            case WATER:
                button.setBackground(new Color(204, 255, 255));
                break;
            default:
                button.setBackground(Color.WHITE);
                break;
        }
    }

    public void disableButton() {
        button.setEnabled(false);
    }
    public enum ButtonState {
        HIT, MISS, SHIP, MARKED, WATER, DEFAULT
    }
}
