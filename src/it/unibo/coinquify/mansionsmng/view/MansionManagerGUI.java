package it.unibo.coinquify.mansionsmng.view;

import java.awt.Color;
import java.awt.Component;
import java.awt.GridLayout;
import java.time.DayOfWeek; //TODO italian translation
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.Set;

import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import it.unibo.coinquify.home.PaneGUI;
import it.unibo.coinquify.home.RoomMate;
import it.unibo.coinquify.mansionsmng.controller.MansionManagerControllerImpl;
import it.unibo.coinquify.mansionsmng.model.MansionType;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;

/**
 * GUI of mansion manager.
 */
public class MansionManagerGUI implements PaneGUI {
    private static final int FIELDS = 6;
    private final JPanel panel;
    private final Set<RoomMate> roomMates;
    private final MansionManagerControllerImpl controller;

    /**
     * Construct a new mansion manager GUI.
     * 
     * @param roomMates
     *            set
     */
    public MansionManagerGUI(final Set<RoomMate> roomMates) {
        this.roomMates = roomMates;
        this.controller = new MansionManagerControllerImpl(roomMates);
        this.panel = new JPanel();
        panel.setLayout(new GridLayout(0, DayOfWeek.values().length + 1, 0, 0));
        this.panel.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
        final JButton addMansion = new JButton("Aggiungi attività");
        addMansion.addActionListener(e -> this.addMansion());
        this.panel.add(addMansion);
        displayTable();
    }

    private void addMansion() {
        final JFrame addMansionFrame = new JFrame();
        final JPanel addMansionPanel = new JPanel();
        addMansionFrame.add(addMansionPanel);
        addMansionPanel.setLayout(new GridLayout(FIELDS, 2, 0, 0));

        addMansionPanel.add(new JLabel("Giorno"));
        // TODO italian
        final JComboBox<Object> dayCb = new JComboBox<>(DayOfWeek.values());
        addMansionPanel.add(dayCb);

        addMansionPanel.add(new JLabel("Ora inizio"));
        final JTextField startTimeF = new JTextField("Ore:Minuti");
        addMansionPanel.add(startTimeF);

        addMansionPanel.add(new JLabel("Ora fine"));
        final JTextField endTimeF = new JTextField("Ore:Minuti");
        addMansionPanel.add(endTimeF);

        addMansionPanel.add(new JLabel("Attività"));
        final JComboBox<Object> activityCb = new JComboBox<>(MansionType.values());
        addMansionPanel.add(activityCb);

        addMansionPanel.add(new JLabel("Coinquilino"));
        final JComboBox<Object> roomMateCb = new JComboBox<>(roomMates.toArray());
        addMansionPanel.add(roomMateCb);

        final JButton saveBtn = new JButton("Salva");
        saveBtn.addActionListener(e -> this.controller.addMansion((DayOfWeek) dayCb.getSelectedItem(),
                startTimeF.getText(), endTimeF.getText(), (MansionType) activityCb.getSelectedItem(),
                (RoomMate) roomMateCb.getSelectedItem()));
        addMansionPanel.add(saveBtn);

        addMansionFrame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        addMansionFrame.setVisible(true);
        addMansionFrame.pack();
        // TODO update this.displayTable();
    }

    /**
     * 
     */
    private void displayTable() {
        for (final DayOfWeek d : DayOfWeek.values()) {
            // translate day of week in italian
            final JLabel label = new JLabel(d.getDisplayName(TextStyle.FULL, Locale.getDefault()).toUpperCase(),
                    SwingConstants.CENTER);
            panel.add(label);
            label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        }
        // TODO poi per ogni coinquilino riempio le righe
    }

    @Override
    public JPanel getPanel() {
        return this.panel;
    }

}
