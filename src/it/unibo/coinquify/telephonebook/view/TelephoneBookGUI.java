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

public class TelephoneBookGUI implements PaneGUI {

    private JPanel panel;
    private TelephoneBookController controller;
    private DateLabelFormatter formatter;
    private static final int NUMBEROFFIELD = 9;
    private static final int NUMBEROFCOLUMN = 2;
    private static final int WIDTHOFSEARCHBAR = 20;
    private static final int MODIFYBUTTONPOSITIONINDEX = NUMBEROFFIELD;
    private static final int DELETEBUTTONPOSITIONINDEX = MODIFYBUTTONPOSITIONINDEX + 1;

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
                this.viewContacts(this.controller.getContacts(searchTxtFld.getText()), searchTxtFld.getText());
            } catch (ParseException e1) {
                // TODO Auto-generated catch block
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
        JButton addNew = new JButton("Aggiungi Nuovo Contatto");
        addNew.addActionListener(e -> {
            try {
                this.addNewContact(Optional.empty());
            } catch (ParseException e1) {
                // TODO Perchè ci va?
                e1.printStackTrace();
            }
        });
        temporaryPanel.add(addNew);

        // Add button to list all contacts
        JButton viewAll = new JButton("Visualizza Tutti i contatti");
        viewAll.addActionListener(e -> {
            try {
                this.viewContacts(this.controller.getAllContacts(), "Tutti i contatti");
            } catch (ParseException e1) {
                // TODO Auto-generated catch block
                JOptionPane.showMessageDialog(panel, "Problema con il parsing della data!");
            }
        });
        temporaryPanel.add(viewAll);

        this.panel.add(temporaryPanel);
    }

    /**
     * //TODO
     */
    private void addNewContact(final Optional<Contact> contactToEdit) throws ParseException {
        final JFrame frameContact = new JFrame();

        final JPanel mainJp = new JPanel();
        mainJp.setLayout(new BorderLayout());

        final JPanel jpRowsOfTextBox = new JPanel();
        jpRowsOfTextBox.setLayout(new GridLayout(NUMBEROFFIELD, NUMBEROFCOLUMN));

        mainJp.add(jpRowsOfTextBox, BorderLayout.CENTER);

        frameContact.add(mainJp);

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

        Properties p = new Properties();
        p.put("text.today", "Oggi");
        p.put("text.month", "Mese");
        p.put("text.year", "Anno");
        Locale.setDefault(Messages.getMessages().getCurrentLocale());
        UtilDateModel model = new UtilDateModel();
        JDatePanelImpl datePanel = new JDatePanelImpl(model, p);
        JDatePickerImpl birthday = new JDatePickerImpl(datePanel, this.formatter);
        jpRowsOfTextBox.add(new JLabel("Data di Nascita: "));
        jpRowsOfTextBox.add(birthday);
        // TODO probabilmente se modificare è da fare prima

        jpRowsOfTextBox.add(new JLabel("Email: "));
        JTextField email = new JTextField(4);
        jpRowsOfTextBox.add(email);

        jpRowsOfTextBox.add(new JLabel("Codice Fiscale: "));
        JTextField fiscalCode = new JTextField(4);
        fiscalCode.setDocument(new JTextFieldLimit(16)); // To limit the number
                                                         // of characterss
        jpRowsOfTextBox.add(fiscalCode);

        jpRowsOfTextBox.add(new JLabel("Numero di Casa: "));
        JTextField homePhoneNumber = PhoneUtils.getPhoneNumberJTextField();
        jpRowsOfTextBox.add(homePhoneNumber);

        jpRowsOfTextBox.add(new JLabel("Numero del Lavoro: "));
        JTextField workPhoneNumber = PhoneUtils.getPhoneNumberJTextField();
        jpRowsOfTextBox.add(workPhoneNumber);

        JButton manageContact = new JButton("");
        mainJp.add(manageContact, BorderLayout.SOUTH);

        if (contactToEdit.isPresent()) {
            frameContact.setTitle("Modifica Contatto");

            Contact cntct = contactToEdit.get();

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

                    JOptionPane.showMessageDialog(frameContact, "Contatto correttamente modificato!");
                    frameContact.dispose();
                } catch (ParseException e1) {
                    JOptionPane.showMessageDialog(frameContact, "Errore nella la data inserita!");
                    e1.printStackTrace();
                } catch (IllegalArgumentException e2) {
                    JOptionPane.showMessageDialog(frameContact, "Errore nei parametri passati in intput!");
                }
            });
        } else {
            frameContact.setTitle("Aggiungi nuovo contatto");
            manageContact.setText("Aggiungi");
            manageContact.addActionListener(e -> {
                try {
                    Optional<Date> birthdayDate = this.controller.makeDate(birthday.getJFormattedTextField().getText());

                    this.controller.addContact(new ContactImpl(name.getText(), surname.getText(), fiscalCode.getText(),
                            phoneNumber.getText(), birthdayDate, address.getText(), email.getText(),
                            homePhoneNumber.getText(), workPhoneNumber.getText()));

                    JOptionPane.showMessageDialog(frameContact, "Contatto inserito!");
                    frameContact.dispose();
                } catch (PhoneNumberPresentException e1) {
                    JOptionPane.showMessageDialog(frameContact, "Attenzione, questo numero è già presente in rubrica!");
                } catch (IllegalArgumentException e1) {
                    JOptionPane.showMessageDialog(frameContact, "Inserisci almeno nome, cognome e numero di telefono!");
                } catch (IOException e1) {
                    JOptionPane.showMessageDialog(frameContact, "Errore nell'inserimento della persona!");
                } catch (ParseException e1) {
                    JOptionPane.showMessageDialog(frameContact, "Errore nella la data inserita!");
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
            });
        }

        frameContact.pack();
        frameContact.setVisible(true);
    }

    public void viewContacts(final List<Contact> list, final String title) throws ParseException {
        JFrame jf = new JFrame();
        JPanel mainJPanel = new JPanel(new BorderLayout());
        JPanel jp = new JPanel();
        List<String> listOfArguments = PhoneUtils.getArrayOfFields();
        List<String> obj = PhoneUtils.getArrayOfFields();
        obj.addAll(Arrays.asList("Modifica", "Elimina"));

        jf.setTitle("Ricerca in rubrica");

        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(jf, "Nessun contatto trovato per '" + title + "'");
            jf.dispose();
        } else {
            mainJPanel.add(new JLabel("Corrispondenze trovate: " + list.size() + " (" + title + ")"),
                    BorderLayout.NORTH);
            mainJPanel.add(jp, BorderLayout.CENTER);
            jf.add(mainJPanel);

            DefaultTableModel tableModel = new DefaultTableModel(obj.toArray(), 0) {
                private static final long serialVersionUID = 1949938022433138295L;

                public boolean isCellEditable(final int row, final int column) {
                    return column == MODIFYBUTTONPOSITIONINDEX || column == DELETEBUTTONPOSITIONINDEX;
                }
            };

            JXTable table = new JXTable(tableModel);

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
                                addNewContact(Optional.of(cnct));
                                tableModel.insertRow(parsedIndex, makeRowFromContact(cnct));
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
                            if (JOptionPane.showConfirmDialog(jf, "Verrà eliminato il contatto, continuare?",
                                    "Sicuro di voler cancellare?",
                                    JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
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

            JScrollPane pane = new JScrollPane(table);
            table.packAll();
            jp.add(pane);

            jp = new JPanel();
            mainJPanel.add(jp, BorderLayout.SOUTH);
            JButton exportCSV = new JButton("Esporta in CSV");
            exportCSV.addActionListener(e -> {
                try {
                    JFileChooser c = new JFileChooser();
                    // Demonstrate "Save" dialog:
                    c.setSelectedFile(new File("contacts.csv"));
                    int rVal = c.showSaveDialog(jf);
                    if (rVal == JFileChooser.APPROVE_OPTION) {
                        this.controller.saveCSV(
                                c.getCurrentDirectory() + File.separator + c.getSelectedFile().getName(),
                                listOfArguments, list);
                        JOptionPane.showMessageDialog(jf, "Salvataggio Riuscito.");
                    }
                } catch (IllegalArgumentException e1) {
                    JOptionPane.showMessageDialog(jf, "Argomenti invalidi!");
                    e1.printStackTrace();
                } catch (IOException e1) {
                    JOptionPane.showMessageDialog(jf, "Impossibile salvare il file!");
                    e1.printStackTrace();
                }
            });
            jp.add(exportCSV);

            JButton closeWindow = new JButton("Chiudi");
            closeWindow.addActionListener(e -> {
                jf.dispose();
            });
            jp.add(closeWindow);

            jf.pack();
            jf.setVisible(true);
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

    public TelephoneBookController getModel() {
        return this.controller;
    }

    @Override
    public JPanel getPanel() {
        return this.panel;
    }

    @Override
    public String getName() {
        return "Rubrica";
    }

}
