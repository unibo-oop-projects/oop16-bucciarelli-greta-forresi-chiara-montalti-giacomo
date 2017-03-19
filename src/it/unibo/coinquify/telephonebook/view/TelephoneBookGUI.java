package it.unibo.coinquify.telephonebook.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Properties;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import org.jdatepicker.impl.JDatePanelImpl;
import org.jdatepicker.impl.JDatePickerImpl;
import org.jdatepicker.impl.UtilDateModel;
import org.jdesktop.swingx.JXTable;

import it.unibo.coinquify.file.PhoneBookFile;
import it.unibo.coinquify.telephonebook.controller.TelephoneBookController;
import it.unibo.coinquify.telephonebook.controller.TelephoneBookControllerImpl;
import it.unibo.coinquify.telephonebook.model.Contact;
import it.unibo.coinquify.telephonebook.model.ContactImpl;
import it.unibo.coinquify.utils.ButtonColumn;
import it.unibo.coinquify.utils.DateLabelFormatter;
import it.unibo.coinquify.utils.JTextFieldLimit;
import it.unibo.coinquify.utils.Messages;
import it.unibo.coinquify.utils.PaneGUI;
import it.unibo.coinquify.utils.PhoneNumberPresentException;
import it.unibo.coinquify.utils.PhoneUtils;

/**
 * GUI manager for Phonebook.
 *
 */
public class TelephoneBookGUI implements PaneGUI {

    private JPanel panel;
    private TelephoneBookController controller;
    private DateLabelFormatter formatter;
    private static final int NUMBEROFFIELD = 9;
    private static final int NUMBEROFCOLUMN = 2;
    private static final int WIDTHOFSEARCHBAR = 20;
    private static final int MODIFYBUTTONPOSITIONINDEX = NUMBEROFFIELD;
    private static final int DELETEBUTTONPOSITIONINDEX = MODIFYBUTTONPOSITIONINDEX + 1;
    private JFrame frameViewResults;
    private JFrame frameManageContact;

    /**
     * Costruct a new GUI manager for Phonebook.
     * 
     * @throws ClassNotFoundException
     *             if application can't load definition for Contact
     * @throws IOException
     *             if there's some problem with saving of PhoneBook
     */
    public TelephoneBookGUI() throws ClassNotFoundException, IOException {
        this.panel = new JPanel();
        this.formatter = new DateLabelFormatter();
        this.controller = new TelephoneBookControllerImpl(this.formatter.getDateFormatter());

        // Setting the layout of main panel
        this.panel.setLayout(new GridLayout(2, 1));

        // Adding searchbox
        JPanel temporaryPanel = new JPanel();
        final JButton searchBtn = new JButton("Cerca");
        final JTextField searchTxtFld = new JTextField(WIDTHOFSEARCHBAR);
        final JButton clearBtn = new JButton("Resetta");
        temporaryPanel.add(new JLabel("Omnisearch:"));
        temporaryPanel.add(searchTxtFld);
        temporaryPanel.add(searchBtn);
        temporaryPanel.add(clearBtn);

        // Setting action listener for search button
        searchBtn.addActionListener(e -> {
            try {
                viewContacts(searchTxtFld.getText());
            } catch (ParseException e1) {
                JOptionPane.showMessageDialog(panel, "Problema con la data!");
            }
        });

        // Setting action listener for "clear" button
        clearBtn.addActionListener(e -> {
            searchTxtFld.setText("");
        });

        // Adding panel for searching to mainpanel
        this.panel.add(temporaryPanel);

        // Create new Panel for buttons
        temporaryPanel = new JPanel(new FlowLayout());

        // Add Button to create a new contact
        final JButton addNew = new JButton("Aggiungi Nuovo Contatto");
        addNew.addActionListener(e -> {
            try {
                this.manageContact(Optional.empty());
            } catch (ParseException e1) {
                // TODO Perchè ci va?
                e1.printStackTrace();
            }
        });
        temporaryPanel.add(addNew);

        // Add button to list all contacts
        final JButton viewAll = new JButton("Visualizza Tutti i contatti");
        viewAll.addActionListener(e -> {
            try {
                this.viewContacts(null);
            } catch (ParseException e1) {
                // TODO Auto-generated catch block
                JOptionPane.showMessageDialog(panel, "Problema con il parsing della data!");
            }
        });
        temporaryPanel.add(viewAll);

        this.panel.add(temporaryPanel);
    }

    private void manageContact(final Optional<Contact> contactToEdit) throws ParseException {
        this.frameManageContact = new JFrame();

        final JPanel mainJp = new JPanel();
        mainJp.setLayout(new BorderLayout());

        final JPanel jpRowsOfTextBox = new JPanel();
        jpRowsOfTextBox.setLayout(new GridLayout(NUMBEROFFIELD, NUMBEROFCOLUMN));

        mainJp.add(jpRowsOfTextBox, BorderLayout.CENTER);

        this.frameManageContact.add(mainJp);

        jpRowsOfTextBox.add(new JLabel("Nome: "));
        final JTextField name = new JTextField(4);
        jpRowsOfTextBox.add(name);

        jpRowsOfTextBox.add(new JLabel("Cognome: "));
        final JTextField surname = new JTextField(4);
        jpRowsOfTextBox.add(surname);

        jpRowsOfTextBox.add(new JLabel("Numero telefonico: "));
        final JTextField phoneNumber = PhoneUtils.getPhoneNumberJTextField();
        jpRowsOfTextBox.add(phoneNumber);

        jpRowsOfTextBox.add(new JLabel("Indirizzo: "));
        final JTextField address = new JTextField(4);
        jpRowsOfTextBox.add(address);

        final Properties p = new Properties();
        p.put("text.today", "Oggi");
        p.put("text.month", "Mese");
        p.put("text.year", "Anno");
        Locale.setDefault(Messages.getMessages().getCurrentLocale());
        final UtilDateModel model = new UtilDateModel();
        final JDatePanelImpl datePanel = new JDatePanelImpl(model, p);
        final JDatePickerImpl birthday = new JDatePickerImpl(datePanel, this.formatter);
        jpRowsOfTextBox.add(new JLabel("Data di Nascita: "));
        jpRowsOfTextBox.add(birthday);
        // TODO probabilmente se modificare è da fare prima

        jpRowsOfTextBox.add(new JLabel("Email: "));
        final JTextField email = new JTextField(4);
        jpRowsOfTextBox.add(email);

        jpRowsOfTextBox.add(new JLabel("Codice Fiscale: "));
        final JTextField fiscalCode = new JTextField(4);
        fiscalCode.setDocument(new JTextFieldLimit(16)); // To limit the number
                                                         // of characterss
        jpRowsOfTextBox.add(fiscalCode);

        jpRowsOfTextBox.add(new JLabel("Numero di Casa: "));
        final JTextField homePhoneNumber = PhoneUtils.getPhoneNumberJTextField();
        jpRowsOfTextBox.add(homePhoneNumber);

        jpRowsOfTextBox.add(new JLabel("Numero del Lavoro: "));
        final JTextField workPhoneNumber = PhoneUtils.getPhoneNumberJTextField();
        jpRowsOfTextBox.add(workPhoneNumber);

        final JButton manageContact = new JButton("");
        mainJp.add(manageContact, BorderLayout.SOUTH);

        if (contactToEdit.isPresent()) {
            this.frameManageContact.setTitle("Modifica Contatto");

            final Contact cntct = contactToEdit.get();

            name.setText(cntct.getName());
            surname.setText(cntct.getSurname());
            phoneNumber.setText(cntct.getPhoneNumber());
            address.setText(cntct.getAddress());

            if (cntct.getBirthday().isPresent()) {
                model.setValue(cntct.getBirthday().get());
                model.setSelected(true);
            }
            email.setText(contactToEdit.get().getEmail());
            fiscalCode.setText(contactToEdit.get().getFiscalCode());
            homePhoneNumber.setText(contactToEdit.get().getHomePhoneNumber());
            workPhoneNumber.setText(contactToEdit.get().getWorkPhoneNumber());

            manageContact.setText("Modifica");
            manageContact.addActionListener(e -> {
                try {
                    Optional<Date> birthdayDate = this.controller.makeDate(birthday.getJFormattedTextField().getText());

                    this.controller.editContact(cntct, name.getText(), surname.getText(), fiscalCode.getText(),
                            phoneNumber.getText(), birthdayDate, address.getText(), email.getText(),
                            homePhoneNumber.getText(), workPhoneNumber.getText());

                    JOptionPane.showMessageDialog(this.frameManageContact, "Contatto correttamente modificato!");
                    this.frameManageContact.dispose();
                } catch (ParseException e1) {
                    JOptionPane.showMessageDialog(this.frameManageContact, "Errore nella la data inserita!");
                    e1.printStackTrace();
                } catch (IllegalArgumentException e2) {
                    JOptionPane.showMessageDialog(this.frameManageContact, "Errore nei parametri passati in intput!");
                }
            });
        } else {
            this.frameManageContact.setTitle("Aggiungi nuovo contatto");
            manageContact.setText("Aggiungi");
            manageContact.addActionListener(e -> {
                try {
                    Optional<Date> birthdayDate = this.controller.makeDate(birthday.getJFormattedTextField().getText());

                    this.controller.addContact(new ContactImpl(name.getText(), surname.getText(), fiscalCode.getText(),
                            phoneNumber.getText(), birthdayDate, address.getText(), email.getText(),
                            homePhoneNumber.getText(), workPhoneNumber.getText()));

                    JOptionPane.showMessageDialog(this.frameManageContact, "Contatto inserito!");
                    this.frameManageContact.dispose();
                } catch (PhoneNumberPresentException e1) {
                    JOptionPane.showMessageDialog(this.frameManageContact,
                            "Attenzione, questo numero è già presente in rubrica!");
                } catch (IllegalArgumentException e1) {
                    JOptionPane.showMessageDialog(this.frameManageContact,
                            "Inserisci almeno nome, cognome e numero di telefono!");
                } catch (IOException e1) {
                    JOptionPane.showMessageDialog(this.frameManageContact, "Errore nell'inserimento della persona!");
                } catch (ParseException e1) {
                    JOptionPane.showMessageDialog(this.frameManageContact, "Errore nella la data inserita!");
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
            });
        }
        this.frameManageContact.pack();
        this.frameManageContact.setVisible(true);
    }

    private void viewContacts(final String stringToSearch) throws ParseException {
        this.frameViewResults = new JFrame();
        final JPanel mainJPanel = new JPanel(new BorderLayout());
        JPanel temporaryPanel = new JPanel();
        JXTable table = null;
        final List<Contact> list = this.controller.getContacts(stringToSearch);

        // List of arguments for CSV saving
        final List<String> listOfArguments = PhoneUtils.getArrayOfFields();

        // List of title to view in "search contact table"
        final List<String> obj = PhoneUtils.getArrayOfFields();
        obj.addAll(
                Arrays.asList(Messages.getMessages().getString("UPDATE"), Messages.getMessages().getString("DELETE")));

        this.frameViewResults.setTitle("Ricerca in rubrica");

        // If there's no contact that match stringToSearch
        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(frameViewResults, "Nessun contatto trovato!");
            this.frameViewResults.dispose();
        } else {
            mainJPanel.add(new JLabel("Corrispondenze trovate: " + list.size()), BorderLayout.NORTH);
            mainJPanel.add(temporaryPanel, BorderLayout.CENTER);
            this.frameViewResults.add(mainJPanel);
            table = makeTableFromString(obj, list);
            JScrollPane pane = new JScrollPane(table);
            table.packAll();
            temporaryPanel.add(pane);
            temporaryPanel = new JPanel();
            mainJPanel.add(temporaryPanel, BorderLayout.SOUTH);
            JButton exportCSV = new JButton("Esporta in CSV");
            exportCSV.addActionListener(e -> {
                try {
                    JFileChooser c = new JFileChooser();
                    // Demonstrate "Save" dialog:
                    c.setSelectedFile(new File("contacts.csv"));
                    int rVal = c.showSaveDialog(this.frameViewResults);
                    if (rVal == JFileChooser.APPROVE_OPTION) {
                        this.controller.saveCSV(
                                c.getCurrentDirectory() + File.separator + c.getSelectedFile().getName(),
                                listOfArguments, list);
                        JOptionPane.showMessageDialog(this.frameViewResults, "Salvataggio Riuscito.");
                    }
                } catch (IllegalArgumentException e1) {
                    JOptionPane.showMessageDialog(this.frameViewResults, "Argomenti invalidi!");
                } catch (IOException e1) {
                    JOptionPane.showMessageDialog(this.frameViewResults, "Impossibile salvare il file!");
                }
            });
            temporaryPanel.add(exportCSV);

            JButton closeWindow = new JButton("Chiudi");
            closeWindow.addActionListener(e -> {
                this.frameViewResults.dispose();
            });
            temporaryPanel.add(closeWindow);

            this.frameViewResults.pack();
            this.frameViewResults.setVisible(true);

        }

    }

    private Object[] makeRowFromContact(final Contact contact) {
        String birthday;

        if (contact.getBirthday().isPresent()) {
            birthday = this.controller.makeStringFromDate(contact.getBirthday().get());
        } else {
            birthday = "";
        }

        Object[] temp = { contact.getName(), contact.getSurname(), contact.getFiscalCode(), contact.getPhoneNumber(),
                birthday, contact.getAddress(), contact.getEmail(), contact.getHomePhoneNumber(),
                contact.getWorkPhoneNumber(), "Modifica", "Elimina" };
        return temp;
    }

    private JXTable makeTableFromString(final List<String> obj, final List<Contact> list) {

        // Create Model for table
        final DefaultTableModel tableModel = new DefaultTableModel(obj.toArray(), 0) {
            private static final long serialVersionUID = 1949938022433138295L;

            public boolean isCellEditable(final int row, final int column) {
                return column == MODIFYBUTTONPOSITIONINDEX || column == DELETEBUTTONPOSITIONINDEX;
            }
        };
        final JXTable table = new JXTable(tableModel);

        // Adding all contact to jtable
        for (final Contact contact : list) {

            // Create Modify button and action
            final Action modifyContact = new AbstractAction() {
                private static final long serialVersionUID = 1L;

                @Override
                public void actionPerformed(final ActionEvent arg0) {

                    int parsedIndex = Integer.parseInt(arg0.getActionCommand());

                    if (parsedIndex < list.size()) {
                        try {
                            Contact cnct = list.get(parsedIndex);
                            manageContact(Optional.of(cnct));

                        } catch (ParseException e) {
                            // TODO Auto-generated catch block
                            e.printStackTrace();
                        }
                        // (list.get(parsedIndex)); // TODO RIPRENDI
                        // DA QUA
                    }
                }
            };

            ButtonColumn bcModify = new ButtonColumn(table, modifyContact, MODIFYBUTTONPOSITIONINDEX);
            bcModify.setMnemonic(KeyEvent.VK_D);

            // Create Delete button and action
            final Action deleteContact = new AbstractAction() {

                /**
                 * 
                 */
                private static final long serialVersionUID = 1L;

                @Override
                public void actionPerformed(final ActionEvent arg0) {
                    int parsedIndex = Integer.parseInt(arg0.getActionCommand());
                    if (parsedIndex < list.size()) {
                        if (JOptionPane.showConfirmDialog(frameViewResults, "Verrà eliminato il contatto, continuare?",
                                "Sicuro di voler cancellare?", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                            controller.removeContact(list.get(parsedIndex));
                            tableModel.removeRow(parsedIndex);
                        }
                    }
                }
            };
            ButtonColumn bcRemove = new ButtonColumn(table, deleteContact, DELETEBUTTONPOSITIONINDEX);
            bcRemove.setMnemonic(KeyEvent.VK_D);

            // Adding row of contact
            Object[] contactObj = makeRowFromContact(contact);
            tableModel.addRow(contactObj);
        }
        return table; // TODO
    }

    /**
     * 
     * @return the controller of telephoneBook GUI, gave the access to research
     *         and many other method.
     */
    public TelephoneBookController getController() {
        return this.controller;
    }

    /**
     * Save all contacts to file.
     * 
     * @throws IOException
     *             if there's some problems with file or access to it.
     */
    public void saveAll() throws IOException {
        PhoneBookFile.saveContacts(this.controller.getAllContacts());
    }

    @Override
    public JPanel getPanel() {
        return this.panel;
    }

    @Override
    public String getName() {
        return "Rubrica"; // TODO Tradurre
    }

}
