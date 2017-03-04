package it.unibo.coinquify.file;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

import it.unibo.coinquify.telephoneboook.Contact;

public class PhoneBookFile { // TODO Renderlo Singleton

    public void saveContacts(List<Contact> listToSave) throws IOException {

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("res/phoneBook.txt"));) {
            for (Contact contact : listToSave) {
                out.writeObject(contact);
            }
            out.writeObject(null);
            out.close();
        }
    }

    public List<Contact> readContacts() throws ClassNotFoundException, IOException {
        List<Contact> list = new ArrayList<>();
        Contact contact;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("res/phoneBook.txt"));) {

            while ((contact = (Contact) in.readObject()) != null) {
                list.add(contact);
            }
            in.close();
            return list;
        } catch (FileNotFoundException e) {
            return new ArrayList<Contact>();
        }
        
    }
}
