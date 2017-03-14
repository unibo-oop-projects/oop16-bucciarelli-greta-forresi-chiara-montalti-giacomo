package it.unibo.coinquify.telephonebook.model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import it.unibo.coinquify.file.PhoneBookFile;
import it.unibo.coinquify.utils.CsvFileWriter;

public class TelephoneBookImpl implements TelephoneBook {
    private Map<String, Contact> db;

    public TelephoneBookImpl() {
        this.db = new HashMap<>();
    }

    @Override
    public void addContact(final Contact contact) throws IOException, IllegalArgumentException {
        if (contact == null || contact.getPhoneNumber() == null || contact.getPhoneNumber().isEmpty()) {
            throw new IllegalArgumentException();
        } else {
            this.db.put(contact.getPhoneNumber(), contact);
        }
    }

    @Override
    public List<Contact> searchContacts(final String strToSearch) {
        if (strToSearch == null) {
            return new ArrayList<Contact>(this.db.values());            //TODO order
        } else {
            List<Contact> temp = new ArrayList<Contact>();
            if (this.db.containsKey(strToSearch)) {
                temp.add(this.db.get(strToSearch));
            } else {
                final String str = strToSearch.toLowerCase();
                for (Contact contact : this.db.values()) {
                    if (contact.getPhoneNumber().toLowerCase().contains(str)
                            || contact.getName().toLowerCase().contains(str)
                            || contact.getSurname().toLowerCase().contains(str) || contact.getName().toLowerCase()
                                    .concat(" " + contact.getSurname().toLowerCase()).contains(str)) {
                        temp.add(contact);
                    }
                }
            }
            return temp;
        }
    }

    @Override
    public void saveAll() throws IOException {
        PhoneBookFile.saveContacts(new ArrayList<Contact>(this.db.values()));
    }

    @Override
    public void loadAll() throws ClassNotFoundException, IOException {
        List<Contact> database = PhoneBookFile.readContacts();
        for (Contact contact : database) {
            this.addContact(contact);
        }
    }

    @Override
    public boolean isNumberAlreadyInserted(final String phoneNumber) {
        return this.db.containsKey(phoneNumber);
    }

    @Override
    public void saveToCSV(final String path, final List<String> nameOfColumns, final List<Contact> contactToSave)
            throws IOException {
        CsvFileWriter.writeCsvFile(path, nameOfColumns, contactToSave);
    }
}
