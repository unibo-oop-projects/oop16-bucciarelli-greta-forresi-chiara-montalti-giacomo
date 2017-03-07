package it.unibo.coinquify.telephonebook.model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import it.unibo.coinquify.file.PhoneBookFile;

public class TelephoneBookImpl implements TelephoneBook {
    private List<Contact> database;

    @Override
    public void addContact(final Contact contact) throws IOException {
        this.database.add(contact);
    }

    @Override
    public List<Contact> searchContacts(final String strToSearch) {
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
    public void saveAll() throws IOException {
        PhoneBookFile.saveContacts(this.database);
    }

    @Override
    public void loadAll() throws ClassNotFoundException, IOException {
        this.database = PhoneBookFile.readContacts();
    }
}
