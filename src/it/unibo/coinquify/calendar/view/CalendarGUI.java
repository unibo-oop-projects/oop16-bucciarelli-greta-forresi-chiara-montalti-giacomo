package it.unibo.coinquify.calendar.view;

import java.text.DateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Optional;
import java.util.Set;
import java.util.List;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

import org.jdesktop.swingx.JXDatePicker;
import org.jdesktop.swingx.JXTable;

import it.unibo.coinquify.calendar.controller.CalendarController;
import it.unibo.coinquify.calendar.controller.CalendarControllerImpl;
import it.unibo.coinquify.calendar.model.Event;
import it.unibo.coinquify.calendar.model.EventImpl;
import it.unibo.coinquify.roommates.model.Person;
import it.unibo.coinquify.roommates.model.RoomMate;
import it.unibo.coinquify.utils.ButtonColumn;
import it.unibo.coinquify.utils.PaneGUI;
import it.unibo.coinquify.utils.TimeImpl;
import lu.tudor.santec.jtimechooser.JTimeChooser;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * GUI of Calendar.
 */
public class CalendarGUI implements PaneGUI {
    private static final int DELETE_POSITION = 8;
    private static final int MODIFY_POSITION = 7;
    private static final int FIELDS = 7;
    private final JPanel panel;
    private CalendarController controller;
    private final Set<RoomMate> roomMates;

    /**
     * Construct a new calendar GUI.
     * 
     * @param roomMates
     *            of home
     */
    public CalendarGUI(final Set<RoomMate> roomMates) {
        this.roomMates = roomMates;
        this.panel = new JPanel();
        try {
            this.controller = new CalendarControllerImpl();
        } catch (ClassNotFoundException | IOException e2) {
            JOptionPane.showMessageDialog(this.panel, "Errore nell'apertura del calendario!");
            return;
        }

        this.panel.setLayout(new GridLayout(4, 0, 0, 0));
        mainDisplay();
    }

    /**
     * main display.
     */
    private void mainDisplay() {
        final JXDatePicker picker = new JXDatePicker();
        picker.getEditor().setText("\n");
        picker.setDate(Calendar.getInstance().getTime());
        // picker.setFormats(new SimpleDateFormat("dd.MM.yyyy"));
        this.panel.add(picker);
        final JButton addEvent = new JButton("Aggiungi un nuovo evento");
        addEvent.addActionListener(e -> {
            try {
                this.displayAddEventFrame(picker.getDate(), Optional.empty());
            } catch (ClassNotFoundException | IOException e1) {
                e1.printStackTrace();
            }
        });
        this.panel.add(addEvent);
        final JButton viewTodayEvent = new JButton("Visualizza gli eventi di questo giorno");
        viewTodayEvent.addActionListener(e -> this.displayEvents(Optional.of(picker.getDate())));
        this.panel.add(viewTodayEvent);
        final JButton viewAllEvent = new JButton("Visualizza tutti gli eventi");
        viewAllEvent.addActionListener(e -> this.displayEvents(Optional.empty()));
        this.panel.add(viewAllEvent);
    }

    private void displayAddEventFrame(final Date date, final Optional<Event> event)
            throws FileNotFoundException, ClassNotFoundException, IOException {
        final JFrame addEvent = new JFrame();
        final JPanel panelEvent = new JPanel();
        panelEvent.setLayout(new GridLayout(FIELDS, 2, 0, 0));
        addEvent.add(panelEvent);

        final JXDatePicker picker = new JXDatePicker();
        if (event.isPresent()) {
            picker.getEditor().setText("\n");
            picker.setDate(date);
            panelEvent.add(picker);
        } else {
            final JLabel dateLb = new JLabel("Data " + DateFormat.getDateInstance(DateFormat.LONG).format(date));
            dateLb.setBorder(new LineBorder(Color.RED));
            panelEvent.add(dateLb);
        }
        final JButton addBtn = new JButton("Salva");
        panelEvent.add(addBtn);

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

            // TODO rivedi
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
        final JComboBox<Object> ownerCb = new JComboBox<>(roomMates.toArray());
        panelEvent.add(new JLabel("Coinquilino"));
        if (event.isPresent()) {
            panelEvent.add(new JLabel(event.get().getOwner().toString()));
        } else {
            panelEvent.add(ownerCb);
        }

        addBtn.addActionListener(e -> {
            try {
                if (event.isPresent()) {
                    this.controller.update(event.get(),
                            new EventImpl(picker.getDate(),
                                    new TimeImpl(startTimeC.getHours(), startTimeC.getMinutes()),
                                    new TimeImpl(endTimeC.getHours(), endTimeC.getMinutes()), titleF.getText(),
                                    descritpionF.getText(), locationF.getText(), event.get().getOwner()));
                } else {
                    this.controller
                            .addEvent(new EventImpl(date, new TimeImpl(startTimeC.getHours(), startTimeC.getMinutes()),
                                    new TimeImpl(endTimeC.getHours(), endTimeC.getMinutes()), titleF.getText(),
                                    descritpionF.getText(), locationF.getText(), (Person) ownerCb.getSelectedItem()));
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

    private void displayEvents(final Optional<Date> date) {
        final List<Event> events = this.controller.getEvents(date);
        if (events.isEmpty()) {
            JOptionPane.showMessageDialog(this.panel, "Errore non ci sono eventi da visualizzare!");
            return;
        }
        final JFrame eventFrame = new JFrame();
        final JPanel eventPanel = new JPanel(new BorderLayout());
        eventFrame.add(eventPanel);
        eventFrame.setTitle("Eventi");
        final String[] col = { "Data", "Titolo", "Luogo", "Descrizione", "Ora d'inizio", "Ora di fine", "Coinquilino",
                "Modifica", "Elimina" };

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
            final Object[] objs = { DateFormat.getDateInstance(DateFormat.SHORT).format(event.getDate()),
                    event.getTitle(), event.getLocation(), event.getDescription(), event.getStartTime().toString(),
                    event.getEndTime().toString(), event.getOwner(), "modifica", "elimina" };

            final Action modify = new AbstractAction() {
                /**
                 * 
                 */
                private static final long serialVersionUID = 1L;

                public void actionPerformed(final ActionEvent e) {
                    try {
                        int modelRow = Integer.valueOf(e.getActionCommand());
                        displayAddEventFrame(event.getDate(), Optional.of(events.get(modelRow)));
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
                    JTable table = (JTable) e.getSource();
                    int modelRow = Integer.valueOf(e.getActionCommand());
                    ((DefaultTableModel) table.getModel()).removeRow(modelRow);
                    controller.remove(events.get(modelRow));
                }
            };

            final ButtonColumn buttonColumnDelete = new ButtonColumn(table, delete, DELETE_POSITION);
            buttonColumnDelete.setMnemonic(KeyEvent.VK_D);
            tableModel.addRow(objs);
        }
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

    /**
     * 
     * @return the calendar controller
     */
    public CalendarController getController() {
        return this.controller;
    }

}