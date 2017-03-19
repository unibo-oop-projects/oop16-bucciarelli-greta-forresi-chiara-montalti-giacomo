package it.unibo.coinquify.tests;

import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.util.Locale;

import org.junit.Assert;
import org.junit.Test;

import it.unibo.coinquify.balance.model.Debt;
import it.unibo.coinquify.balance.model.DebtImpl;
import it.unibo.coinquify.balance.model.Lending;
import it.unibo.coinquify.balance.model.LendingImpl;
import it.unibo.coinquify.home.Room;
import it.unibo.coinquify.mansionsmng.model.MansionType;
import it.unibo.coinquify.roommates.model.RoomMate;
import it.unibo.coinquify.roommates.model.RoomMateImpl;
import it.unibo.coinquify.utils.Messages;
import it.unibo.coinquify.utils.TimeImpl;

/**
 * Test the Balance and the Material Lending (Model e Controller).
 *
 */
public class TestBalance {

    private static final String NO_EXCEPTION = "Shouldn't have thrown an exception";
    private static final String DEBT = "Prestito per Tabacchino";
    private static final String DEBT1 = "Bollette gennaio";
    private static final String LENDING = "Giacca";
    private static final String LENDING1 = "TostaPane";
    private static final String QUANT = "56.0";
    private static final String QUANT1 = "80.0";


    /**
     * test the Single Debt.
     */
    @Test
    public void testSingleDebt() {
        final DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.ITALIAN);
        try {
        final RoomMate marioRossi = new RoomMateImpl("Mario", "Rossi", "MRARSS00A01H501B", Room.A, "3332343359",
                dateFormat.parse("01/01/1990"));
        final Debt debtPersonal = new DebtImpl(DEBT, marioRossi, Double.valueOf(QUANT));
        final Debt debtCommon = new DebtImpl(DEBT1, Messages.getMessages().getString("HOUSE_DEBT"), Double.valueOf(QUANT1));

        assertTrue(debtPersonal.getDebitor().equals(marioRossi));
        assertEquals(debtPersonal.getQuantity(), Double.valueOf(QUANT));
        assertFalse(debtPersonal.getDescription().equals("Comprare Riviste"));

        assertFalse(debtCommon.getDebitor().equals(Messages.getMessages().getString("HOUSE_DEBT")));
        assertNotEquals(debtCommon.getQuantity(), Double.valueOf(QUANT));
        assertTrue(debtCommon.getDescription().equals(DEBT1));

        } catch (ParseException e) {
            Assert.fail(TestBalance.NO_EXCEPTION);
        }
    }

    /**
     * Test the Single Lending.
     */
    @Test
    public void testSingleLending() {
        final DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.ITALIAN);
        try {
        final RoomMate marioRossi = new RoomMateImpl("Mario", "Rossi", "MRARSS00A01H501B", Room.A, "3332343359",
                dateFormat.parse("01/01/1990"));
        final Lending lendingPersonal = new LendingImpl(marioRossi, LENDING);
        final Lending lndingCommon = new LendingImpl(Messages.getMessages().getString("HOUSE_LENDING"), LENDING1);

        assertFalse(lendingPersonal.getDebitor().equals(Messages.getMessages().getString("HOUSE_LENDING")));
        assertTrue(lendingPersonal.getDescription().equals(LENDING));

        assertFalse(lndingCommon.getDebitor().equals(marioRossi));
        assertTrue(lndingCommon.getDescription().equals(LENDING1));

        } catch (ParseException e) {
            Assert.fail(TestBalance.NO_EXCEPTION);
        }
    }

    /**
     *
     */
    @Test
    public void testBalance() {

    }

}
