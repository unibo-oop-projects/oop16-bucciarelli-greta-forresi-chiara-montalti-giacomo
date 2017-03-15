package it.unibo.coinquify.telephonebook.model;

import java.io.IOException;
import java.util.List;

import it.unibo.coinquify.utils.PhoneNumberPresentException;

public interface TelephoneBook {

    void addContact(Contact contact) throws IOException, PhoneNumberPresentException, IllegalArgumentException;

    List<Contact> searchContacts(String strToSearch);

    boolean isNumberAlreadyInserted(String phoneNumber);

    void saveAll() throws IOException;

    void loadAll() throws ClassNotFoundException, IOException;

    void saveToCSV(String path, List<String> nameOfFields, List<Contact> contactToSave) throws IOException;

    void removeContact(Contact contact);
}
