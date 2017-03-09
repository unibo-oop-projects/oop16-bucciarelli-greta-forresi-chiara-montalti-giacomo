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
            final String str = strToSearch.toLowerCase();
            List<Contact> temp = new ArrayList<Contact>();
            for (Contact contact : this.database) {
                if (contact.getPhoneNumber().toLowerCase().contains(str)
                        || contact.getName().toLowerCase().contains(str)
                        || contact.getSurname().toLowerCase().contains(str) || contact.getName().toLowerCase()
                                .concat(" " + contact.getSurname().toLowerCase()).contains(str)) {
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

    @Override
    public boolean isNumberAlreadyInserted(final String phoneNumber) {
        for (Contact contact : database) {
            if(phoneNumber.equals(contact.getPhoneNumber())){
                return true;
            }
        };
        return false;
    }
}
