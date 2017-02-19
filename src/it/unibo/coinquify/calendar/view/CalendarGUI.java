package it.unibo.coinquify.calendar.view;

import javax.swing.JPanel;

import it.unibo.coinquify.home.PaneGUI;


/**
 * GUI of Calendar.
 */
public class CalendarGUI implements PaneGUI {
    private final  JPanel panel;
    /**
     * Construct a new calendar GUI.
     */
    public CalendarGUI() {
        this.panel = new JPanel();
        
    }

    @Override
    public JPanel getPanel() {
        //TODO no a copy?
        return this.panel;
    }
    
}
