package it.unibo.coinquify.shoppinglist.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Label;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import com.itextpdf.text.DocumentException;

import it.unibo.coinquify.calendar.controller.CalendarController;
import it.unibo.coinquify.file.Constants;
import it.unibo.coinquify.file.ItemFile;
import it.unibo.coinquify.shoppinglist.controller.ShoppingListController;
import it.unibo.coinquify.shoppinglist.controller.ShoppingListControllerImpl;
import it.unibo.coinquify.shoppinglist.model.Item;
import it.unibo.coinquify.shoppinglist.model.ItemImpl;
import it.unibo.coinquify.utils.PaneGUI;

/**
 * GUI of ShoppingList.
 */
public class ShoppingListGUI implements PaneGUI {

    private final JPanel panel;
    private final JPanel mainPanel;
    private final JPanel panelSouth;
    private final JLabel labelTitle;
    private boolean flag;
    private Map<JCheckBox, Integer> listaSpesa;
    private List<Item> listaSpesaItem;

    private File filetxt;
    private Strategy strategy;
    private final ShoppingListController controller;

    /**
     * new ShoppingList GUI.
     */
    public ShoppingListGUI() throws ClassNotFoundException, IOException {

        this.panel = new JPanel();
        this.labelTitle = new JLabel("**LISTA DELLA SPESA**");
        this.panelSouth = new JPanel();
        this.mainPanel = new JPanel();
        this.listaSpesa = new HashMap<>();
        this.strategy = new StrategyImpl();
        this.flag = false;
        this.controller = new ShoppingListControllerImpl();

        this.filetxt = new File(Constants.SHOPPING_LIST);
        this.panel.setLayout(new GridLayout(listaSpesa.size(), 2));
        this.panel.setSize(800, 400);
        this.panelSouth.setLayout(new FlowLayout());
        this.mainPanel.setLayout(new BorderLayout());
        this.labelTitle.setHorizontalAlignment(JLabel.CENTER);
        this.mainPanel.add(BorderLayout.NORTH, labelTitle);
        this.mainPanel.add(BorderLayout.CENTER, panel);
        this.mainPanel.add(BorderLayout.SOUTH, panelSouth);
        this.mainPanel.setVisible(true);
        this.panelSouth.setVisible(true);

        if (ItemFile.read().isEmpty()) {
            this.listaSpesaItem = new ArrayList<>();

        } else {
            this.listaSpesaItem = new ArrayList<>(ItemFile.read());
            this.listaSpesa = new HashMap<>();
            for (Item i : listaSpesaItem) {
                this.listaSpesa.put(new JCheckBox(i.getItem()), Integer.parseInt(i.getQuantity()));
            }
        }

        this.mainDisplay();

    }

    /*
     * Main Display
     */
    private void mainDisplay() throws ClassNotFoundException, IOException {
        JButton btRefresh = new JButton("Aggiorna Lista");
        JButton btAdd = new JButton("Aggiungi");
        JButton btStampa = new JButton("Salva Lista");
        JButton btReset = new JButton("Svuota Lista");
        this.panelSouth.add(btAdd);
        this.panelSouth.add(btRefresh);
        this.panelSouth.add(btStampa);
        this.panelSouth.add(btReset);
        this.refreshbt();

        btAdd.addActionListener(e -> {
            this.displayAddItem();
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
                this.strategy.createPDF();
                JOptionPane.showMessageDialog(this.panel, "FILE PDF CREATO NELLA TUA HOME");
            } catch (DocumentException e1) {
                JOptionPane.showMessageDialog(this.panel, "Errore: Creazione del PDF - DocumentException");
                e1.printStackTrace();
            } catch (IOException e2) {
                JOptionPane.showMessageDialog(this.panel, "Errore: Creazione del PDF - IOException");
                e2.printStackTrace();
            }
            this.refreshbt();

        });

    }

    /*
     * Display for Add an Element in the List
     */
    private void displayAddItem() {

        JPanel panelAdd = new JPanel();
        JPanel mainPanel = new JPanel();
        JPanel panelSouth = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.add(BorderLayout.CENTER, panelAdd);
        mainPanel.add(BorderLayout.SOUTH, panelSouth);
        JButton btOk = new JButton("Ok");
        final JFrame frame = new JFrame("Aggiungi un Elemento");
        panelAdd.setLayout(new GridLayout(2, 2));

        final JTextField textItem = new JTextField(15);
        panelAdd.add(new JLabel("Cosa ti Serve?", Label.RIGHT));
        panelAdd.add(BorderLayout.CENTER, textItem);

        final JTextField textQuantity = new JTextField(3);
        panelAdd.add(new JLabel("Quantità: ", Label.RIGHT));
        panelAdd.add(BorderLayout.CENTER, textQuantity);
        panelSouth.add(btOk);

        btOk.addActionListener(e -> {

            try {
                int i = 0;
                JCheckBox c = new JCheckBox(textItem.getText(), false);
                Set<JCheckBox> tmp = new HashSet<>(this.listaSpesa.keySet());
                for (JCheckBox o : tmp) {
                    if (o.getText() == c.getText()) {
                        flag = true;
                    }
                }

                if (Integer.parseInt(textQuantity.getText()) < 0) {
                    JOptionPane.showMessageDialog(this.panel,
                            "Errore: l'elemento è già presente nella lista, Riprova.");
                    frame.dispose();
                } else if (flag) {
                    JOptionPane.showMessageDialog(this.panel, "Errore: Quantità minore di zero, Riprova.");
                    frame.dispose();
                } else {
                    // JCheckBox c = new JCheckBox(textItem.getText(), false);
                    i = Integer.parseInt(textQuantity.getText());
                    this.listaSpesa.put(c, i);
                    this.listaSpesaItem.add(new ItemImpl(textItem.getText(), textQuantity.getText()));
                    System.out.println(listaSpesa.toString());
                }

            } catch (Exception e6) {
                JOptionPane.showMessageDialog(this.panel, "Errore: Elemento NON corretto, Riprova.");
            }

            this.refreshbt();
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

    /*
     * refresh the Panel with the elements
     */
    public void refreshbt() {

        this.panel.removeAll();
        this.strategy.refresh(listaSpesa, listaSpesaItem);

        if (this.listaSpesa.isEmpty()) {
            this.panel.add(new Label("LA TUA LISTA DELLA SPESA E' VUOTA"));

        } else {
            for (JCheckBox c : listaSpesa.keySet()) {
                this.panel.add(c);
                this.panel.add(new Label(String.valueOf(listaSpesa.get(c)), Label.LEFT));
            }
        }

        this.panel.repaint();
        this.panel.validate();

        ItemFile.write(listaSpesaItem);
    }
    
    public void saveAll() throws IOException {
        this.controller.saveAll();
    }

    @Override
    public String getName() {
        return "Lista della spesa";
    }

}
