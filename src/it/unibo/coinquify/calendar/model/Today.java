package it.unibo.coinquify.calendar.model;

import java.util.GregorianCalendar;

/**
 * Show the data of today.
 */
public final class Today {

    private static final Today SINGLETON = new Today();
    private static final GregorianCalendar CAL = new GregorianCalendar();

    private Today() {
        super();
    }

    /**
     * @return the singleton Today
     */
    public static Today getToday() {
        return Today.SINGLETON;
    }

    /**
     * @return the GregorianCalendar of today
     */
    public GregorianCalendar getGregorianCalendar() {
        return new GregorianCalendar(this.getCurrentYear(), this.getCurrentMonth(), this.getCurrentDay());
    }

    /**
     * @return he day of today
     */
    public int getCurrentDay() {
        return CAL.get(GregorianCalendar.DAY_OF_MONTH);
    }

    /**
     * @return the month of today
     */
    public int getCurrentMonth() {
        return CAL.get(GregorianCalendar.MONTH);
    }

    /**
     * @return the year of today
     */
    public int getCurrentYear() {
        return CAL.get(GregorianCalendar.YEAR);
    }

}
