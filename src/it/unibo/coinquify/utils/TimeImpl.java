package it.unibo.coinquify.utils;

import java.io.Serializable;

/**
 * Time class.
 */
public class TimeImpl implements Time, Serializable {
   // private static final int MIDNIGHT = 24;
    /**
     * 
     */
    private static final long serialVersionUID = -7324884520278924931L;
    private static final int MAX_HOUR = 23;
    private static final int MAX_MINUTES = 59;

    private int hour;
    private int minutes;

    /**
     * 
     * @param hour
     *            of time
     * @param minutes
     *            of time
     */
    public TimeImpl(final int hour, final int minutes) {
        if (hour < 0 || hour > MAX_HOUR || minutes < 0 || minutes > MAX_MINUTES) {
            throw new IllegalArgumentException();
        }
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

    @Override
    public void setHour(final int hour) {
        this.hour = hour;
    }

    @Override
    public void setMinutes(final int minutes) {
        this.minutes = minutes;
    }

    @Override
    public boolean before(final Time time) {
        /*
         * int timeH = time.getHour(); if (time.getHour() == 0) { timeH =
         * MIDNIGHT; } int thisH = this.hour; if (thisH == 0) { thisH =
         * MIDNIGHT; } // TODO 00:00 is after 00:01 if (thisH == MIDNIGHT &&
         * timeH == MIDNIGHT && this.getMinutes() == 0) { return false; } return
         * thisH < timeH || (this.getHour() == time.getHour() &&
         * this.getMinutes() < time.getMinutes());
         */
        return this.getHour() < time.getHour()
                || (this.getHour() == time.getHour() && this.getMinutes() < time.getMinutes());

    }

    @Override
    public boolean after(final Time time) {
        /*
         * int timeH = time.getHour(); if (time.getHour() == 0) { timeH =
         * MIDNIGHT; } int thisH = this.hour; if (thisH == 0) { thisH =
         * MIDNIGHT; }
         */
        // TODO 00:00 is after 00:01
        /*
         * return (thisH == MIDNIGHT && timeH == MIDNIGHT && this.getMinutes()
         * == 0) || (thisH > timeH) || (this.getHour() == time.getHour() &&
         * this.getMinutes() > time.getMinutes());
         */
        return (this.getHour() > time.getHour()
                || (this.getHour() == time.getHour() && this.getMinutes() > time.getMinutes()));
    }

    @Override
    public boolean equals(final Object obj) {
        return obj != null && this.getHour() == ((Time) obj).getHour()
                && this.getMinutes() == ((Time) obj).getMinutes();
    }

    @Override
    public int hashCode() {
        return this.getHour() * this.getMinutes() + 1;
    }

    @Override
    public String toString() {
        return this.getHour() + ":" + this.getMinutes();
    }
}
