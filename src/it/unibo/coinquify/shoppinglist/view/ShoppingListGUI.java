package it.unibo.coinquify.shoppinglist.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Label;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import com.itextpdf.text.DocumentException;

import it.unibo.coinquify.file.FilePathsConstants;
import it.unibo.coinquify.file.ItemFile;
import it.unibo.coinquify.shoppinglist.controller.ShoppingListController;
import it.unibo.coinquify.shoppinglist.controller.ShoppingListControllerImpl;
import it.unibo.coinquify.shoppinglist.model.Item;
import it.unibo.coinquify.utils.PaneGUI;

/**
 * GUI of ShoppingList.
 */
public class ShoppingListGUI implements PaneGUI {

    private final JPanel panel;
    private final JPanel mainPanel;
    private final JPanel panelSouth;
    private final JLabel labelTitle;
    private Map<JCheckBox, Integer> listaSpesa;
    private ShoppingListController controller;
    private File file;
    private File filetxt;
    private Strategy strategy;

    /**
     * new ShoppingList GUI.
     */
    public ShoppingListGUI() throws ClassNotFoundException, IOException {

        this.controller = new ShoppingListControllerImpl();
        this.panel = new JPanel();
        this.labelTitle = new JLabel("**LISTA DELLA SPESA**");
        this.panelSouth = new JPanel();
        this.mainPanel = new JPanel();
        this.strategy = new StrategyImpl();

        this.listaSpesa = new HashMap<>();
        this.file = new File("");
        this.filetxt = new File(FilePathsConstants.SHOPPING_LIST);
        this.panel.setLayout(new GridLayout(listaSpesa.size(), 2));
        this.panelSouth.setLayout(new FlowLayout());
        this.mainPanel.setLayout(new BorderLayout());
        this.labelTitle.setHorizontalAlignment(JLabel.CENTER);
        this.mainPanel.add(BorderLayout.NORTH, labelTitle);
        this.mainPanel.add(BorderLayout.CENTER, panel);
        this.mainPanel.add(BorderLayout.SOUTH, panelSouth);
        this.mainPanel.setVisible(true);
        this.panelSouth.setVisible(true);

        if (ItemFile.read(filetxt).isEmpty()) {
            this.listaSpesa = new HashMap<>();
        } else {
            this.listaSpesa = new HashMap<>(ItemFile.read(filetxt));
        }
        this.mainDisplay();

    }

    /*
     * Main DIsplay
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
            this.displayAddItem(Optional.empty());
            this.refreshbt();

        });

        btReset.addActionListener(e -> {
            this.listaSpesa.clear();
            this.file.delete();
            try {
                ItemFile.writeItems(controller.getItems());
            } catch (IOException e1) {

                e1.printStackTrace();
            }
            this.refreshbt();

        });

        btRefresh.addActionListener(e -> {
            this.refreshbt();

        });

        btStampa.addActionListener(e -> {
            try {
                this.strategy.createPDF(filetxt);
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
    private void displayAddItem(Optional<Item> item) {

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
            try {
                JCheckBox c = new JCheckBox(textItem.getText(), false);
                int i = Integer.parseInt(textQuantity.getText());
                this.listaSpesa.put(c, i); // aggiunta alla mappa
            } catch (Exception e6) {
                JOptionPane.showMessageDialog(this.panel, "Errore: Elemento NON corretto, Riprova.");
            }

            try {
                if (item.isPresent()) { // aggiunta al file
                    this.controller.update(item.get(), textItem.getText(), textQuantity.getText());
                } else {
                    this.controller.addItem(textItem.getText(), textQuantity.getText());
                }
            } catch (Exception e5) {
                JOptionPane.showMessageDialog(this.panel, "Errore: Aggiunta del nuovo elemento");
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
    public void refreshbt() { // aggiorna il pannello secondo la mappa
        this.panel.removeAll();
        this.strategy.refresh(listaSpesa, controller);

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

        ItemFile.write(listaSpesa, filetxt);
    }

    public void saveAll() throws IOException {
        this.controller.saveAll();
    }

    @Override
    public String getName() {
        return "Lista della spesa";
    }

}
