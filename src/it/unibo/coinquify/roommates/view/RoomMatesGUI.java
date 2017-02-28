package it.unibo.coinquify.roommates.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import javax.naming.OperationNotSupportedException;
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

import it.unibo.coinquify.home.Home;
import it.unibo.coinquify.home.HomeGUI;
import it.unibo.coinquify.roommates.controller.RoomMatesControllerImpl;
import it.unibo.coinquify.roommates.model.Person;
import it.unibo.coinquify.roommates.model.RoomMate;
import it.unibo.coinquify.roommates.model.RoomMateImpl;
import it.unibo.coinquify.utils.ButtonColumn;
import it.unibo.coinquify.utils.PaneGUI;

public class RoomMatesGUI implements PaneGUI {
    private static final int FIELDS = 6;
    private static final int MODIFY_POSITION = FIELDS;
    private static final int DELETE_POSITION = FIELDS + 1;

    private final JPanel panel;
    private final List<RoomMate> roomMates;
    private final RoomMatesControllerImpl controller;

    public RoomMatesGUI(final Set<RoomMate> roomMates, final Home home) {
        this.panel = new JPanel(new BorderLayout());
        this.roomMates = new ArrayList<>(roomMates);
        this.controller = new RoomMatesControllerImpl(home);
        this.displayTable();
        final JButton addBtn = new JButton("Aggiungi un nuovo coinquilino");
        this.panel.add(addBtn, BorderLayout.SOUTH);
        addBtn.addActionListener(e -> this.addRoomMateFrame(Optional.empty()));
    }

    private void addRoomMateFrame(final Optional<RoomMate> roomMate) {
        // TODO Auto-generated method stub
        final JFrame addRoomMateFrame = new JFrame();
        final JPanel addRoomMatePanel = new JPanel();
        addRoomMatePanel.setLayout(new GridLayout(FIELDS, 2, 0, 0));
        addRoomMateFrame.add(addRoomMatePanel);

        final JTextField nameF = new JTextField(5);
        if (roomMate.isPresent()) {
            nameF.setText(roomMate.get().getName());
        }
        addRoomMatePanel.add(new JLabel("Nome"));
        addRoomMatePanel.add(nameF);

        final JTextField surnameF = new JTextField(5);
        if (roomMate.isPresent()) {
            surnameF.setText(roomMate.get().getSurname());
        }
        addRoomMatePanel.add(new JLabel("Cognome"));
        addRoomMatePanel.add(surnameF);

        final JTextField fiscalCodeF = new JTextField(5);
        if (roomMate.isPresent()) {
            fiscalCodeF.setText(roomMate.get().getFiscalCode());
        }
        addRoomMatePanel.add(new JLabel("Codice Fiscale"));
        addRoomMatePanel.add(fiscalCodeF);

        final JTextField roomF = new JTextField(5);
        if (roomMate.isPresent()) {
            roomF.setText(roomMate.get().getRoom());
        }
        addRoomMatePanel.add(new JLabel("Stanza"));
        addRoomMatePanel.add(roomF);

        final JTextField phoneNumberF = new JTextField(5);
        if (roomMate.isPresent()) {
            phoneNumberF.setText(roomMate.get().getPhoneNumber());
        }
        addRoomMatePanel.add(new JLabel("Numero di telefono"));
        addRoomMatePanel.add(phoneNumberF);

        final JXDatePicker picker = new JXDatePicker();
        picker.getEditor().setText("\n");
        if (!roomMate.isPresent()) {
            picker.setDate(Calendar.getInstance().getTime()); 
        } else {
            picker.setDate(roomMate.get().getBirthDay()); 
        }
        addRoomMatePanel.add(picker);
        final JButton addBtn = new JButton("Salva");
        addRoomMatePanel.add(addBtn);

        addBtn.addActionListener(e -> {
           /* try {
                if (roomMate.isPresent()) {
                    // TODO update
                } else {
                    // TODO add
                }
            } catch (final IllegalArgumentException e1) {
                JOptionPane.showMessageDialog(this.panel, "Errore negli argomenti dell'evento!");
            }*/
            addRoomMateFrame.dispose();
        });
        addRoomMateFrame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        addRoomMateFrame.setVisible(true);
        addRoomMateFrame.pack();
    }

    private void displayTable() {
        // TODO Auto-generated method stub
        // TODO it could be a room class
        final String[] col = { "Nome", "Cognome", "Codice Fiscale", "Stanza", "Compleanno", "Numero di telefono",
                "Modifica", "Elimina" };

        // The 0 argument is number rows.
        final DefaultTableModel tableModel = new DefaultTableModel(col, 0) {
            /**
             * 
             */
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(final int row, final int column) {
                return column == MODIFY_POSITION || column == DELETE_POSITION;
            }
        };

        final JTable table = new JTable(tableModel);

        for (final RoomMate rm : this.roomMates) {
            final Object[] objs = { rm.getName(), rm.getSurname(), rm.getFiscalCode(), rm.getRoom(),
                    DateFormat.getDateInstance(DateFormat.SHORT).format(rm.getBirthDay()), rm.getPhoneNumber(),
                    "modifica", "elimina" };

            final Action modify = new AbstractAction() {
                /**
                 * 
                 */
                private static final long serialVersionUID = 1L;

                public void actionPerformed(final ActionEvent e) {
                    addRoomMateFrame(Optional.of(roomMates.get(Integer.valueOf(e.getActionCommand()))));
                    // TODO refresh table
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
                    int modelRow = Integer.valueOf(e.getActionCommand());
                    try {
                        controller.remove(roomMates.get(modelRow));
                    } catch (OperationNotSupportedException e1) {
                        // TODO JDialog operation non supportata
                        return;
                    }
                    JTable table = (JTable) e.getSource();
                    ((DefaultTableModel) table.getModel()).removeRow(modelRow);
                }
            };

            final ButtonColumn buttonColumnDelete = new ButtonColumn(table, delete, DELETE_POSITION);
            buttonColumnDelete.setMnemonic(KeyEvent.VK_D);
            tableModel.addRow(objs);
        }
        this.panel.add(table, BorderLayout.CENTER);
        // for columns name view
        this.panel.add(table.getTableHeader(), BorderLayout.NORTH);
    }

    @Override
    public JPanel getPanel() {
        return this.panel;
    }

}
