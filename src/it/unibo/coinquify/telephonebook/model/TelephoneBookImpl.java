package it.unibo.coinquify.telephonebook.model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import it.unibo.coinquify.file.PhoneBookFile;
import it.unibo.coinquify.utils.CsvFileWriter;

public class TelephoneBookImpl implements TelephoneBook {
    private List<Contact> database;
    private Map<String, Boolean> databaseForQuickSearch;

    public TelephoneBookImpl() {
        this.databaseForQuickSearch = new HashMap<>();
    }

    @Override
    public void addContact(final Contact contact) throws IOException {
        this.database.add(contact);
    }

    @Override
    public List<Contact> searchContacts(final String strToSearch) {
        if (strToSearch == null) {
            return Collections.unmodifiableList(this.database); // TODO come
                                                                // unmodifiable
                                                                // list?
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
        for (Contact contact : database) {
            this.databaseForQuickSearch.put(contact.getPhoneNumber(), true);
        }
    }

    @Override
    public boolean isNumberAlreadyInserted(final String phoneNumber) {
        return this.databaseForQuickSearch.containsKey(phoneNumber);
    }

    @Override
    public void saveToCSV(final String path, final List<String> nameOfColumns, final List<Contact> contactToSave) {
        CsvFileWriter.writeCsvFile(path, nameOfColumns, contactToSave);
        System.out.println(path + nameOfColumns + contactToSave);
    }

    public String toString() {
        return this.database.toString();
    }
}
