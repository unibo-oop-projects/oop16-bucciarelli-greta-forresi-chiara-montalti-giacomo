package it.unibo.coinquify.calendar;

/**
 * Time implementation.
 */
public class TimeImpl implements Time {
    private final int hour;
    private final int minutes;
    private final int duration;
    /**
     * 
     * @param hour time
     * @param minutes of time
     * @param duration minut of duration
     */
    public TimeImpl(final int hour, final int minutes, final int duration) {
        this.hour = hour;
        this.minutes = minutes;
        this.duration = duration;
    }
    @Override
    public int getHour() {
        return this.hour;
    }

    @Override
    public int getMinutes() {
        return this.minutes;
    }
    @Override
    public int getMinutesDuration() {
        return this.duration;
    }

}
