package it.unibo.coinquify.telephonebook.controller;

import java.io.IOException;
import java.util.List;

import it.unibo.coinquify.telephonebook.model.Contact;
import it.unibo.coinquify.telephonebook.model.TelephoneBook;
import it.unibo.coinquify.telephonebook.model.TelephoneBookImpl;

public class TelephoneBookControllerImpl implements TelephoneBookController {

    private TelephoneBook model;

    public TelephoneBookControllerImpl() throws ClassNotFoundException, IOException{
        this.model = new TelephoneBookImpl();
        this.model.loadAll();
    }

    @Override
    public void addContact(final Contact contact) throws IOException {
        this.model.addContact(contact);
        this.model.saveAll();
    }

    @Override
    public List<Contact> getContacts(final String strToSearch) {
        return this.model.searchContacts(strToSearch);
    }
    
    public List<Contact> getAllContacts(){
        return this.model.searchContacts(null);
    }

    @Override
    public void saveCSV(final String[] nameOfFields, final List<Contact> listToSave) {
        // TODO Auto-generated method stub

    }

    @Override
    public void removeContact(Contact cntctToRemove) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void editContact(Contact cntctToEdit) {
        // TODO Auto-generated method stub
        
    }

}
