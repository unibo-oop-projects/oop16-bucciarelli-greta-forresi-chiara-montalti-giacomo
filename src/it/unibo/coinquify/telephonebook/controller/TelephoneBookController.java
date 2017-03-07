package it.unibo.coinquify.telephonebook.controller;

import java.io.IOException;
import java.util.List;

import it.unibo.coinquify.telephonebook.model.Contact;

/**
 * TelephoneBook of all room mates contacts.
 */
public interface TelephoneBookController {
    /**
     * Add a Contact to TelephoneBook.
     * @param contact to add
     * @throws IOException 
     */
    void addContact(Contact contact) throws IOException;

    List<Contact> getContacts(String strToSearch);
    
    List<Contact> getAllContacts();

    void saveCSV(String[]nameOfFields, List<Contact> listToSave);
    //TODO metodo per esportare in CSV, + Da aggiungere nell'uml oppure solo le cose più importanti?
}
