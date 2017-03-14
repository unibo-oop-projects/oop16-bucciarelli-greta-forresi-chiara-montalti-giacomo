package it.unibo.coinquify.telephonebook.controller;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import it.unibo.coinquify.telephonebook.model.Contact;
import it.unibo.coinquify.telephonebook.model.TelephoneBook;
import it.unibo.coinquify.telephonebook.model.TelephoneBookImpl;
import it.unibo.coinquify.utils.PhoneNumberPresentException;

public class TelephoneBookControllerImpl implements TelephoneBookController {

    private TelephoneBook model;
    private SimpleDateFormat formatter;

    public TelephoneBookControllerImpl(SimpleDateFormat formatter) throws ClassNotFoundException, IOException {
        this.model = new TelephoneBookImpl();
        this.model.loadAll();
        this.formatter = formatter;
    }

    @Override
    public void addContact(final Contact contact) throws IOException, PhoneNumberPresentException {
        if (contact != null && contact.getHomePhoneNumber() != null) {
            if (this.model.isNumberAlreadyInserted(contact.getPhoneNumber())) {
                throw new PhoneNumberPresentException();
            }
            // TODO qui può lanciare anche illegal argument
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
    public void saveCSV(final String path, final List<String> nameOfFields, final List<Contact> listToSave)
            throws IllegalArgumentException, IOException {
        if (nameOfFields == null || nameOfFields.isEmpty() || listToSave == null || listToSave.isEmpty()) {
            throw new IllegalArgumentException();
        } else {
            this.model.saveToCSV(path, nameOfFields, listToSave);
        }
    }

    @Override
    public void removeContact(final Contact cntctToRemove) {
        // TODO prima controllare se la quick esiste, nel caso passarlo
        // rimuoverlo e toglierlo anche da quick
        System.out.println("Remove" + cntctToRemove.getName());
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

    @Override
    public void editContact(final Contact cntctToEdit, final String name, final String surname, final String fiscalCode,
            final String phoneNumber, final Optional<Date> birthdayDate, final String address, final String email,
            final String homePhoneNumber, final String workPhoneNumber) {
        cntctToEdit.editContact(name, surname, fiscalCode, phoneNumber, birthdayDate, address, email, homePhoneNumber,
                workPhoneNumber);
    }
}
