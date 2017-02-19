package it.unibo.coinquify.calendar.model;

/**
 * Time implementation.
 */
public class TimeImpl implements Time {
    private final int hour;
    private final int minutes;
    /**
     * 
     * @param hour time
     * @param minutes of time
     */
    public TimeImpl(final int hour, final int minutes) {
        this.hour = hour;
        this.minutes = minutes;
    }
    @Override
    public int getHour() {
        return this.hour;
    }

    @Override
    public int getMinutes() {
        return this.minutes;
    }

}
