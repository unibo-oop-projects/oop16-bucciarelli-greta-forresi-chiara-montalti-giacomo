package it.unibo.coinquify.telephoneboook;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import it.unibo.coinquify.utils.PaneGUI;

public class TelephoneBookGUI implements PaneGUI{
    private JPanel panel;
    private TelephoneBook model;
    private JButton addNew;
    
    
    public TelephoneBookGUI() {
        // TODO Auto-generated constructor stub
        this.panel = new JPanel();
        this.model = new TelephoneBookImpl();
        
        this.panel.setLayout(new GridLayout(7,0,0,5));
        
        JPanel temp = new JPanel();
        temp.add(new JLabel("Omnisearch:"));
        temp.add(new JTextField(20));
        temp.add(new JButton("Cerca"));
        
        this.panel.add(temp);
        
        this.panel.add(new JButton("Aggiungi Nuovo Contatto"));
        
        this.panel.add(new JButton("Visualizza Tutti i contatti"));

        this.panel.add(new JButton("Numeri Utili"));

        this.panel.add(new JButton("Ricerca duplicati"));

        this.panel.add(new JButton("Esporta tutti i contatti in CSV"));

        this.panel.add(new JButton("Recapiti dei coinquilini"));

    }
    
    @Override
    public JPanel getPanel() {
        //TODO temporary return, first create PhoneBook, next commit
        return this.panel;
    }

}
