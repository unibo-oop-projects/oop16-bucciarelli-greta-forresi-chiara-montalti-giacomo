package it.unibo.coinquify.file;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.List;

import it.unibo.coinquify.telephoneboook.Contact;

public class PhoneBookFile {
    
    public void saveContacts(List<Contact> listToSave) throws IOException{
        try(
                ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("res/phoneBook.txt"));
            ){
            for (Contact contact : listToSave) {
                out.writeObject(contact);
            }
            out.writeObject(null);
            out.close();
        }
    }
    
    public List<Contact> readContacts(){
        return null;
    }
}
