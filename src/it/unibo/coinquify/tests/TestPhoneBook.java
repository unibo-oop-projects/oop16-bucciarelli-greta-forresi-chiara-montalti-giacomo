package it.unibo.coinquify.tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import org.junit.Test;

import it.unibo.coinquify.telephonebook.controller.TelephoneBookController;
import it.unibo.coinquify.telephonebook.controller.TelephoneBookControllerImpl;
import it.unibo.coinquify.telephonebook.model.Contact;
import it.unibo.coinquify.telephonebook.model.ContactImpl;
import it.unibo.coinquify.telephonebook.model.TelephoneBook;
import it.unibo.coinquify.telephonebook.model.TelephoneBookImpl;
import it.unibo.coinquify.utils.DateLabelFormatter;
import it.unibo.coinquify.utils.Messages;
import it.unibo.coinquify.utils.PhoneNumberPresentException;

//CHECKSTYLE:OFF
/**
 * Test PhoneBook.
 */
public class TestPhoneBook {
    /**
     * test a phonebook.
     * 
     * @throws PhoneNumberPresentException
     * @throws IllegalArgumentException
     */
    @Test
    public void testPhoneBookSimple() throws IllegalArgumentException, PhoneNumberPresentException {
        final Calendar cal = Calendar.getInstance();
        final TelephoneBook contactList = new TelephoneBookImpl();
        Messages.getMessages().setCurrentLocale(new Locale("it"));

        cal.set(1996, 7, 28);
        final Contact giacomo = new ContactImpl("Giacomo", "Montalti", "", "3311069864", Optional.of(cal.getTime()),
                "Via Strada Casale 22/A", "giacomo@montalti.it", "054688097", "");
        contactList.addContact(giacomo);

        final Contact mauro = new ContactImpl("Mauro", "Daddi", "", "3295840385", Optional.empty(), "Via Campidori 34",
                "maurito456@liverani.it", "", "");
        contactList.addContact(mauro);

        cal.set(Calendar.YEAR, 1988);
        cal.set(Calendar.MONTH, Calendar.JANUARY);
        cal.set(Calendar.DAY_OF_MONTH, 15);
        contactList.addContact(new ContactImpl("Paolo", "Antonellini", "NTNPLZ4059482D45", "08539406833",
                Optional.of(cal.getTime()), "Via Forlivese 45", "paolo@anto.it", "0546948594", ""));

        contactList.addContact(new ContactImpl("Ilaria", "Verdi", "", "2938540358", Optional.empty(),
                "Piazza Pancrazi 56", "ila56stellinaxd@verdi.com", "", "054863864"));

        contactList.addContact(new ContactImpl("Gianfranco", "Liverani", "", "0546796484", Optional.empty(),
                "Via dei Martiri 3", "gianfranco@liverani.org", "0495833953", ""));

        cal.set(Calendar.YEAR, 1996);
        cal.set(Calendar.MONTH, Calendar.MARCH);
        cal.set(Calendar.DAY_OF_MONTH, 29);
        contactList.addContact(new ContactImpl("Augusto", "Botta", "BTTGST3495860432", "3331839503",
                Optional.of(cal.getTime()), "Via Augusto 445", "au@bottas.it", "", ""));

        contactList.addContact(new ContactImpl("Matteo", "Zanellato", "", "3312345694", Optional.empty(),
                "Via Ravennate 29", "mattew@zane.it", "0485939548", ""));

        assertTrue(contactList.searchContacts(null).size() == 7);
        assertTrue(contactList.isNumberAlreadyInserted("3331839503"));
        assertEquals(contactList.searchContacts("Augusto botta").size(), 1);
        assertFalse(contactList.isNumberAlreadyInserted("2020"));
        assertEquals(contactList.searchContacts("giacomo").size(), 1);
        contactList.removeContact(giacomo);
        assertEquals(contactList.searchContacts("giacomo").size(), 0);
        assertFalse(contactList.isNumberAlreadyInserted("3311069864")); // Giacomo's_number
                                                                        // ->No
                                                                        // deleted
        assertEquals(contactList.searchContacts(null).size(), 6);
        contactList.addContact(giacomo);
        assertEquals(contactList.searchContacts(null).size(), 7);
    }

    /**
     * 
     * @throws ClassNotFoundException
     * @throws IOException
     * @throws PhoneNumberPresentException
     * @throws IllegalArgumentException
     */
    @Test
    public void testEditAndException()
            throws ClassNotFoundException, IOException, IllegalArgumentException, PhoneNumberPresentException {
        Messages.getMessages().setCurrentLocale(new Locale("it"));
        final TelephoneBookController controller = new TelephoneBookControllerImpl(
                new DateLabelFormatter().getDateFormatter());
        final Calendar cal = Calendar.getInstance();

        // Controller save and load from file automatically, need to remove all
        // contact first
        final List<Contact> toRemove = controller.getAllContacts();
        for (final Contact contact : toRemove) {
            controller.removeContact(contact);
        }

        cal.set(1996, 7, 28);
        final Contact giacomo = new ContactImpl("Giacomo", "Montalti", "", "3311069864", Optional.of(cal.getTime()),
                "Via Strada Casale 22/A", "giacomo@montalti.it", "054688097", "");
        controller.addContact(giacomo);

        final Contact mauro = new ContactImpl("Mauro", "Liverani", "", "3295840385", Optional.empty(),
                "Via Campidori 34", "maurito456@liverani.it", "", "");

        final Contact mauroCopy = new ContactImpl("Mauro", "Liverani", "", "3295840385", Optional.empty(), "", "", "",
                "");
        controller.addContact(mauro);

        assertEquals(controller.getAllContacts().size(), 2);

        /*
         * Try to add a different contact but with same phonenumber
         * ->PhoneNumberPresent
         */
        try {
            controller.addContact(mauroCopy);
        } catch (Exception e) {
            assertTrue(e.getClass().equals(PhoneNumberPresentException.class));
        }

        /*
         * Try to add a contact with no phonenumber
         */
        try {
            final Contact a = new ContactImpl("A", "B", "", "", Optional.empty(), "", "", "", "");
            controller.addContact(a);
        } catch (Exception e) {
            assertTrue(e.getClass().equals(IllegalArgumentException.class));
            assertFalse(e.getClass().equals(PhoneNumberPresentException.class));
        }
    }
}
//CHECKSTILE:ON