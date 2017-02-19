package it.unibo.coinquify.calendar.view;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;

import org.jdesktop.swingx.JXDatePicker;

import it.unibo.coinquify.calendar.controller.CalendarControllerImpl;
import it.unibo.coinquify.home.PaneGUI;

import java.awt.Color;
import java.awt.GridLayout;

/**
 * GUI of Calendar.
 */
public class CalendarGUI implements PaneGUI {
    private static final int FIELDS = 7;
    private final JPanel panel;
    private final CalendarControllerImpl controller;

    /**
     * Construct a new calendar GUI.
     */
    public CalendarGUI() {
        this.controller = new CalendarControllerImpl();
        this.panel = new JPanel();
        panel.setLayout(new GridLayout(4, 0, 0, 0));
        final JXDatePicker picker = new JXDatePicker();
        picker.getEditor().setText("\n");
        picker.setDate(Calendar.getInstance().getTime());
        picker.setFormats(new SimpleDateFormat("dd.MM.yyyy"));
        this.panel.add(picker);
        final JButton addEvent = new JButton("Aggiungi un nuovo evento");
        addEvent.addActionListener(e -> {
            // display a frame for add event
            displayAddEventFrame(picker.getDate());
        });
        this.panel.add(addEvent);
        final JButton viewTodayEvent = new JButton("Visualizza gli eventi di questo giorno");
        this.panel.add(viewTodayEvent);
        final JButton viewAllEvent = new JButton("Visualizza tutti gli eventi");
        this.panel.add(viewAllEvent);

    }

    private JFrame displayAddEventFrame(final Date date) {
        final JFrame addEvent = new JFrame();
        final JPanel panelEvent = new JPanel();
        panelEvent.setLayout(new GridLayout(FIELDS, 2, 0, 0));
        addEvent.getContentPane().add(panelEvent);
        final JLabel dateLb = new JLabel("Data " + DateFormat.getDateInstance(DateFormat.LONG).format(date));
        dateLb.setBorder(new LineBorder(Color.RED));
        panelEvent.add(dateLb);
        final JButton addBtn = new JButton("Aggiungi evento");
        panelEvent.add(addBtn);

        final JLabel titleLb = new JLabel("Titolo");
        final JTextField titleF = new JTextField(5);
        panelEvent.add(titleLb);
        panelEvent.add(titleF);

        final JLabel descritpionLb = new JLabel("Descrizione");
        final JTextField descritpionF = new JTextField(5);
        panelEvent.add(descritpionLb);
        panelEvent.add(descritpionF);

        final JLabel startTimeLb = new JLabel("Orario d'inizio");
        // TODO
        final JTextField startTimeF = new JTextField("Ore:Minuti");
        panelEvent.add(startTimeLb);
        panelEvent.add(startTimeF);

        final JLabel endTimeLb = new JLabel("Orario di fine");
        // TODO
        final JTextField endTimeF = new JTextField("Ore:Minuti");
        panelEvent.add(endTimeLb);
        panelEvent.add(endTimeF);

        final JLabel locationLb = new JLabel("Luogo");
        final JTextField locationF = new JTextField(5);
        panelEvent.add(locationLb);
        panelEvent.add(locationF);

        final JLabel ownerLb = new JLabel("Coinquilino");
        // TODO list of all room mates
        final JComboBox ownerCb = new JComboBox<>();
        panelEvent.add(ownerLb);
        panelEvent.add(ownerCb);

        addBtn.addActionListener(e -> {
            //TODO change owner
            this.controller.addEvent(date, titleF.getText(), descritpionF.getText(), locationF.getText(),
                    startTimeF.getText(), endTimeF.getText(), null);
        });
        // TODO cancel btn or change jframe with just one btn
        addEvent.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        addEvent.setVisible(true);
        addEvent.pack();
        return addEvent;
    }

    @Override
    public JPanel getPanel() {
        // TODO no a copy?
        return this.panel;
    }

}
