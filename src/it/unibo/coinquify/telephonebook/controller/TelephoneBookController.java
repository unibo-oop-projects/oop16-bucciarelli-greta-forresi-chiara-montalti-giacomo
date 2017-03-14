package it.unibo.coinquify.telephonebook.controller;

import java.io.IOException;
import java.text.ParseException;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.swing.JFrame;

import it.unibo.coinquify.telephonebook.model.Contact;
import it.unibo.coinquify.utils.PhoneNumberPresentException;

/**
 * TelephoneBook of all room mates contacts.
 */
public interface TelephoneBookController {

    /**
     * Add a Contact to TelephoneBook.
     * 
     * @param contact
     *            to add
     * @throws IOException
     * @throws PhoneNumberPresentException
     */
    void addContact(Contact contact) throws IOException, PhoneNumberPresentException;

    List<Contact> getContacts(String strToSearch);

    List<Contact> getAllContacts();

    void saveCSV(String path, List<String> listOfArguments, List<Contact> listToSave)
            throws IllegalArgumentException, IOException;

    void removeContact(Contact cntctToRemove);

    void editContact(Contact cntctToEdit, String name, String surname, String fiscalCode, String phoneNumber,
            Optional<Date> birthdayDate, String address, String email, String homePhoneNumber, String workPhoneNumber);

    Optional<Date> makeDate(String stringToConvert) throws ParseException;

    String makeStringFromDate(Date dateToConvert);

}
