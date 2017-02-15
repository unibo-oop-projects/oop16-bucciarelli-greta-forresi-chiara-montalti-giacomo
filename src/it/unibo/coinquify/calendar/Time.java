package it.unibo.coinquify.calendar;
/**
 * time interface.
 */
public interface Time {
    /**
     * 
     * @return hour
     */
    int getHour();
    /**
     * 
     * @return minutes
     */
    int getMinutes();
    /**
     * 
     * @return duration in minutes
     */
    int getMinutesDuration();
}
