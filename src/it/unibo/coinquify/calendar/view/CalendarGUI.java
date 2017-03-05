package it.unibo.coinquify.calendar.view;

import java.util.Calendar;
import java.util.Optional;
import java.util.List;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import org.jdesktop.swingx.JXDatePicker;
import org.jdesktop.swingx.JXTable;

import it.unibo.coinquify.calendar.controller.CalendarController;
import it.unibo.coinquify.calendar.controller.CalendarControllerImpl;
import it.unibo.coinquify.calendar.model.Event;
import it.unibo.coinquify.calendar.model.EventImpl;
import it.unibo.coinquify.utils.ButtonColumn;
import it.unibo.coinquify.utils.PaneGUI;
import it.unibo.coinquify.utils.TimeImpl;
import lu.tudor.santec.jtimechooser.JTimeChooser;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.DateFormat;

/**
 * GUI of Calendar.
 */
public class CalendarGUI implements PaneGUI {
    private static final int DELETE_POSITION = 8;
    private static final int MODIFY_POSITION = 7;
    private static final int FIELDS = 7;
    private final JPanel panel;
    private CalendarController controller;

    /**
     * Construct a new calendar GUI.
     */
    public CalendarGUI() {
        this.panel = new JPanel();
        try {
            this.controller = new CalendarControllerImpl();
        } catch (ClassNotFoundException | IOException e2) {
            JOptionPane.showMessageDialog(this.panel, "Errore nell'apertura del calendario!");
            return;
        }

        this.panel.setLayout(new GridLayout(3, 2, 0, 0));
        mainDisplay();
    }

    /**
     * main display.
     */
    private void mainDisplay() {
        final JButton addEvent = new JButton("Aggiungi un nuovo evento");
        addEvent.addActionListener(e -> {
            try {
                this.displayAddEventFrame(Optional.empty());
            } catch (ClassNotFoundException | IOException e1) {
                e1.printStackTrace();
            }
        });
        this.panel.add(addEvent);

        final JButton viewAllEvent = new JButton("Visualizza tutti gli eventi");
        viewAllEvent.addActionListener(e -> this.displayEvents(this.controller.getEvents(Optional.empty())));
        this.panel.add(viewAllEvent);

        final JXDatePicker picker = new JXDatePicker();
        picker.getEditor().setText("\n");
        picker.setDate(Calendar.getInstance().getTime());
        this.panel.add(picker);

        final JButton viewTodayEvent = new JButton("Visualizza gli eventi che iniziano questo giorno");
        viewTodayEvent
                .addActionListener(e -> this.displayEvents(this.controller.getEvents(Optional.of(picker.getDate()))));
        this.panel.add(viewTodayEvent);

        final JButton deleteOldEvents = new JButton("Elimina eventi passati");
        deleteOldEvents.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(null,
                    "Sei sicuro di eliminare tutti gli eventi passati?", "Attenzione",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                this.controller.deleteOldEvents();
            }
        });
        this.panel.add(deleteOldEvents);

        final JButton viewCurrentEvents = new JButton("Visualizza eventi in corso");
        viewCurrentEvents.addActionListener(e -> this.displayEvents(this.controller.getCurrentEvents()));
        this.panel.add(viewCurrentEvents);

    }

    private void displayAddEventFrame(final Optional<Event> event)
            throws FileNotFoundException, ClassNotFoundException, IOException {
        final JFrame addEvent = new JFrame();
        final JPanel panelEvent = new JPanel();
        panelEvent.setLayout(new GridLayout(FIELDS + 1, 2, 0, 0));
        addEvent.add(panelEvent);

        final JXDatePicker pickerStartDate = new JXDatePicker();
        pickerStartDate.getEditor().setText("\n");
        pickerStartDate.setDate(Calendar.getInstance().getTime());
        if (event.isPresent()) {
            pickerStartDate.setDate(event.get().getStartDate());
        }
        panelEvent.add(new JLabel("Data d'inizio"));
        panelEvent.add(pickerStartDate);

        final JXDatePicker pickerEndDate = new JXDatePicker();
        pickerEndDate.getEditor().setText("\n");
        pickerEndDate.setDate(Calendar.getInstance().getTime());
        if (event.isPresent()) {
            pickerEndDate.setDate(event.get().getEndDate());
        }
        panelEvent.add(new JLabel("Data di fine"));
        panelEvent.add(pickerEndDate);

        final JTextField titleF = new JTextField(5);
        if (event.isPresent()) {
            titleF.setText(event.get().getTitle());
        }
        panelEvent.add(new JLabel("Titolo"));
        panelEvent.add(titleF);

        final JTextField descritpionF = new JTextField(5);
        if (event.isPresent()) {
            descritpionF.setText(event.get().getDescription());
        }
        panelEvent.add(new JLabel("Descrizione"));
        panelEvent.add(descritpionF);

        final JTimeChooser startTimeC = new JTimeChooser();
        startTimeC.setShowSeconds(false);
        if (event.isPresent()) {
            final Calendar calendar = Calendar.getInstance();
            calendar.set(Calendar.AM_PM, 0);
            calendar.set(Calendar.HOUR, event.get().getStartTime().getHour());
            calendar.set(Calendar.MINUTE, event.get().getStartTime().getMinutes());
            calendar.set(Calendar.SECOND, 0);
            startTimeC.setTime(calendar.getTime());
        }
        panelEvent.add(new JLabel("Orario d'inizio"));
        panelEvent.add(startTimeC);

        final JTimeChooser endTimeC = new JTimeChooser();
        endTimeC.setShowSeconds(false);
        if (event.isPresent()) {
            final Calendar calendar = Calendar.getInstance();
            calendar.set(Calendar.AM_PM, 0);
            calendar.set(Calendar.HOUR, event.get().getEndTime().getHour());
            calendar.set(Calendar.MINUTE, event.get().getEndTime().getMinutes());
            calendar.set(Calendar.SECOND, 0);
            endTimeC.setTime(calendar.getTime());
        }
        panelEvent.add(new JLabel("Orario di fine"));
        panelEvent.add(endTimeC);

        final JTextField locationF = new JTextField(5);
        if (event.isPresent()) {
            locationF.setText(event.get().getLocation());
        }
        panelEvent.add(new JLabel("Luogo"));
        panelEvent.add(locationF);
        final JButton addBtn = new JButton("Salva");
        panelEvent.add(addBtn);
        addBtn.addActionListener(e -> {
            try {
                if (event.isPresent()) {
                    this.controller.update(event.get(),
                            new EventImpl(pickerStartDate.getDate(), pickerEndDate.getDate(),
                                    new TimeImpl(startTimeC.getHours(), startTimeC.getMinutes()),
                                    new TimeImpl(endTimeC.getHours(), endTimeC.getMinutes()), titleF.getText(),
                                    descritpionF.getText(), locationF.getText()));
                } else {
                    this.controller.addEvent(new EventImpl(pickerStartDate.getDate(), pickerEndDate.getDate(),
                            new TimeImpl(startTimeC.getHours(), startTimeC.getMinutes()),
                            new TimeImpl(endTimeC.getHours(), endTimeC.getMinutes()), titleF.getText(),
                            descritpionF.getText(), locationF.getText()));
                }
            } catch (final IllegalArgumentException e1) {
                JOptionPane.showMessageDialog(this.panel, "Errore negli argomenti dell'evento!");
            }
            addEvent.dispose();
        });
        addEvent.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        addEvent.setVisible(true);
        addEvent.pack();
    }

    private void displayEvents(final List<Event> events) {
        if (events.isEmpty()) {
            JOptionPane.showMessageDialog(this.panel, "Errore non ci sono eventi da visualizzare!");
            return;
        }
        final JFrame eventFrame = new JFrame();
        final JPanel eventPanel = new JPanel(new BorderLayout());
        eventFrame.add(eventPanel);
        eventFrame.setTitle("Eventi");
        final String[] col = { "Data inzio", "Ora d'inizio", "Data fine", "Ora di fine", "Titolo", "Luogo",
                "Descrizione", "Modifica", "Elimina" };

        // The 0 argument is number rows.
        final DefaultTableModel tableModel = new DefaultTableModel(col, 0) {
            /**
             * 
             */
            private static final long serialVersionUID = 6746809753206485189L;

            @Override
            public boolean isCellEditable(final int row, final int column) {
                return column == MODIFY_POSITION || column == DELETE_POSITION;
            }
        };

        // final JTable table = new JTable(tableModel);
        final JXTable table = new JXTable(tableModel);

        for (final Event event : events) {
            final Object[] objs = { DateFormat.getDateInstance(DateFormat.SHORT).format(event.getStartDate()),
                    event.getStartTime().toString(),
                    DateFormat.getDateInstance(DateFormat.SHORT).format(event.getEndDate()),
                    event.getEndTime().toString(), event.getTitle(), event.getLocation(), event.getDescription(),
                    "modifica", "elimina" };

            final Action modify = new AbstractAction() {
                /**
                 * 
                 */
                private static final long serialVersionUID = 1L;

                public void actionPerformed(final ActionEvent e) {
                    try {
                        int modelRow = Integer.valueOf(e.getActionCommand());
                        displayAddEventFrame(Optional.of(events.get(modelRow)));
                    } catch (ClassNotFoundException | IOException e1) {
                        e1.printStackTrace();
                    }
                    // or i can REFRESH TABLE AFTER MODIFY
                    eventFrame.dispose();
                }
            };

            final ButtonColumn buttonColumnModify = new ButtonColumn(table, modify, MODIFY_POSITION);
            buttonColumnModify.setMnemonic(KeyEvent.VK_D);

            final Action delete = new AbstractAction() {

                /**
                 * 
                 */
                private static final long serialVersionUID = 1L;

                public void actionPerformed(final ActionEvent e) {
                    if (JOptionPane.showConfirmDialog(null,
                            "Sei sicuro di eliminare questo evento?", "Attenzione",
                            JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                        JTable table = (JTable) e.getSource();
                        int modelRow = Integer.valueOf(e.getActionCommand());
                        ((DefaultTableModel) table.getModel()).removeRow(modelRow);
                        controller.remove(events.get(modelRow));
                    }
                }
            };

            final ButtonColumn buttonColumnDelete = new ButtonColumn(table, delete, DELETE_POSITION);
            buttonColumnDelete.setMnemonic(KeyEvent.VK_D);
            tableModel.addRow(objs);
        }
        table.packAll();
        eventPanel.add(table, BorderLayout.CENTER);
        // for columns name view
        eventPanel.add(table.getTableHeader(), BorderLayout.NORTH);
        eventFrame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        eventFrame.setVisible(true);
        eventFrame.pack();
    }

    @Override
    public JPanel getPanel() {
        return this.panel;
    }

    /**
     * 
     * @throws IOException
     *             if there're problems with files
     */
    public void saveAll() throws IOException {
        this.controller.saveAll();
    }
}