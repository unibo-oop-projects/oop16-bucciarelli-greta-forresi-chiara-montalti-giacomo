package it.unibo.coinquify.telephoneboook;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import it.unibo.coinquify.file.PhoneBookFile;

public class TelephoneBookImpl implements TelephoneBook{

    private List<Contact> database;
    private PhoneBookFile file;

    public TelephoneBookImpl() throws ClassNotFoundException, IOException {
        // TODO Auto-generated constructor stub
        this.file = new PhoneBookFile();
        this.database = this.file.readContacts();
    }
    @Override
    public void addContact(Contact contact) throws IOException {
        this.database.add(contact);
        this.file.saveContacts(this.database);
    }
    
    @Override
    public List<Contact> getContacts(String strToSearch) {
        return null;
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

}
