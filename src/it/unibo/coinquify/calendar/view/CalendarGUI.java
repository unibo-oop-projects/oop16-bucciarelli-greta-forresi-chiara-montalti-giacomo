package it.unibo.coinquify.calendar.view;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

import org.jdesktop.swingx.JXDatePicker;

import it.unibo.coinquify.calendar.controller.CalendarControllerImpl;
import it.unibo.coinquify.calendar.model.Event;
import it.unibo.coinquify.home.PaneGUI;
import it.unibo.coinquify.home.Person;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.IOException;

/**
 * GUI of Calendar.
 */
public class CalendarGUI implements PaneGUI {
    private static final int FIELDS = 7;
    private final JPanel panel;
    private CalendarControllerImpl controller;

    /**
     * Construct a new calendar GUI.
     */
    public CalendarGUI() {
        this.controller = null;
        this.panel = new JPanel();
        try {
            this.controller = new CalendarControllerImpl();
        } catch (ClassNotFoundException | IOException e1) {
            JOptionPane.showMessageDialog(this.panel, "Errore nell'apertura del calendario!");
            e1.printStackTrace();
        }
        panel.setLayout(new GridLayout(4, 0, 0, 0));
        final JXDatePicker picker = new JXDatePicker();
        picker.getEditor().setText("\n");
        picker.setDate(Calendar.getInstance().getTime());
        // picker.setFormats(new SimpleDateFormat("dd.MM.yyyy"));
        this.panel.add(picker);
        final JButton addEvent = new JButton("Aggiungi un nuovo evento");
        addEvent.addActionListener(e -> this.displayAddEventFrame(picker.getDate(), Optional.empty(), Optional.empty(),
                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
        this.panel.add(addEvent);
        final JButton viewTodayEvent = new JButton("Visualizza gli eventi di questo giorno");
        viewTodayEvent.addActionListener(e -> this.displayEvents(Optional.of(picker.getDate())));
        this.panel.add(viewTodayEvent);
        final JButton viewAllEvent = new JButton("Visualizza tutti gli eventi");
        viewAllEvent.addActionListener(e -> this.displayEvents(Optional.empty()));
        this.panel.add(viewAllEvent);
    }

    private void displayAddEventFrame(final Date date, final Optional<String> title, final Optional<String> description,
            final Optional<String> location, final Optional<String> startTime, final Optional<String> endTime,
            final Optional<Person> owner) {
        final JFrame addEvent = new JFrame();
        final JPanel panelEvent = new JPanel();
        panelEvent.setLayout(new GridLayout(FIELDS, 2, 0, 0));
        addEvent.add(panelEvent);

        final JLabel dateLb = new JLabel("Data " + DateFormat.getDateInstance(DateFormat.LONG).format(date));
        dateLb.setBorder(new LineBorder(Color.RED));
        panelEvent.add(dateLb);
        final JButton addBtn = new JButton("Aggiungi evento");
        panelEvent.add(addBtn);

        final JTextField titleF = new JTextField(5);
        if (title.isPresent()) {
            titleF.setText(title.get());
        }
        panelEvent.add(new JLabel("Titolo"));
        panelEvent.add(titleF);

        final JTextField descritpionF = new JTextField(5);
        if (description.isPresent()) {
            descritpionF.setText(description.get());
        }
        panelEvent.add(new JLabel("Descrizione"));
        panelEvent.add(descritpionF);

        // TODO change this parse ??
        final JTextField startTimeF = new JTextField("Ore:Minuti");
        if (startTime.isPresent()) {
            startTimeF.setText(startTime.get());
        }
        panelEvent.add(new JLabel("Orario d'inizio"));
        panelEvent.add(startTimeF);

        // TODO change this parse ??
        final JTextField endTimeF = new JTextField("Ore:Minuti");
        if (endTime.isPresent()) {
            endTimeF.setText(endTime.get());
        }
        panelEvent.add(new JLabel("Orario di fine"));
        panelEvent.add(endTimeF);

        final JTextField locationF = new JTextField(5);
        if (location.isPresent()) {
            locationF.setText(location.get());
        }
        panelEvent.add(new JLabel("Luogo"));
        panelEvent.add(locationF);

        // TODO set of all room mates
        // final JComboBox ownerCb = new JComboBox<>();
        panelEvent.add(new JLabel("Coinquilino"));
        /*
         * if (owner.isPresent()) { select no editable
         * ownerCb.setText(owner.get()); }
         */
        // panelEvent.add(ownerCb);

        addBtn.addActionListener(e -> {
            // TODO change owner
            this.controller.addEvent(date, titleF.getText(), descritpionF.getText(), locationF.getText(),
                    startTimeF.getText(), endTimeF.getText(), null);
            addEvent.dispose();
        });
        // TODO cancel btn or change jframe with just one btn
        addEvent.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        addEvent.setVisible(true);
        addEvent.pack();
    }

    private void displayEvents(final Optional<Date> date) {
        final Set<Event> events = this.controller.getEvents(date);
        if (events.isEmpty()) {
            JOptionPane.showMessageDialog(this.panel, "Errore non ci sono evento da visualizzare!");
            return;
        }
        final JFrame eventFrame = new JFrame();
        final JPanel eventPanel = new JPanel(new BorderLayout());
        eventFrame.add(eventPanel);
        eventFrame.setTitle("Eventi");
        final String[] col = { "Data", "Titolo", "Luogo", "Descrizione", "Ora d'inizio", "Ora di fine", "Coinquilino",
                "Applica modifiche", "Elimina" };

        final DefaultTableModel tableModel = new DefaultTableModel(col, 0);
        final JTable table = new JTable(tableModel);
        // no editable table.setEnabled(false);
        // The 0 argument is number rows.
        for (final Event event : events) {
            final Object[] objs = { DateFormat.getDateInstance(DateFormat.SHORT).format(event.getDate()),
                    event.getTitle(), event.getLocation(), event.getDescription(), event.getStartTime(),
                    event.getEndTime(), event.getOwner(), "modifica", "elimina" };

            // TODO add modify culomns

            final Action modify = new AbstractAction() {
                /**
                 * 
                 */
                private static final long serialVersionUID = 1L;

                public void actionPerformed(final ActionEvent e) {
                    JTable table = (JTable) e.getSource();
                    int modelRow = Integer.valueOf(e.getActionCommand());
                    final Optional<String> title = Optional
                            .of((String) ((DefaultTableModel) table.getModel()).getValueAt(modelRow, 1));
                    final Optional<String> description = Optional
                            .of((String) ((DefaultTableModel) table.getModel()).getValueAt(modelRow, 3));
                    final Optional<String> location = Optional
                            .of((String) ((DefaultTableModel) table.getModel()).getValueAt(modelRow, 2));

                    final Optional<String> startTime = Optional
                            .of((String) ((DefaultTableModel) table.getModel()).getValueAt(modelRow, 4));
                    final Optional<String> endTime = Optional
                            .of((String) ((DefaultTableModel) table.getModel()).getValueAt(modelRow, 5));
                    final Person owner = (Person) ((DefaultTableModel) table.getModel()).getValueAt(modelRow, 6);
                    try {
                        Date date = SimpleDateFormat.getDateInstance(SimpleDateFormat.SHORT)
                                .parse((String) ((DefaultTableModel) table.getModel()).getValueAt(modelRow, 0));
                        // System.out.print(date);
                        displayAddEventFrame(date, title, description, location,
                                startTime, endTime, Optional.of(owner));
                        controller.remove(event);
                    } catch (ParseException e1) {
                        // TODO Auto-generated catch block
                        e1.printStackTrace();
                    }

                }
            };

            final ButtonColumn buttonColumnModify = new ButtonColumn(table, modify, 7);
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
                    controller.remove(event);
                }
            };

            final ButtonColumn buttonColumnDelete = new ButtonColumn(table, delete, 8);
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
        // TODO no a copy?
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
