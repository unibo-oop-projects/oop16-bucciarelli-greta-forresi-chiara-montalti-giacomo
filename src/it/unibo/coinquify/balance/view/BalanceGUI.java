package it.unibo.coinquify.balance.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Label;
import java.util.Set;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import it.unibo.coinquify.balance.controller.BalanceController;
import it.unibo.coinquify.balance.controller.BalanceControllerImpl;
import it.unibo.coinquify.balance.model.Debt;
import it.unibo.coinquify.balance.model.DebtImpl;
import it.unibo.coinquify.balance.model.Lending;
import it.unibo.coinquify.balance.model.LendingImpl;
import it.unibo.coinquify.roommates.model.RoomMate;
import it.unibo.coinquify.utils.Messages;
import it.unibo.coinquify.utils.PaneGUI;

/**
 *
 * Balance of the house.
 */
public class BalanceGUI implements PaneGUI {

    private static final int TEXT_LENGHT_DEFAULT = 15;
    private static final int ADD_DEFAULT_ROW = 5;
    private final JPanel mainPanel;
    private final JPanel southPanel;
    private final JPanel centerPanel;
    private final JLabel labelTitle;
    private final JPanel centerPanelShowLending;
    private final JPanel centerPanelShow;
    private final BalanceController controller;
    private final Set<RoomMate> setRoomMate;
    private RoomMate creditor;
    private JComboBox<Object> roomMateBoxCreditor;

    /**
     * . new Balance GUI
     * 
     * @param roomMates
     *            of the house
     */
    public BalanceGUI(final Set<RoomMate> roomMates) {

        this.controller = new BalanceControllerImpl();
        this.setRoomMate = roomMates;
        this.roomMateBoxCreditor = new JComboBox<>(setRoomMate.toArray());
        this.creditor = (RoomMate) roomMateBoxCreditor.getSelectedItem();
        this.centerPanelShow = new JPanel();
        this.centerPanelShowLending = new JPanel();
        this.mainPanel = new JPanel();
        this.centerPanel = new JPanel();
        this.southPanel = new JPanel();
        this.labelTitle = new JLabel(Messages.getMessages().getString("BALANCE_NAME"));
        this.labelTitle.setHorizontalAlignment(JLabel.CENTER);
        this.southPanel.setLayout(new FlowLayout());
        this.centerPanel.setLayout(new FlowLayout());
        this.mainPanel.setLayout(new BorderLayout());
        this.mainPanel.add(BorderLayout.SOUTH, southPanel);
        this.mainPanel.add(BorderLayout.CENTER, centerPanel);
        this.mainPanel.add(BorderLayout.NORTH, labelTitle);

        this.mainDisplay();
    }

    private void mainDisplay() {

        final JButton btRefresh = new JButton(Messages.getMessages().getString("REFRESH"));
        final JButton btShowDebts = new JButton(Messages.getMessages().getString("SHOW_OUTSTANDING_DEBTS"));
        final JButton btAddDebts = new JButton(Messages.getMessages().getString("ADD_NEW_DEBT"));
        final JButton btShowLending = new JButton(Messages.getMessages().getString("SHOW_OUTSTANDING_LENDING"));
        final JButton btAddLending = new JButton(Messages.getMessages().getString("ADD_NEW_LENDING"));
        final JButton btChange = new JButton(Messages.getMessages().getString("CHANGE_CREDITOR"));

        this.southPanel.add(btChange);
        this.southPanel.add(btRefresh);
        this.southPanel.add(btAddDebts);
        this.southPanel.add(btShowDebts);
        this.southPanel.add(btAddLending);
        this.southPanel.add(btShowLending);

        this.centerPanel.add(new JLabel(Messages.getMessages().getString("CREDITOR")));
        this.centerPanel.add(new Label(this.creditor.getName() + " " + this.creditor.getSurname()));

        this.refreshCreditor();

        btChange.addActionListener(e -> {
            this.refreshPanel();
            this.changeRoomMatePanel();
        });

        btAddDebts.addActionListener(e -> {
            this.refreshCreditor();
            this.refreshPanel();
            this.addDebtDisplay();
        });

        btShowDebts.addActionListener(e -> {
            this.refreshCreditor();
            this.refreshPanel();
            this.showDebtDisplay();
        });

        btRefresh.addActionListener(e -> {
            this.refreshCreditor();
            this.refreshPanel();
            this.refreshPanelLending();

        });

        btShowLending.addActionListener(e -> {
            this.refreshCreditor();
            this.refreshPanelLending();
            this.showLendingDisplay();
        });

        btAddLending.addActionListener(e -> {
            this.refreshCreditor();
            this.addLendingDisplay();
        });

    }

    /**
     * Display for Add a new Debts.
     */
    private void addDebtDisplay() {

        final JFrame frame = new JFrame(Messages.getMessages().getString("ADD_NEW_DEBT"));
        final JPanel panelAdd = new JPanel();
        final JPanel centerPanelAdd = new JPanel();
        final JPanel southPanelAdd = new JPanel();
        final JCheckBox checkCommonDebt = new JCheckBox(Messages.getMessages().getString("COMMON_DEBT"));
        final JTextField textDebt = new JTextField(TEXT_LENGHT_DEFAULT);
        final JTextField textDescription = new JTextField(TEXT_LENGHT_DEFAULT);
        final JButton btOk = new JButton(Messages.getMessages().getString("OK"));
        final JComboBox<Object> roomMateBoxDebitor = new JComboBox<>(setRoomMate.toArray());

        this.refreshPanel();
        panelAdd.setLayout(new BorderLayout());
        centerPanelAdd.setLayout(new GridLayout(ADD_DEFAULT_ROW, 2));
        southPanelAdd.setLayout(new FlowLayout());
        panelAdd.add(BorderLayout.CENTER, centerPanelAdd);
        panelAdd.add(BorderLayout.SOUTH, southPanelAdd);
        southPanelAdd.add(btOk);

        centerPanelAdd.add(checkCommonDebt);
        centerPanelAdd.add(BorderLayout.CENTER, new JLabel(""));

        centerPanelAdd.add(new JLabel(Messages.getMessages().getString("CREDITOR"), Label.RIGHT));
        centerPanelAdd.add(BorderLayout.CENTER, new JLabel((String.valueOf(creditor))));

        centerPanelAdd.add(new JLabel(Messages.getMessages().getString("DEBITOR"), Label.RIGHT));
        centerPanelAdd.add(BorderLayout.CENTER, roomMateBoxDebitor);

        centerPanelAdd.add(new JLabel(Messages.getMessages().getString("HOW_MUCH"), Label.RIGHT));
        centerPanelAdd.add(BorderLayout.CENTER, textDebt);

        centerPanelAdd.add(new JLabel(Messages.getMessages().getString("DESCRIPTION"), Label.RIGHT));
        centerPanelAdd.add(BorderLayout.CENTER, textDescription);

        btOk.addActionListener(e -> {
            this.refreshCreditor();

            if (checkCommonDebt.isSelected()) {

                for (final RoomMate r : this.setRoomMate) {
                    this.controller.addDebt(
                            new DebtImpl(textDescription.getText(), Messages.getMessages().getString("HOUSE_DEBT"),
                                    (Double.valueOf(textDebt.getText()) / setRoomMate.size())), r);

                }

            } else {
                try {
                    if (Double.valueOf(textDebt.getText()) < 0) {
                        JOptionPane.showMessageDialog(this.centerPanel,
                                Messages.getMessages().getString("CONTROL_FIELD_FAIL_MIN_ZERO"));
                    } else if (roomMateBoxDebitor.getSelectedItem().equals(roomMateBoxCreditor.getSelectedItem())) {
                        JOptionPane.showMessageDialog(this.centerPanel,
                                Messages.getMessages().getString("CONTROL_FIELD_FAIL_EQUALS"));

                    } else {
                        this.controller.addDebt(new DebtImpl(textDescription.getText(),
                                (RoomMate) roomMateBoxDebitor.getSelectedItem(), Double.valueOf(textDebt.getText())),
                                creditor);

                    }
                } catch (Exception e1) {
                    JOptionPane.showMessageDialog(this.centerPanel,
                            Messages.getMessages().getString("CONTROL_FIELD_FAIL"));
                }
            }

            frame.dispose();
        });

        frame.add(panelAdd);
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        frame.setVisible(true);
        frame.pack();
    }

    /**
     * Show the current Debts.
     */
    private void showDebtDisplay() {
        final JFrame frame = new JFrame(Messages.getMessages().getString("DEBTS"));
        final JPanel panelAdd = new JPanel();
        final JPanel northPanelShow = new JPanel();
        final JPanel southPanelShow = new JPanel();
        final JButton btReset = new JButton(Messages.getMessages().getString("DELETE_ALL"));
        final JButton btOk = new JButton(Messages.getMessages().getString("OK"));

        panelAdd.setLayout(new BorderLayout());
        northPanelShow.setLayout(new GridLayout(1, 4));
        centerPanelShow.setLayout(new GridLayout(0, 4));
        southPanelShow.setLayout(new FlowLayout());
        panelAdd.add(BorderLayout.NORTH, northPanelShow);
        panelAdd.add(BorderLayout.CENTER, centerPanelShow);
        panelAdd.add(BorderLayout.SOUTH, southPanelShow);
        northPanelShow.add(new JLabel(Messages.getMessages().getString("DEBITOR")));
        northPanelShow.add(new JLabel(Messages.getMessages().getString("DEBT")));
        northPanelShow.add(new JLabel(Messages.getMessages().getString("DESCRIPTION")));
        northPanelShow.add(new JLabel(Messages.getMessages().getString("DELETE")));
        southPanelShow.add(btReset);
        southPanelShow.add(btOk);

        btReset.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(null, Messages.getMessages().getString("SURE_TO_DELETE"),
                    Messages.getMessages().getString("WARNING"), JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {

                this.creditor.getListDebt().clear();
                this.refreshPanel();
            }
        });

        btOk.addActionListener(e -> {
            frame.dispose();
        });

        frame.add(panelAdd);
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        frame.setVisible(true);
        frame.pack();
    }

    /**
     * Dispay for the change of RoomMate Creditor.
     */
    private void changeRoomMatePanel() {
        final JFrame frame = new JFrame(Messages.getMessages().getString("ROOMMATE_CHANGE_BALANCE"));
        final JPanel panelChange = new JPanel();
        final JButton btOk = new JButton(Messages.getMessages().getString("OK"));

        panelChange.setLayout(new GridLayout(2, 2));
        panelChange.add(new JLabel(Messages.getMessages().getString("CREDITOR"), Label.RIGHT));
        roomMateBoxCreditor.revalidate();
        panelChange.add(BorderLayout.CENTER, roomMateBoxCreditor);
        panelChange.add(btOk);

        btOk.addActionListener(e -> {
            this.refreshCreditor();
            frame.dispose();
        });

        frame.add(panelChange);
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        frame.setVisible(true);
        frame.pack();
    }

    /**
     * Display for Add a new Lending
     */
    private void addLendingDisplay() {

        final JFrame frame = new JFrame(Messages.getMessages().getString("ADD_NEW_LENDING"));
        final JPanel panelAdd = new JPanel();
        final JPanel centerPanelAdd = new JPanel();
        final JPanel southPanelAdd = new JPanel();
        final JCheckBox checkCommonLending = new JCheckBox(Messages.getMessages().getString("COMMON_LENDING"));
        final JTextField textDescription = new JTextField(TEXT_LENGHT_DEFAULT);
        final JButton btOk = new JButton(Messages.getMessages().getString("OK"));
        final JComboBox<Object> roomMateBoxDebitor = new JComboBox<>(setRoomMate.toArray());

        panelAdd.setLayout(new BorderLayout());
        centerPanelAdd.setLayout(new GridLayout(4, 2));
        southPanelAdd.setLayout(new FlowLayout());
        panelAdd.add(BorderLayout.CENTER, centerPanelAdd);
        panelAdd.add(BorderLayout.SOUTH, southPanelAdd);
        southPanelAdd.add(btOk);

        centerPanelAdd.add(checkCommonLending);
        centerPanelAdd.add(BorderLayout.CENTER, new JLabel(""));

        centerPanelAdd.add(new JLabel(Messages.getMessages().getString("CREDITOR"), Label.RIGHT));
        centerPanelAdd.add(BorderLayout.CENTER, new JLabel((String.valueOf(creditor))));

        centerPanelAdd.add(new JLabel(Messages.getMessages().getString("DEBITOR"), Label.RIGHT));
        centerPanelAdd.add(BorderLayout.CENTER, roomMateBoxDebitor);

        centerPanelAdd.add(new JLabel(Messages.getMessages().getString("OBJECT"), Label.RIGHT));
        centerPanelAdd.add(BorderLayout.CENTER, textDescription);

        btOk.addActionListener(e -> {

            this.refreshCreditor();
            if (checkCommonLending.isSelected()) {

                for (final RoomMate r : this.setRoomMate) {
                    this.controller.addLending(new LendingImpl(Messages.getMessages().getString("HOUSE_LENDING"),
                            textDescription.getText()), r);
                }
            } else {
                try {
                    if (roomMateBoxDebitor.getSelectedItem().equals(roomMateBoxCreditor.getSelectedItem())) {
                        JOptionPane.showMessageDialog(panelAdd,
                                Messages.getMessages().getString("CONTROL_FIELD_FAIL_EQUALS"));

                    } else {
                        this.controller.addLending(new LendingImpl((RoomMate) roomMateBoxDebitor.getSelectedItem(),
                                textDescription.getText()), creditor);
                    }
                } catch (Exception e1) {
                    JOptionPane.showMessageDialog(panelAdd, Messages.getMessages().getString("CONTROL_FIELD_FAIL"));
                }
            }

            frame.dispose();
        });

        frame.add(panelAdd);
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        frame.setVisible(true);
        frame.pack();
    }

    /**
     * Show the current Lending of this creditor.
     */
    private void showLendingDisplay() {
        final JFrame frame = new JFrame(Messages.getMessages().getString("DEBTS"));
        final JPanel panelAdd = new JPanel();
        final JPanel northPanelAdd = new JPanel();
        final JPanel southPanelAdd = new JPanel();
        final JButton btReset = new JButton(Messages.getMessages().getString("DELETE_ALL"));
        final JButton btOk = new JButton(Messages.getMessages().getString("OK"));

        panelAdd.setLayout(new BorderLayout());
        northPanelAdd.setLayout(new GridLayout(1, 3));
        centerPanelShowLending.setLayout(new GridLayout(0, 3));
        southPanelAdd.setLayout(new FlowLayout());
        panelAdd.add(BorderLayout.NORTH, northPanelAdd);
        panelAdd.add(BorderLayout.CENTER, centerPanelShowLending);
        panelAdd.add(BorderLayout.SOUTH, southPanelAdd);
        northPanelAdd.add(new JLabel(Messages.getMessages().getString("DEBITOR")));
        northPanelAdd.add(new JLabel(Messages.getMessages().getString("OBJECT")));
        northPanelAdd.add(new JLabel(Messages.getMessages().getString("DELETE")));
        southPanelAdd.add(btReset);
        southPanelAdd.add(btOk);

        btReset.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(null, Messages.getMessages().getString("SURE_TO_DELETE"),
                    Messages.getMessages().getString("WARNING"), JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {

                this.creditor.getListLending().clear();
                this.refreshPanelLending();
            }
        });

        btOk.addActionListener(e -> {
            frame.dispose();
        });

        frame.add(panelAdd);
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        frame.setVisible(true);
        frame.pack();
    }

    /**
     * Refresh the Panel for the show of the Lending.
     */
    private void refreshPanelLending() {

        centerPanelShowLending.removeAll();
        this.refreshCreditor();

        if (this.creditor.getListLending().isEmpty()) {
            this.centerPanelShowLending.add(new Label(Messages.getMessages().getString("THERE_ARE_NO_LENDINGS")));
        } else {

            for (final Lending l : this.creditor.getListLending()) {

                final JButton btDeleteLending = new JButton(Messages.getMessages().getString("DELETE"));
                this.centerPanelShowLending.add(new Label(l.getDebitor().toString()));
                this.centerPanelShowLending.add(new Label(l.getDescription()));
                this.centerPanelShowLending.add(btDeleteLending);

                btDeleteLending.addActionListener(e -> {
                    if (JOptionPane.showConfirmDialog(null, Messages.getMessages().getString("SURE_TO_DELETE"),
                            Messages.getMessages().getString("WARNING"),
                            JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                        this.controller.removeLending(l, creditor);
                        this.refreshPanelLending();
                    }
                });
            }

        }

        this.centerPanelShowLending.repaint();
        this.centerPanelShowLending.validate();
    }

    /**
     * Refresh the Creditor Selected.
     */
    private void refreshCreditor() {

        this.centerPanel.removeAll();

        this.creditor = (RoomMate) roomMateBoxCreditor.getSelectedItem();
        this.centerPanel.add(new JLabel(Messages.getMessages().getString("CREDITOR")));
        this.centerPanel.add(new Label(this.creditor.getName() + " " + this.creditor.getSurname()));

        this.centerPanel.repaint();
        this.centerPanel.validate();

    }

    /**
     * Refresh Panel for the Show of the debts.
     */
    private void refreshPanel() {

        centerPanelShow.removeAll();
        this.refreshCreditor();

        if (this.creditor.getListDebt().isEmpty()) {
            this.centerPanelShow.add(new Label(Messages.getMessages().getString("THERE_ARE_NO_DEBTS")));
        } else {

            for (final Debt d : this.creditor.getListDebt()) {

                final JButton btDeleteDebts = new JButton(Messages.getMessages().getString("DELETE"));
                this.centerPanelShow.add(new Label(d.getDebitor().toString()));
                this.centerPanelShow.add(new Label(String.valueOf(d.getQuantity() + "€")));
                this.centerPanelShow.add(new Label(d.getDescription()));
                this.centerPanelShow.add(btDeleteDebts);

                btDeleteDebts.addActionListener(e -> {
                    if (JOptionPane.showConfirmDialog(null, Messages.getMessages().getString("SURE_TO_DELETE"),
                            Messages.getMessages().getString("WARNING"),
                            JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                        this.controller.removeDebt(d, creditor);
                        this.refreshPanel();
                    }
                });
            }

        }

        this.centerPanelShow.repaint();
        this.centerPanelShow.validate();
    }

    @Override
    public JPanel getPanel() {
        return this.mainPanel;
    }

    @Override
    public String getName() {
        return Messages.getMessages().getString("BALANCE_NAME");
    }

}