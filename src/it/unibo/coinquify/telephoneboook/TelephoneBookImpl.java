package it.unibo.coinquify.telephoneboook;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TelephoneBookImpl implements TelephoneBook{

    private List<Contact> database;

    public TelephoneBookImpl() {
        // TODO Auto-generated constructor stub
        this.database = new ArrayList<Contact>();
    }
    @Override
    public void addContact(Contact contact) {
        this.database.add(contact);
        System.out.println(this.database);
        
    }

    @Override
    public List<Contact> getContacts() {
        return Collections.unmodifiableList(this.database);
    }
    @Override
    public List<Contact> searchContacts() {
        // TODO Auto-generated method stub
        return null;
    }

}
