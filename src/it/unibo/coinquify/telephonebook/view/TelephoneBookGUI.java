package it.unibo.coinquify.telephonebook.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.Properties;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.DateFormatter;
import javax.xml.crypto.dsig.keyinfo.KeyValue;

import org.jdatepicker.impl.DateComponentFormatter;
import org.jdatepicker.impl.JDatePanelImpl;
import org.jdatepicker.impl.JDatePickerImpl;
import org.jdatepicker.impl.UtilDateModel;
import org.jdesktop.swingx.JXDatePicker;
import org.jdesktop.swingx.JXTable;

import it.unibo.coinquify.telephonebook.controller.TelephoneBookController;
import it.unibo.coinquify.telephonebook.controller.TelephoneBookControllerImpl;
import it.unibo.coinquify.telephonebook.model.Contact;
import it.unibo.coinquify.telephonebook.model.ContactImpl;
import it.unibo.coinquify.utils.ButtonColumn;
import it.unibo.coinquify.utils.DateLabelFormatter;
import it.unibo.coinquify.utils.JTextFieldLimit;
import it.unibo.coinquify.utils.PaneGUI;
import it.unibo.coinquify.utils.PhoneNumberPresentException;
import it.unibo.coinquify.utils.PhoneUtils;

import org.jdatepicker.*;

public class TelephoneBookGUI implements PaneGUI {

    private JPanel panel;
    private TelephoneBookController controller;

    public TelephoneBookGUI() throws ClassNotFoundException, IOException {
        this.panel = new JPanel();
        this.controller = new TelephoneBookControllerImpl();

        // Setting the layout of main panel
        this.panel.setLayout(new GridLayout(2, 1));

        // Adding searchbox
        JPanel temp = new JPanel();
        JButton search = new JButton("Cerca");
        JTextField stringToSearch = new JTextField(20);
        JButton clearTextBox = new JButton("Resetta");
        temp.add(new JLabel("Omnisearch:"));
        temp.add(stringToSearch);
        temp.add(search);
        temp.add(clearTextBox);
        search.addActionListener(e -> {
            try {
                this.viewContacts(this.controller.getContacts(stringToSearch.getText()), stringToSearch.getText());
            } catch (ParseException e1) {
                // TODO Auto-generated catch block
                JOptionPane.showMessageDialog(panel, "Problema con la data!");
            }
        });
        clearTextBox.addActionListener(e -> {
            stringToSearch.setText("");
        });

        this.panel.add(temp);

        // Create new Panel for buttons
        temp = new JPanel(new FlowLayout());

        // Add Button to create a new contact
        JButton addNew = new JButton("Aggiungi Nuovo Contatto");
        addNew.addActionListener(e -> {
            this.addNewContact();
        });
        temp.add(addNew);

        // Add button to list all contacts
        JButton viewAll = new JButton("Visualizza Tutti i contatti");
        viewAll.addActionListener(e -> {
            try {
                this.viewContacts(this.controller.getAllContacts(), "Tutti i contatti");
            } catch (ParseException e1) {
                // TODO Auto-generated catch block
                JOptionPane.showMessageDialog(panel, "Problema con la data!");
            }
        });
        temp.add(viewAll);

        this.panel.add(temp);
    }

    /**
     * 
     */
    private void addNewContact() {
        JFrame frameNewContact = new JFrame();
        frameNewContact.setTitle("Aggiungi nuovo contatto");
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
        JTextField phoneNumber = PhoneUtils.getPhoneNumberJTextField();
        jp.add(phoneNumber);

        jp.add(new JLabel("Indirizzo: "));
        JTextField address = new JTextField(4);
        jp.add(address);

        UtilDateModel model = new UtilDateModel();
        Properties p = new Properties();
        p.put("text.today", "Oggi");
        p.put("text.month", "Mese");
        p.put("text.year", "Anno");
        JDatePanelImpl datePanel = new JDatePanelImpl(model, p);

        JDatePickerImpl birthday = new JDatePickerImpl(datePanel, new DateLabelFormatter());
        jp.add(new JLabel("Data di Nascita: "));
        jp.add(birthday);

        jp.add(new JLabel("Email: "));
        JTextField email = new JTextField(4);
        jp.add(email);

        jp.add(new JLabel("Codice Fiscale: "));
        JTextField fiscalCode = new JTextField(4);
        fiscalCode.setDocument(new JTextFieldLimit(16)); // To limit the number
                                                         // of characterss
        jp.add(fiscalCode);

        jp.add(new JLabel("Numero di Casa: "));
        JTextField homePhoneNumber = PhoneUtils.getPhoneNumberJTextField();
        jp.add(homePhoneNumber);

        jp.add(new JLabel("Numero del Lavoro: "));
        JTextField workPhoneNumber = PhoneUtils.getPhoneNumberJTextField();
        jp.add(workPhoneNumber);

        JButton addContact = new JButton("Aggiungi");
        addContact.addActionListener(e -> {
            try {
                Optional<Date> birthdayDate = this.controller.makeDate(birthday.getJFormattedTextField().getText());
                this.controller.addContact(new ContactImpl(name.getText(), surname.getText(), fiscalCode.getText(),
                        phoneNumber.getText(), birthdayDate, address.getText(), email.getText(),
                        homePhoneNumber.getText(), workPhoneNumber.getText()));
                // TODO QUI LANCIA ECCEZIONE SE DATA NON E' PRESENTE
                JOptionPane.showMessageDialog(frameNewContact, "Contatto inserito!");
                frameNewContact.dispose();
            } catch (PhoneNumberPresentException e1) {
                JOptionPane.showMessageDialog(frameNewContact, "Attenzione, questo numero è già presente in rubrica!");
            } catch (IllegalArgumentException e1) {
                JOptionPane.showMessageDialog(frameNewContact, "Inserisci almeno nome, cognome e numero di telefono!");
            } catch (IOException e1) {
                JOptionPane.showMessageDialog(frameNewContact, "Errore nell'inserimento della persona!");
            } catch (ParseException e1) {
                JOptionPane.showMessageDialog(frameNewContact, "Errore nella la data inserita!");
            }
        });

        mainJp.add(addContact, BorderLayout.SOUTH);
        frameNewContact.pack();
        frameNewContact.setVisible(true);
    }

    public void viewContacts(final List<Contact> list, final String title) throws ParseException {
        JFrame jf = new JFrame();
        JPanel mainJPanel = new JPanel(new BorderLayout());
        JPanel jp = new JPanel();
        List<String> listOfArguments = PhoneUtils.getArrayOfFields();
        List<String> obj = PhoneUtils.getArrayOfFields(); 
        obj.addAll(Arrays.asList("Modifica", "Elimina"));

        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(jf, "Nessun contatto trovato per '" + title + "'");
            jf.dispose();
        } else {
            mainJPanel.add(new JLabel("Corrispondenze trovate: " + list.size() + " (" + title + ")"),
                    BorderLayout.NORTH);
            mainJPanel.add(jp, BorderLayout.CENTER);
            jf.add(mainJPanel);

            DefaultTableModel tableModel = new DefaultTableModel(obj.toArray(), 0) {
                /**
                 * 
                 */
                private static final long serialVersionUID = 1949938022433138295L;

                public boolean isCellEditable(final int row, final int column) {
                    return column > 8;
                }
            };

            JXTable table = new JXTable(tableModel);

            for (Contact contact : list) {

                final Action modifyContact = new AbstractAction() {

                    /**
                     * 
                     */
                    private static final long serialVersionUID = 1L;

                    @Override
                    public void actionPerformed(final ActionEvent arg0) {
                        controller.editContact(list.get(Integer.parseInt(arg0.getActionCommand())));
                    }
                };
                ButtonColumn bcModify = new ButtonColumn(table, modifyContact, 9);
                bcModify.setMnemonic(KeyEvent.VK_D);

                final Action deleteContact = new AbstractAction() {

                    /**
                     * 
                     */
                    private static final long serialVersionUID = 1L;

                    @Override
                    public void actionPerformed(final ActionEvent arg0) {
                        controller.removeContact(list.get(Integer.parseInt(arg0.getActionCommand())));
                    }
                };
                ButtonColumn bcRemove = new ButtonColumn(table, deleteContact, 10);
                bcRemove.setMnemonic(KeyEvent.VK_D);

                // TODO QUI ATTENZIONE ALLA DATA
                Object[] contactObj = { contact.getName(), contact.getSurname(), contact.getFiscalCode(),
                        contact.getPhoneNumber(),
                        (contact.getBirthday().isPresent()
                                ? this.controller.makeStringFromDate(contact.getBirthday().get()) : ""),
                        contact.getAddress(), contact.getEmail(), contact.getHomePhoneNumber(),
                        contact.getWorkPhoneNumber(), "Modifica", "Elimina" };
                // TODO Aggiungi modifica ed elimina
                tableModel.addRow(contactObj);
            }
            JScrollPane pane = new JScrollPane(table);
            table.packAll();
            jp.add(pane);

            jp = new JPanel();
            mainJPanel.add(jp, BorderLayout.SOUTH);
            JButton exportCSV = new JButton("Esporta in CSV");
            exportCSV.addActionListener(e -> {
                this.controller.saveCSV(jf, listOfArguments, list);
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

    private void editContact(final Contact toEdit) {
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
