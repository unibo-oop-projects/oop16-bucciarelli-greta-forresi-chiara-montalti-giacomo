package it.unibo.coinquify.shoppinglist.view;

import java.awt.BorderLayout;
import java.awt.Checkbox;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Label;
import java.io.File;
//import java.awt.Window;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

import it.unibo.coinquify.home.PaneGUI;
import it.unibo.coinquify.shoppinglist.controller.ShoppingListController;

public class ShoppingListGUI implements PaneGUI {
    private final JPanel panel;
    private final JPanel panelSouth;
    private final List<Checkbox> listaCheck;
    private ShoppingListController controller;
    private File file;
    private Strategy strategy;

    /* private final Set<RoomMate> roomMates; */

    public ShoppingListGUI() {

        this.panel = new JPanel();
        this.panelSouth = new JPanel();
        this.strategy= new StrategyImpl();
        this.listaCheck = new ArrayList<>();
        this.file = new File("res/stampashoppinglist.txt");
        this.panel.setLayout(new BorderLayout());
        this.panelSouth.setLayout(new FlowLayout());
        this.panel.add(BorderLayout.SOUTH, panelSouth);
        mainDisplay();

    }

    private void mainDisplay() {
        JButton btRefresh = new JButton("Refresh");
        JButton btAdd = new JButton("Aggiungi");
        JButton btStampa = new JButton("Salva Lista");
        

        this.panelSouth.add(btAdd);
        this.panelSouth.add(btRefresh);
        this.panelSouth.add(btStampa);

        if (this.listaCheck.isEmpty()) {
            this.panel.add(new Label("LA TUA LISTA DELLA SPESA E' VUOTA"));
        }
        btAdd.addActionListener(e -> {
            this.displayAddItem();
        });

        btRefresh.addActionListener(e -> {
            
            this.strategy.refresh(listaCheck);
        });

        btStampa.addActionListener(e -> {
            this.strategy.createPDF(file);

        });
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
            
            
            this.panel.repaint();
            this.panel.validate();
            frame.setVisible(false);
            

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

    public void saveAll() throws IOException {
        this.controller.saveAll();
    }

}
