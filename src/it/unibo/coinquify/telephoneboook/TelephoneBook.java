package it.unibo.coinquify.telephoneboook;

import java.util.List;

/**
 * TelephoneBook of all room mates contacts.
 */
public interface TelephoneBook {
    /**
     * Add a Contact to TelephoneBook.
     * @param contact to add
     */
    void addContact(Contact contact);
    /**
     * 
     * @return list of all Contacts
     */
    List<Contact> getContacts();
    
    List<Contact> searchContacts();

    //TODO metodo per esportare in CSV, + Da aggiungere nell'uml oppure solo le cose più importanti?
}
