package it.unibo.coinquify.shoppinglist.view;

import java.awt.BorderLayout;
import java.awt.Checkbox;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Label;

import java.awt.Window;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

import it.unibo.coinquify.home.HomeGUI;
import it.unibo.coinquify.home.PaneGUI;
import it.unibo.coinquify.home.RoomMate;
import it.unibo.coinquify.shoppinglist.controller.ShoppingListController;

public class ShoppingListGUI implements PaneGUI {
    private final JPanel panel;
    private final JPanel panelSouth;
    private final List<Checkbox> listaCheck;
    private final List<Checkbox> listaCheckRemove;
    private ShoppingListController controller;

    /* private final Set<RoomMate> roomMates; */

    public ShoppingListGUI(/* final Set<RoomMate> roomMates */) {

        this.panel = new JPanel();
        this.panelSouth = new JPanel();
        this.listaCheck = new ArrayList<>();
        this.listaCheckRemove = new ArrayList<>();
        // this.cBox= new Checkbox(this., false);
        /* this.roomMates=roomMates; */

        this.panel.setLayout(new BorderLayout());
        this.panelSouth.setLayout(new FlowLayout());
        this.panel.add(BorderLayout.SOUTH, panelSouth);
        mainDisplay();

    }

    private void mainDisplay() {
        JButton btRefresh = new JButton("Spesa Finita");
        JButton btAdd = new JButton("Aggiungi");
        JButton btStampa = new JButton("Stampa Lista");
        final JFrame frame = new JFrame();

        this.panelSouth.add(btAdd);
        this.panelSouth.add(btRefresh);
        this.panelSouth.add(btStampa);
        
        if(this.listaCheck.isEmpty()){
            this.panel.add(new Label("LA TUA LISTA DELLA SPESA E' VUOTA"));
        }
        btAdd.addActionListener(e -> {
            this.displayAddItem();
        });

        btRefresh.addActionListener(e -> {

            for (Checkbox c : listaCheck) {
                if (c.getState()) {
                    this.listaCheckRemove.add(c);
                    // scrivi nel file ListaSpesaRimossa.txt -----> vedere che fare
                    this.listaCheck.remove(c);
                    this.panel.add(BorderLayout.CENTER, c);
                }

            }
        });
        
        btStampa.addActionListener(e->{
            //trasforma il txt in un pdf e te lo fa salvare sul pc dove vuoi
        });

        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        frame.setVisible(true);
        frame.pack();
    }

    private void displayAddItem() {
        JPanel panelAdd = new JPanel();
        JButton btOk = new JButton("Ok");
        JTextField textItem = new JTextField(15);
        JTextField textQuantity = new JTextField(3);
        final JFrame frame = new JFrame();
        panelAdd.setLayout(new GridLayout(3, 2));
        panelAdd.add(new Label("Cosa ti serve?", Label.RIGHT));
        panelAdd.add(BorderLayout.CENTER, textItem);
        panelAdd.add(new Label("Quantità:", Label.RIGHT));
        panelAdd.add(BorderLayout.CENTER, textQuantity);
        panelAdd.add(BorderLayout.SOUTH, btOk);

        btOk.addActionListener(e -> {
            this.listaCheck.add(new Checkbox(textItem.getText(), false));
            // scrivi nel file ListaSpesa.txt

        });

        frame.add(panelAdd);
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        frame.setVisible(true);
        frame.pack();

    }

    @Override
    public JPanel getPanel() {

        return this.panel;
    }

    public static void main(final String[] args) {

        new ShoppingListGUI();

    }

}
