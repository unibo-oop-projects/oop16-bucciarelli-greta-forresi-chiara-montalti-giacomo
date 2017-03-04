package it.unibo.coinquify.mansionsmng.model;

import static org.junit.Assert.*;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.util.Locale;

import it.unibo.coinquify.roommates.model.RoomMate;
import it.unibo.coinquify.roommates.model.RoomMateImpl;
import it.unibo.coinquify.utils.TimeImpl;

public class Test {
    @org.junit.Test
    public void testSingleMansion() {
        final Mansion spesa = new MansionImpl(MansionType.SPESA, new TimeImpl(10, 20), new TimeImpl(10, 40),
                DayOfWeek.FRIDAY);
        assertTrue(spesa.getDayOfWeek().equals(DayOfWeek.FRIDAY));
        assertFalse(spesa.getName().equals(MansionType.BOLLETTE));
        assertEquals(spesa.getEndTime(), new TimeImpl(10, 40));
        assertNotEquals(spesa.getStartTime(), new TimeImpl(10, 40));
    }

    @org.junit.Test
    public void testRoomMateMansion() {
        final DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.ITALIAN);

        RoomMate marioRossi;
        try {
            marioRossi = new RoomMateImpl("Mario", "Rossi", "MRARSS00A01H501B", "A", "3332343359",
                    dateFormat.parse("01/01/1990"));
            assertTrue(marioRossi.getMansions().isEmpty());

            marioRossi.addMansion(new MansionImpl(MansionType.BOLLETTE, new TimeImpl(10, 20), new TimeImpl(10, 40),
                    DayOfWeek.MONDAY));
            final Mansion spesa = new MansionImpl(MansionType.SPESA, new TimeImpl(10, 20), new TimeImpl(10, 40),
                    DayOfWeek.FRIDAY);

            marioRossi.addMansion(spesa);
            assertEquals(marioRossi.getMansions().size(), 2);
            assertFalse(marioRossi.getMansions().contains(new MansionImpl(MansionType.PULIZIA, new TimeImpl(10, 10),
                    new TimeImpl(10, 20), DayOfWeek.SATURDAY)));
            marioRossi.deleteMansion(spesa);
            assertNotEquals(marioRossi.getMansions().size(), 2);
        } catch (ParseException e) {
            e.printStackTrace();
        }

    }
}
