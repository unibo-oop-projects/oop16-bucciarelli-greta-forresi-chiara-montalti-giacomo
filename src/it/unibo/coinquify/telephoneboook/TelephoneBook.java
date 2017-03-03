package it.unibo.coinquify.telephoneboook;

import java.io.IOException;
import java.util.List;

import it.unibo.coinquify.telephoneboook.TelephoneBookImpl.CONTACTLIST;

/**
 * TelephoneBook of all room mates contacts.
 */
public interface TelephoneBook {
    /**
     * Add a Contact to TelephoneBook.
     * @param contact to add
     * @throws IOException 
     */
    void addContact(Contact contact) throws IOException;
    /**
     * 
     * @return list of all Contacts
     */
    List<Contact> getContacts(String strToSearch);
    List<Contact> findDuplicates();
    List<Contact> getUtils();
    
    //TODO metodo per esportare in CSV, + Da aggiungere nell'uml oppure solo le cose più importanti?
}
