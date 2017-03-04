package it.unibo.coinquify.telephoneboook;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.plaf.OptionPaneUI;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.text.html.Option;

import org.jdesktop.swingx.JXDatePicker;
import org.jdesktop.swingx.JXTable;
import org.jdesktop.swingx.JXTableHeader;

import it.unibo.coinquify.utils.PaneGUI;

public class TelephoneBookGUI implements PaneGUI {
    private JPanel panel;
    private TelephoneBook model;

    public static final int NUMOFCHARACTER = 15; // TODO CHIARA GUARDA QUA
                                                 // LALALALALALALALALALALALALA(LAND)

    public TelephoneBookGUI() throws ClassNotFoundException, IOException {
        this.panel = new JPanel();
        this.model = new TelephoneBookImpl();

        // Setting the layout of main panel
        this.panel.setLayout(new GridLayout(3, 1));

        // Adding searchbox
        JPanel temp = new JPanel();
        JButton search = new JButton("Cerca");
        JTextField stringToSearch = new JTextField(20);
        temp.add(new JLabel("Omnisearch:"));
        temp.add(stringToSearch);
        temp.add(search);
        search.addActionListener(e -> {
            this.viewContacts(this.model.getContacts(stringToSearch.getText()));
        }); // TODO add combobox implementation
        this.panel.add(temp);

        // Create buttons
        temp = new JPanel(new GridLayout(1, 6));
        JButton addNew = new JButton("Aggiungi Nuovo Contatto");
        addNew.addActionListener(e -> {
            this.addNewContact();
        });
        temp.add(addNew);

        JButton viewAll = new JButton("Visualizza Tutti i contatti");
        viewAll.addActionListener(e -> {
            this.viewContacts(this.model.getContacts(null)); // TODO
                                                             // il
                                                             // null
                                                             // non
                                                             // va
                                                             // molto
                                                             // bene
        });
        temp.add(viewAll);
        this.panel.add(temp);

        temp = new JPanel();
        temp.setLayout(new GridLayout(1, 3));

        JButton utils = new JButton("Numeri Utili");
        utils.addActionListener(e -> {
            this.viewContacts(this.model.getUtils());

        });
        temp.add(utils);

        JButton findDuplucates = new JButton("Ricerca duplicati");
        findDuplucates.addActionListener(e -> {
            this.viewContacts(this.model.findDuplicates());
        });
        temp.add(findDuplucates);

        this.panel.add(temp);
    }

    private void addNewContact() {
        JFrame frameNewContact = new JFrame();
        JPanel mainJp = new JPanel();
        mainJp.setLayout(new BorderLayout());

        JPanel jp = new JPanel();
        jp.setLayout(new GridLayout(9, 2));

        mainJp.add(jp, BorderLayout.CENTER);

        frameNewContact.add(mainJp);

        jp.add(new JLabel("Nome: "));
        JTextField name = new JTextField(4);
        jp.add(name);

        jp.add(new JLabel("Cognome: "));
        JTextField surname = new JTextField(4);
        jp.add(surname);

        jp.add(new JLabel("Numero telefonico: "));
        JTextField phoneNumber = new JTextField(4);
        // TODO impostare lunghezza massima
        jp.add(phoneNumber);

        jp.add(new JLabel("Indirizzo: "));
        JTextField address = new JTextField(4);
        jp.add(address);

        final JXDatePicker birthday = new JXDatePicker();
        birthday.getEditor().setText("\n");
        birthday.setDate(Calendar.getInstance().getTime()); // TODO Impostare
                                                            // per bene, al
                                                            // massimo cambiare
                                                            // tipo

        jp.add(new JLabel("Data di Nascita: "));
        jp.add(birthday);

        jp.add(new JLabel("Email: "));
        JTextField email = new JTextField(4);
        jp.add(email);

        jp.add(new JLabel("Codice Fiscale: "));
        JTextField fiscalCode = new JTextField(4);
        // TODO impostare numero massimo di caratteri
        jp.add(fiscalCode);

        jp.add(new JLabel("Numero di Casa: "));
        JTextField homePhoneNumber = new JTextField(4);
        // TODO impostare lunghezza massima
        jp.add(homePhoneNumber);

        jp.add(new JLabel("Numero del Lavoro: "));
        JTextField workPhoneNumber = new JTextField(4);
        // TODO impostare lunghezza massima
        jp.add(workPhoneNumber);

        JButton addContact = new JButton("Aggiungi");
        addContact.addActionListener(e -> {
            try {
                this.model.addContact(new ContactImpl(name.getText(), surname.getText(), fiscalCode.getText(),
                        phoneNumber.getText(), birthday.getDate(), address.getText(), email.getText(),
                        homePhoneNumber.getText(), workPhoneNumber.getText()));
            } catch (IOException e1) {
                // TODO Auto-generated catch block o errore di inserimento
                // tramite frame
                e1.printStackTrace();
            }
            // TODO Finestra di "Inserito!"
            frameNewContact.dispose();
        });

        mainJp.add(addContact, BorderLayout.SOUTH);
        frameNewContact.pack();
        frameNewContact.setVisible(true);
    }

    public void viewContacts(final List<Contact> list) {
        JFrame jf = new JFrame();
        JPanel mainJPanel = new JPanel(new BorderLayout());
        JPanel jp = new JPanel();

        mainJPanel.add(jp, BorderLayout.CENTER);
        jf.add(mainJPanel);

        String[] obj = { "Nome", "Cognome", "Codice Fiscale", "Numero di Telefono", "Data di Nascita",
                "Indirizzo di Casa", "Email", "Numero di Casa", "Numero di lavoro", "Modifica", "Elimina" };

        DefaultTableModel tableModel = new DefaultTableModel(obj, 0) {
            public boolean isCellEditable(int row, int column) {
                if (column > 8) {
                    return true;
                } else {
                    return false;
                }
            }
        };

        JXTable table = new JXTable(tableModel);

        for (Contact contact : list) {
            JButton edit = new JButton("Modifica");
            edit.addActionListener(e -> {
                editContact(contact);
            });
            Object[] contactObj = { contact.getName(), contact.getSurname(), contact.getSurname(),
                    contact.getPhoneNumber(), this.adjustDate(contact.getBirthDay()), contact.getAddress(),
                    contact.getEmail(), contact.getHomePhoneNumber(), contact.getWorkPhoneNumber() };
            // TODO Aggiungi modifica ed elimina
            tableModel.addRow(contactObj);
        }
        JScrollPane pane = new JScrollPane(table);
        table.packAll();
        jp.add(pane);
        
        jp = new JPanel();
        mainJPanel.add(jp,BorderLayout.SOUTH);
        JButton exportCSV = new JButton("Esporta in CSV");
        exportCSV.addActionListener(e->{
            this.model.saveCSV(list);
        });
        jp.add(exportCSV);
        
        JButton closeWindow = new JButton("Chiudi");
        closeWindow.addActionListener(e->{
            jf.dispose();
        });
        jp.add(closeWindow);
        
        jf.pack();
        jf.setVisible(true);
    }

    private String adjustDate(final Date toAdjust) {
        SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
        return formatter.format(toAdjust);
    }

    private void editContact(Contact toEdit) {
        JFrame jf = new JFrame();
        JPanel jp = new JPanel();
        JPanel mainJp = new JPanel();

        mainJp.setLayout(new BorderLayout());
        jp.setLayout(new GridLayout(9, 2));
        jf.add(mainJp);

        mainJp.add(jp, BorderLayout.CENTER);

        jp.add(new JLabel("Nome: "));
        JTextField name = new JTextField(4);
        name.setText(toEdit.getName());
        jp.add(name);

        jp.add(new JLabel("Cognome: "));
        JTextField surname = new JTextField(4);
        surname.setText(toEdit.getSurname());
        jp.add(surname);

        jf.pack();
        jp.setVisible(true);
    }

    public TelephoneBook getModel() {
        return this.model;
    }

    @Override
    public JPanel getPanel() {
        return this.panel;
    }

}
