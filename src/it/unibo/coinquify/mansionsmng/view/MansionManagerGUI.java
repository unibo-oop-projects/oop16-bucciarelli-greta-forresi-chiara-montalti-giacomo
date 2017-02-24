package it.unibo.coinquify.mansionsmng.view;

import java.awt.GridLayout;
import java.time.DayOfWeek;

import javax.swing.JPanel;

import it.unibo.coinquify.home.PaneGUI;
import javax.swing.JLabel;

/**
 * GUI of mansion manager.
 */
public class MansionManagerGUI implements PaneGUI {
    private final JPanel panel;

    /**
     * Construct a new mansion manager GUI.
     */
    public MansionManagerGUI() {
        this.panel = new JPanel();
        panel.setLayout(new GridLayout(0, DayOfWeek.values().length, 0, 0));

        for (final DayOfWeek d : DayOfWeek.values()) {
            panel.add(new JLabel(d.name()));
        }

        // TODO poi per ogni coinquilino riempio le righe
    }

    @Override
    public JPanel getPanel() {
        return this.panel;
    }

}
