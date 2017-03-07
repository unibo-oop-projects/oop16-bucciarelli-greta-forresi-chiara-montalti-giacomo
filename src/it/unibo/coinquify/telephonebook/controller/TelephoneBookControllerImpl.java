package it.unibo.coinquify.telephonebook.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import it.unibo.coinquify.file.PhoneBookFile;
import it.unibo.coinquify.telephonebook.model.Contact;

public class TelephoneBookControllerImpl implements TelephoneBookController {

    private List<Contact> database;

    public TelephoneBookControllerImpl() throws ClassNotFoundException, IOException {
        this.database = PhoneBookFile.readContacts();
    }

    @Override
    public void addContact(final Contact contact) throws IOException {
        this.database.add(contact);
        PhoneBookFile.saveContacts(this.database);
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
    public void saveCSV(final List<Contact> listToSave) {
        // TODO Auto-generated method stub

    }

}
