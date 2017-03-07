package it.unibo.coinquify.telephonebook.model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import it.unibo.coinquify.file.PhoneBookFile;

public class TelephoneBookImpl implements TelephoneBook {

    private List<Contact> database;
    private PhoneBookFile file;

    public TelephoneBookImpl() throws ClassNotFoundException, IOException {
        this.file = new PhoneBookFile();
        this.database = this.file.readContacts();
    }

    @Override
    public void addContact(final Contact contact) throws IOException {
        this.database.add(contact);
        this.file.saveContacts(this.database);
    }

    @Override
    public List<Contact> getContacts(final String strToSearch) {
        if (strToSearch == null) {
            return this.database; // TODO come unmodifiable list?
        } else {
            //TODO Ricerca, nel caso PhoneNumberPresentException
            List<Contact> temp = new ArrayList<Contact>();
            for (Contact contact : this.database) {
                if (contact.getPhoneNumber().contains(strToSearch) || contact.getName().contains(strToSearch)
                        || contact.getSurname().contains(strToSearch)
                        || contact.getName().concat(" " + contact.getSurname()).contains(strToSearch)) {
                    //TODO togliere differenze minuscolo maiuscolo
                    temp.add(contact);
                }
            }
            return temp;
        }
    }

    @Override
    public List<Contact> findDuplicates() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public List<Contact> getUtils() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void saveCSV(final List<Contact> listToSave) {
        // TODO Auto-generated method stub

    }

}
