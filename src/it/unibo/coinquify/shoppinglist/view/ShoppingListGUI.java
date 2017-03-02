package it.unibo.coinquify.shoppinglist.view;

import java.awt.BorderLayout;
import java.awt.Checkbox;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Label;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import com.itextpdf.text.DocumentException;

import it.unibo.coinquify.home.PaneGUI;
import it.unibo.coinquify.shoppinglist.controller.ShoppingListController;
import it.unibo.coinquify.shoppinglist.model.Item;

public class ShoppingListGUI implements PaneGUI {

    private final JPanel panel;
    private final JPanel mainPanel;
    // private final JPanel panelSouth;
    private Map<Checkbox, Integer> listaSpesa;
    private ShoppingListController controller;
    private File file;
    private Strategy strategy;

    public ShoppingListGUI() {

        this.panel = new JPanel();
        this.mainPanel = new JPanel();
        this.strategy = new StrategyImpl();
        this.listaSpesa = new HashMap<>();
        this.file = new File("res/stampashoppinglist.txt");
        this.panel.setLayout(new GridBagLayout());
        this.mainPanel.setLayout(new GridLayout(5, 0, 0, 0));
        this.panel.setSize(300, 200);
        this.mainPanel.add(panel);
        this.mainPanel.setVisible(true);
        this.mainDisplay();

    }

    private void mainDisplay() {
        JButton btRefresh = new JButton("Refresh");
        JButton btAdd = new JButton("Aggiungi");
        JButton btStampa = new JButton("Salva Lista");
        JButton btReset = new JButton("Svuota Lista");
        this.mainPanel.add(btAdd);
        this.mainPanel.add(btRefresh);
        this.mainPanel.add(btStampa);
        this.mainPanel.add(btReset);
        
        btAdd.addActionListener(e -> {
            this.displayAddItem(Optional.empty()); //TODO: risolvere la NullPointerException
        });
        
        btReset.addActionListener(e->{
            this.listaSpesa.clear();
        });

        btRefresh.addActionListener(e -> {

            this.panel.removeAll();
            this.strategy.refresh(listaSpesa);
            if (this.listaSpesa.isEmpty()) {
                this.panel.add(new Label("LA TUA LISTA DELLA SPESA E' VUOTA"));
            }
            for (Checkbox c : listaSpesa.keySet()) {
                this.panel.add(c);
                this.panel.add(new Label(String.valueOf(listaSpesa.get(c))));

            }

            this.panel.repaint();
            this.panel.validate();
        });

        btStampa.addActionListener(e -> {
            try {
                this.strategy.createPDF(file);
            } catch (DocumentException e1) {
                // TODO Auto-generated catch block
                JOptionPane.showMessageDialog(this.panel, "Errore: Creazione del PDF - DocumentException");
            }catch ( IOException e2){
                // TODO Auto-generated catch block
                JOptionPane.showMessageDialog(this.panel, "Errore: Creazione del PDF - IOException");
            }

        });
    }

    private void displayAddItem(Optional<Item> item) {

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

        if (item.isPresent()) {
            textItem.setText(item.get().getItem());
            textQuantity.setText(item.get().getQuantity());
        }
//        }else{
//            final JLabel textProdLabel = new JLabel("Prodotto " + textItem.getText());
//            final JLabel textQuantityLabel = new JLabel("Quantità " + textQuantity.getText());
//            panel.add(textProdLabel);
//         //   panel.add(textQuantityLabel);
//        }

        btOk.addActionListener(e -> {

            this.listaSpesa.put(new Checkbox(textItem.getText(), false), Integer.parseInt(textQuantity.getText()));
           
            if (item.isPresent()) {
                this.controller.update(item.get(), textItem.getText(), textQuantity.getText());
            } else {
                this.controller.addItem(textItem.getText(), textQuantity.getText());
            }
           
            frame.dispose();

        });

        frame.add(panelAdd);
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        frame.setVisible(true);
        frame.pack();

    }

    @Override
    public JPanel getPanel() {

        return this.mainPanel;
    }

    public void saveAll() throws IOException {
        this.controller.saveAll();
    }

}
