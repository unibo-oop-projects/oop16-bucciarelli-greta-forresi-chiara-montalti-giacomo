package it.unibo.coinquify.telephonebook.controller;

import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.swing.JFileChooser;
import javax.swing.JFrame;

import it.unibo.coinquify.telephonebook.model.Contact;
import it.unibo.coinquify.telephonebook.model.TelephoneBook;
import it.unibo.coinquify.telephonebook.model.TelephoneBookImpl;
import it.unibo.coinquify.utils.PhoneNumberPresentException;

public class TelephoneBookControllerImpl implements TelephoneBookController {

    private TelephoneBook model;
    private SimpleDateFormat formatter;
    private static final String DATEPATTERN = "dd-MM-yyyy";

    public TelephoneBookControllerImpl() throws ClassNotFoundException, IOException {
        this.model = new TelephoneBookImpl();
        this.model.loadAll();
        this.formatter = new SimpleDateFormat(DATEPATTERN);
    }

    @Override
    public void addContact(final Contact contact) throws IOException, PhoneNumberPresentException {
        if (contact != null && contact.getHomePhoneNumber() != null) {
            if (this.model.isNumberAlreadyInserted(contact.getPhoneNumber())) {
                throw new PhoneNumberPresentException();
            }
            this.model.addContact(contact);
            this.model.saveAll();
        }
    }

    @Override
    public List<Contact> getContacts(final String strToSearch) {
        return this.model.searchContacts(strToSearch);
    }

    @Override
    public List<Contact> getAllContacts() {
        return this.model.searchContacts(null);
    }

    @Override
    public void saveCSV(final JFrame frameToLock, final List<String> nameOfFields, final List<Contact> listToSave)
            throws IllegalArgumentException {
        if (frameToLock == null || nameOfFields == null || nameOfFields.isEmpty() || listToSave == null
                || listToSave.isEmpty()) {
            throw new IllegalArgumentException();
        }
        JFileChooser c = new JFileChooser();
        // Demonstrate "Save" dialog:
        c.setSelectedFile(new File("contacts.csv"));
        int rVal = c.showSaveDialog(frameToLock);
        if (rVal == JFileChooser.APPROVE_OPTION) {
            this.model.saveToCSV(c.getCurrentDirectory() + File.separator + c.getSelectedFile().getName(), nameOfFields,
                    listToSave);
        }
        if (rVal == JFileChooser.CANCEL_OPTION) {
            System.out.println("You pressed cancel");
        }
        // TODO Metterci controlli sui file passati?

    }

    @Override
    public void removeContact(final Contact cntctToRemove) {
        // TODO prima controllare se la quick esiste, nel caso passarlo
        // rimuoverlo e toglierlo anche da quick
        System.out.println("Remove" + cntctToRemove.getName());
    }

    @Override
    public void editContact(final Contact cntctToEdit) {
        System.out.println("Edit " + cntctToEdit.getName());
    }

    @Override
    public Optional<Date> makeDate(final String stringToConvert) throws ParseException {
        if (stringToConvert.isEmpty()) {
            return Optional.empty();
        } else {
            return Optional.of(this.formatter.parse(stringToConvert));
        }
    }

    @Override
    public String makeStringFromDate(final Date dateToConvert) {
        return this.formatter.format(dateToConvert);
    }
}
