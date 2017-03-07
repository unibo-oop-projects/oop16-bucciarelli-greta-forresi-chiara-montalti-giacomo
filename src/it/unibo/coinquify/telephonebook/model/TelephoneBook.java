package it.unibo.coinquify.telephonebook.model;

import java.io.IOException;
import java.util.List;

public interface TelephoneBook {

    public void addContact(final Contact contact) throws IOException;
    
    public List<Contact> searchContacts(String strToSearch);
            
    public void saveAll() throws IOException;

    public void loadAll() throws ClassNotFoundException, IOException;
}
