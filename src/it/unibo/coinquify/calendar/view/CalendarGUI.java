package it.unibo.coinquify.calendar.view;

import java.awt.Color;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import javax.swing.JButton;
import javax.swing.JPanel;

import org.jdesktop.swingx.JXDatePicker;

import it.unibo.coinquify.home.PaneGUI;

/**
 * GUI of Calendar.
 */
public class CalendarGUI implements PaneGUI {
    private final JPanel panel;

    /**
     * Construct a new calendar GUI.
     */
    public CalendarGUI() {
        this.panel = new JPanel();
        final JXDatePicker picker = new JXDatePicker();
        picker.setDate(Calendar.getInstance().getTime());
        picker.setFormats(new SimpleDateFormat("dd.MM.yyyy"));
        this.panel.add(picker);
        final JButton addEvent = new JButton("Aggiungi un nuovo evento");
        final JButton viewTodayEvent = new JButton("Visualizza gli eventi di questo giorno");
        final JButton viewAllEvent = new JButton("Visualizza tutti gli eventi");
        this.panel.add(addEvent);
        this.panel.add(viewTodayEvent);
        this.panel.add(viewAllEvent);
        
                
        

    }

    @Override
    public JPanel getPanel() {
        // TODO no a copy?
        return this.panel;
    }

}
