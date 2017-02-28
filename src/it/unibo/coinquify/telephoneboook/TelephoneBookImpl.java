package it.unibo.coinquify.telephoneboook;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TelephoneBookImpl implements TelephoneBook{

    private List<Contact> database;

    public enum CONTACT_LIST {
        ALL,
        UTILS,
        DUPLICATES,
        ROOMMATES
    }

    public TelephoneBookImpl() {
        // TODO Auto-generated constructor stub
        this.database = new ArrayList<Contact>();
    }
    @Override
    public void addContact(Contact contact) {
        this.database.add(contact);
        
    }

    @Override
    public List<Contact> getContacts() {
        return Collections.unmodifiableList(this.database);
    }

}
