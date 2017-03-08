package it.unibo.coinquify.file;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

import it.unibo.coinquify.telephonebook.model.Contact;

public class PhoneBookFile { // TODO Renderlo Singleton

    public void saveContacts(final List<Contact> listToSave) throws IOException {

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(new File(FilePathsConstants.PHONE_BOOK)));) {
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
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(new File(FilePathsConstants.PHONE_BOOK)));) {

            while ((contact = (Contact) in.readObject()) != null) {
                list.add(contact);
            }
            in.close();
            return list;
        } catch (Exception e) {
            return new ArrayList<Contact>();
        }
    }
}
