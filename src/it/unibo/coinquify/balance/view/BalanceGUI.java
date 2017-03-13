package it.unibo.coinquify.balance.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Label;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import it.unibo.coinquify.balance.model.Debt;
import it.unibo.coinquify.balance.model.DebtImpl;
import it.unibo.coinquify.roommates.model.RoomMate;
import it.unibo.coinquify.utils.Pair;
import it.unibo.coinquify.utils.PaneGUI;

/**
 *
 *
 */
public class BalanceGUI implements PaneGUI {
    
    private static final int TEXT_LENGHT_DEFAULT =15;
    private JPanel mainPanel;
    private JPanel southPanel;
    private JPanel centerPanel;
    private JLabel labelTitle;
    private Strategy strategy;
    private List<RoomMate> listRoomMate;
    private List<Debt> listDebts;
    JComboBox<Object> roomMateBoxCreditor;

    /**
     * new Balance GUI
     * 
     * @param roomMates
     */
    public BalanceGUI(final Set<RoomMate> roomMates) {

        this.listDebts = new ArrayList<>();
        this.strategy = new Strategyimpl();
        this.listRoomMate = new ArrayList<>(roomMates);
        this.roomMateBoxCreditor = new JComboBox<>(listRoomMate.toArray());
        this.listDebts = new ArrayList<>();
        this.mainPanel = new JPanel();
        this.centerPanel = new JPanel();
        this.southPanel = new JPanel();
        this.labelTitle = new JLabel("**BILANCIO DELLA CASA**");
        this.labelTitle.setHorizontalAlignment(JLabel.CENTER);
        this.southPanel.setLayout(new FlowLayout());
        this.centerPanel.setLayout(new GridLayout(1, 2));
        this.mainPanel.setLayout(new BorderLayout());

        this.mainPanel.add(BorderLayout.SOUTH, southPanel);
        this.mainPanel.add(BorderLayout.CENTER, centerPanel);
        this.mainPanel.add(BorderLayout.NORTH, labelTitle);

        // TODO: quando ci sarà il file

        // if (ItemFile.read(filetxt).isEmpty()) {
        // this.listaSpesa = new HashMap<>();
        // } else {
        // this.listaSpesa = new HashMap<>(ItemFile.read(filetxt));
        // }

        this.mainDisplay();
    }

    private void mainDisplay() {
        JButton btRefresh = new JButton("Aggiorna");
        JButton btShowDebts = new JButton("Mostra i conti in sospeso");
        JButton btAdd = new JButton("Aggiungi un conto");

        this.southPanel.add(btAdd);
        this.southPanel.add(btRefresh);

        this.centerPanel.add(roomMateBoxCreditor);
        this.centerPanel.add(btShowDebts);

        btAdd.addActionListener(e -> {
            this.AddDebtDisplay();
        });

        btShowDebts.addActionListener(e -> {
            this.ShowDebtDisplay();
        });

        btRefresh.addActionListener(e -> {
            this.strategy.refresh(listDebts);
        });
    }

    /**
     * 
     */
    private void AddDebtDisplay() {
        JFrame frame = new JFrame("Aggiungi un Debito");
        JPanel panelAdd = new JPanel();
        JPanel centerPanelAdd = new JPanel();
        JPanel southPanelAdd = new JPanel();
        JTextField textDebt = new JTextField(TEXT_LENGHT_DEFAULT);
        JTextField textDescription = new JTextField(TEXT_LENGHT_DEFAULT);
        JButton btOk = new JButton("Ok");

        JComboBox<Object> roomMateBoxDebitor = new JComboBox<>(listRoomMate.toArray());
        panelAdd.setLayout(new BorderLayout());
        centerPanelAdd.setLayout(new GridLayout(4, 2));
        southPanelAdd.setLayout(new FlowLayout());
        panelAdd.add(BorderLayout.CENTER, centerPanelAdd);
        panelAdd.add(BorderLayout.SOUTH, southPanelAdd);
        southPanelAdd.add(btOk);

        centerPanelAdd.add(new JLabel("Ceditore: ", Label.RIGHT));
        centerPanelAdd.add(BorderLayout.CENTER, new JLabel((String.valueOf(roomMateBoxCreditor.getSelectedItem()))));

        centerPanelAdd.add(new JLabel("Debitore: ", Label.RIGHT));
        centerPanelAdd.add(BorderLayout.CENTER, roomMateBoxDebitor);

        centerPanelAdd.add(new JLabel("Quanto?", Label.RIGHT));
        centerPanelAdd.add(BorderLayout.CENTER, textDebt);

        centerPanelAdd.add(new JLabel("Descrizione: ", Label.RIGHT));
        centerPanelAdd.add(BorderLayout.CENTER, textDescription);

        btOk.addActionListener(e -> {
            this.listDebts.add(new DebtImpl(textDescription.getText(), (RoomMate) roomMateBoxDebitor.getSelectedItem(),
                    Double.valueOf(textDebt.getText())));
            frame.dispose();
        });

        frame.add(panelAdd);
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        frame.setVisible(true);
        frame.pack();
    }

    /**
     * 
     */
    private void ShowDebtDisplay() {
        JFrame frame = new JFrame("Debiti");
        JPanel panelAdd = new JPanel();
        JPanel centerPanelAdd = new JPanel();
        JPanel southPanelAdd = new JPanel();
        JButton btRefresh = new JButton("Aggiorna");
        JButton btOk = new JButton("Ok");

        panelAdd.setLayout(new BorderLayout());
        centerPanelAdd.setLayout(new GridLayout(listDebts.size(), 2));
        southPanelAdd.setLayout(new FlowLayout());
        panelAdd.add(BorderLayout.CENTER, centerPanelAdd);
        panelAdd.add(BorderLayout.SOUTH, southPanelAdd);
        centerPanelAdd.add(new JLabel("Debitore"));
        centerPanelAdd.add(new JLabel("Debito"));
        southPanelAdd.add(btRefresh);
        southPanelAdd.add(btOk);

        btOk.addActionListener(e -> {
            frame.dispose();

        });

        btRefresh.addActionListener(e -> {
            this.refreshPanel();
        }); 

        frame.add(panelAdd);
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        frame.setVisible(true);
        frame.pack();
    }

    private void refreshPanel() {
 //aggiornamento del pannello
    }

    @Override
    public JPanel getPanel() {

        return this.mainPanel;
    }

    @Override
    public String getName() {
        return "Bilancio della casa";
    }

}
