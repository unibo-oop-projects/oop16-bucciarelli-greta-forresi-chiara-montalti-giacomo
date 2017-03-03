package it.unibo.coinquify.telephoneboook;

import java.util.ArrayList;
import java.util.List;

import it.unibo.coinquify.file.PhoneBookFile;

public class TelephoneBookImpl implements TelephoneBook{

    private List<Contact> database;
    private PhoneBookFile file;
    
    public enum CONTACTLIST {
        ALL, UTILS, DUPLICATES, ROOMMATES, SEARCH
    }

    public TelephoneBookImpl() {
        // TODO Auto-generated constructor stub
        this.database = new ArrayList<Contact>();
        this.file = new PhoneBookFile();
        this.database = this.file.readContacts();
    }
    @Override
    public void addContact(Contact contact) {
        this.database.add(contact);
        this.file.saveContacts(this.database);
    }
    
    @Override
    public List<Contact> getContacts(CONTACTLIST tipeOfSearch, String strToSearch) {
        return null;
    }

}
