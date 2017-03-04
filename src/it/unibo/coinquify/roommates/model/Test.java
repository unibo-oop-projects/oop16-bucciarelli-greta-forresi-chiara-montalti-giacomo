package it.unibo.coinquify.roommates.model;

import static org.junit.Assert.*;

import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;

import it.unibo.coinquify.home.Home;
import it.unibo.coinquify.home.HomeImpl;

/**
 * Room mate model test class.
 */
public class Test {

    /**
     * test a single room mate options.
     * 
     * @Test with jUnit
     */
    @org.junit.Test
    public void testSingleRoomMate() {
        final DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.ITALIAN);
        try {
            final RoomMate marioRossi = new RoomMateImpl("Mario", "Rossi", "MRARSS00A01H501B", "A", "3332343359",
                    dateFormat.parse("01/01/1990"));
            assertTrue(marioRossi.getName().equals("Mario"));
            assertEquals(marioRossi.getBirthDay(), dateFormat.parse("01/01/1990"));
            assertFalse(marioRossi.getFiscalCode().isEmpty());
            assertTrue(marioRossi.getRoom().equals("A"));
            assertEquals(marioRossi.getPhoneNumber(), "3332343359");
            assertFalse(marioRossi.getSurname().equals("Mario"));

            marioRossi.setName("Marino");
            assertFalse(marioRossi.getName().equals("Mario"));
            marioRossi.setSurname("Rosso");
            assertEquals(marioRossi.getSurname(), "Rosso");
            marioRossi.setPhoneNumber("3332343353");
            assertNotEquals(marioRossi.getPhoneNumber().length(), 2);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    /**
     * @Test home functions.
     */
    @org.junit.Test
    public void testHome() {
        try {
            final Home home = new HomeImpl();
            final DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.ITALIAN);
            final RoomMate marioRossi = new RoomMateImpl("Mario", "Rossi", "MRARSS00A01H501B", "A", "3332343359",
                    dateFormat.parse("01/01/1990"));
            home.addRoomMate(marioRossi);
            assertTrue(home.getRoomMates().contains(marioRossi));
            assertTrue(home.getNames().contains("Mario"));
            final RoomMate marioRossi2 = new RoomMateImpl("Mario", "Rossi", "MRARSS00A01H501B", "B", "33323443359",
                    dateFormat.parse("01/01/1990"));
            home.updateRoomMate(marioRossi, marioRossi2);
            home.deleteRoomMate(marioRossi);
            assertFalse(home.getRoomMates().contains(marioRossi));
            assertFalse(home.getNames().contains("Mario"));
        } catch (ClassNotFoundException | IOException | ParseException e) {
            e.printStackTrace();
        }
    }
}
