package it.unibo.coinquify.calendar.model;

/**
 * The enumeration of the Day of the week.
 */
public enum Day {

    /**
     * The first day in the week.
     */
    Dom(true),
    /**
     * The second day in the week.
     */
    Lun(false),
    /**
     * The third day in the week.
     */
    Mar(false),
    /**
     * The fourth day in the week.
     */
    Mer(false),
    /**
     * The fifth day in the week.
     */
    Gio(false),
    /**
     * The sixth day in the week.
     */
    Ven(false),
    /**
     * The seventh day in the week.
     */
    Sab(true);

    private boolean festive;
    /**
     * 
     * @param festive if the day is festive
     */
    Day(final boolean festive) {
        this.festive = festive;
    }

    /**
     * @return true if the day is festive, else false
     */
    public boolean isFestive() {
        return this.festive;
    }

}