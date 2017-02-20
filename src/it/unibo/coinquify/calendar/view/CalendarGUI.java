package it.unibo.coinquify.calendar.view;

import java.text.DateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Optional;
import java.util.Set;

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

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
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
        addEvent.addActionListener(e -> this.displayAddEventFrame(picker.getDate()));
        this.panel.add(addEvent);
        final JButton viewTodayEvent = new JButton("Visualizza gli eventi di questo giorno");
        viewTodayEvent.addActionListener(e -> this.displayEvents(Optional.of(picker.getDate())));
        this.panel.add(viewTodayEvent);
        final JButton viewAllEvent = new JButton("Visualizza tutti gli eventi");
        viewAllEvent.addActionListener(e -> this.displayEvents(Optional.empty()));
        this.panel.add(viewAllEvent);
    }

    private void displayAddEventFrame(final Date date) {
        final JFrame addEvent = new JFrame();
        final JPanel panelEvent = new JPanel();
        panelEvent.setLayout(new GridLayout(FIELDS, 2, 0, 0));
        addEvent.add(panelEvent);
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
        // TODO change this parse ??
        final JTextField startTimeF = new JTextField("Ore:Minuti");
        panelEvent.add(startTimeLb);
        panelEvent.add(startTimeF);

        final JLabel endTimeLb = new JLabel("Orario di fine");
        // TODO change this parse ??
        final JTextField endTimeF = new JTextField("Ore:Minuti");
        panelEvent.add(endTimeLb);
        panelEvent.add(endTimeF);

        final JLabel locationLb = new JLabel("Luogo");
        final JTextField locationF = new JTextField(5);
        panelEvent.add(locationLb);
        panelEvent.add(locationF);

        final JLabel ownerLb = new JLabel("Coinquilino");
        // TODO set of all room mates
        // final JComboBox ownerCb = new JComboBox<>();
        panelEvent.add(ownerLb);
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
            // TODO alert no events to display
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
        // no editable
        table.setEnabled(false);
        // The 0 argument is number rows.
        for (final Event e : events) {
            final Object[] objs = { DateFormat.getDateInstance(DateFormat.SHORT).format(e.getDate()), e.getTitle(),
                    e.getLocation(), e.getDescription(), e.getStartTime(), e.getEndTime(), e.getOwner(), "applica",
                    "elimina" };

            // TODO add button culomns

            /*
             * @SuppressWarnings("serial") Action delete = new AbstractAction()
             * { public void actionPerformed(final ActionEvent e) { JTable table
             * = (JTable) e.getSource(); int modelRow =
             * Integer.valueOf(e.getActionCommand()); ((DefaultTableModel)
             * table.getModel()).removeRow(modelRow); } };
             * 
             * ButtonColumn buttonColumn = new ButtonColumn(table, delete, 2);
             * buttonColumn.setMnemonic(KeyEvent.VK_D);
             */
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
     * @throws IOException if there're problems with file
     */
    public void saveAll() throws IOException {
        this.controller.saveAll();
    }

}
