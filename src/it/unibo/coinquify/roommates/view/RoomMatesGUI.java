package it.unibo.coinquify.roommates.view;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.text.DateFormat;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import javax.naming.OperationNotSupportedException;
import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import it.unibo.coinquify.home.Home;
import it.unibo.coinquify.roommates.controller.RoomMatesControllerImpl;
import it.unibo.coinquify.roommates.model.RoomMate;
import it.unibo.coinquify.utils.ButtonColumn;
import it.unibo.coinquify.utils.PaneGUI;

public class RoomMatesGUI implements PaneGUI {
    private static final int MODIFY_POSITION = 6;
    private static final int DELETE_POSITION = 7;
    private final JPanel panel;
    private final Set<RoomMate> roomMates;
    private final RoomMatesControllerImpl controller;

    public RoomMatesGUI(final Set<RoomMate> roomMates, final Home home) {
        this.panel = new JPanel(new BorderLayout());
        this.roomMates = roomMates;
        this.controller = new RoomMatesControllerImpl(home);
        this.displayTable();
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
                    // TODO modify(rm);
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
                    JTable table = (JTable) e.getSource();
                    int modelRow = Integer.valueOf(e.getActionCommand());
                    ((DefaultTableModel) table.getModel()).removeRow(modelRow);
                    try {
                        controller.remove(rm);
                    } catch (OperationNotSupportedException e1) {
                        // TODO JDialog operation non supportata
                        e1.printStackTrace();
                    }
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
