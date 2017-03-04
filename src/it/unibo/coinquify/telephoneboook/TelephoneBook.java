package it.unibo.coinquify.telephoneboook;

import java.io.IOException;
import java.util.List;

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
    
    void saveCSV(List<Contact> listToSave);
    //TODO metodo per esportare in CSV, + Da aggiungere nell'uml oppure solo le cose più importanti?
}
