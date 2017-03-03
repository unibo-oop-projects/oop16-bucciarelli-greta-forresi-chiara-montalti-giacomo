package it.unibo.coinquify.shoppinglist.view;

import java.awt.BorderLayout;
import java.awt.Checkbox;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Label;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import com.itextpdf.text.DocumentException;
import it.unibo.coinquify.home.PaneGUI;
import it.unibo.coinquify.shoppinglist.controller.ShoppingListController;
import it.unibo.coinquify.shoppinglist.controller.ShoppingListControllerImpl;
import it.unibo.coinquify.shoppinglist.model.Item;

public class ShoppingListGUI implements PaneGUI {

    private final JPanel panel;
    private final JPanel mainPanel;
    private final JPanel panelSouth;
    private Map<Checkbox, Integer> listaSpesa;
    private ShoppingListController controller;
    private File file;
    private Strategy strategy;

    public ShoppingListGUI() throws ClassNotFoundException, IOException {

        this.controller = new ShoppingListControllerImpl();
        this.panel = new JPanel();
        this.panelSouth = new JPanel();
        this.mainPanel = new JPanel();
        this.strategy = new StrategyImpl();
        this.listaSpesa = new HashMap<>();
        this.file = new File("res/stampashoppinglist.txt");
        this.panel.setLayout(new GridLayout(11, 2));
        this.panelSouth.setLayout(new FlowLayout());
        this.mainPanel.setLayout(new BorderLayout());
        this.mainPanel.add(BorderLayout.CENTER, panel);
        this.mainPanel.add(BorderLayout.SOUTH, panelSouth);
        this.mainPanel.setVisible(true);
        this.panelSouth.setVisible(true);
        this.mainDisplay();

    }

    private void mainDisplay() throws ClassNotFoundException, IOException {
        JButton btRefresh = new JButton("Refresh");
        JButton btAdd = new JButton("Aggiungi");
        JButton btStampa = new JButton("Salva Lista");
        JButton btReset = new JButton("Svuota Lista");
        this.panelSouth.add(btAdd);
        this.panelSouth.add(btRefresh);
        this.panelSouth.add(btStampa);
        this.panelSouth.add(btReset);

        btAdd.addActionListener(e -> {
            this.displayAddItem(Optional.empty());// TODO: risolvere la
                                                  // nullPoinyterEx
            this.refreshbt();

        });

        btReset.addActionListener(e -> {
            this.listaSpesa.clear();
            this.refreshbt();
        });

        btRefresh.addActionListener(e -> {
            this.refreshbt();
        });

        btStampa.addActionListener(e -> {
            try {
                this.strategy.createPDF(file);
            } catch (DocumentException e1) {

                JOptionPane.showMessageDialog(this.panel, "Errore: Creazione del PDF - DocumentException");
            } catch (IOException e2) {

                JOptionPane.showMessageDialog(this.panel, "Errore: Creazione del PDF - IOException");
            }
            this.refreshbt();
        });
    }

    private void displayAddItem(Optional<Item> item) {

        JPanel panelAdd = new JPanel();
        JPanel mainPanel = new JPanel();
        JPanel panelSouth = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.add(BorderLayout.CENTER, panelAdd);
        mainPanel.add(BorderLayout.SOUTH, panelSouth);
        JButton btOk = new JButton("Ok");
        final JFrame frame = new JFrame();
        panelAdd.setLayout(new GridLayout(2, 2));

        final JTextField textItem = new JTextField(15);
        if (item.isPresent()) {
            textItem.setText(item.get().getItem());
        }
        panelAdd.add(new JLabel("Cosa ti Serve?", Label.RIGHT));
        panelAdd.add(BorderLayout.CENTER, textItem);

        final JTextField textQuantity = new JTextField(3);
        if (item.isPresent()) {
            textQuantity.setText(item.get().getQuantity());
        }
        panelAdd.add(new JLabel("Quantità: ", Label.RIGHT));
        panelAdd.add(BorderLayout.CENTER, textQuantity);

        panelSouth.add(btOk);
        btOk.addActionListener(e -> {

            this.listaSpesa.put(new Checkbox(textItem.getText(), false), Integer.parseInt(textQuantity.getText()));
            // try{
            if (item.isPresent()) {
                this.controller.update(item.get(), textItem.getText(), textQuantity.getText());
            } else {
                this.controller.addItem(textItem.getText(), textQuantity.getText());
            }
            // }catch(Exception e5){
            // JOptionPane.showMessageDialog(this.panel, "Errore: Aggiunta del
            // nuovo elemento");
            // }
            // this.refreshbt(); TODO: quando risolverai il problema del
            // Optional.Empty decommenta questa
            frame.dispose();

        });

        frame.add(mainPanel);
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        frame.setVisible(true);
        frame.pack();

    }

    @Override
    public JPanel getPanel() {
        return this.mainPanel;
    }

    public void refreshbt() {
        this.panel.removeAll();
        this.strategy.refresh(listaSpesa);

        if (this.listaSpesa.isEmpty()) {
            this.panel.add(new Label("LA TUA LISTA DELLA SPESA E' VUOTA"));
        } else {
            for (Checkbox c : listaSpesa.keySet()) {
                this.panel.add(c);
                this.panel.add(new Label(String.valueOf(listaSpesa.get(c))));
            }
        }

        this.panel.repaint();
        this.panel.validate();
    }

    public void saveAll() throws IOException {
        this.controller.saveAll();
    }

}
