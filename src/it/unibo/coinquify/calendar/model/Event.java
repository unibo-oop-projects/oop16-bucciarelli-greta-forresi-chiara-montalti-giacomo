package it.unibo.coinquify.calendar.model;

import java.util.GregorianCalendar;

import it.unibo.coinquify.home.Person;

/**
 * Event interface.
 */
public interface Event {
    /**
     * 
     * @return the date
     */
    GregorianCalendar getDate();
    /**
     * 
     * @return the start time.
     */
    Time getStartTime();
    /**
     * 
     * @return the end time.
     */
    Time getEndTime();
    /**
     * 
     * @return title of event
     */
    String getTitle();
    /**
     * 
     * @return the owner of event
     */
    Person getOwner();
    /**
     * 
     * @return the event location
     */ 
    String getLocation();
    /**
     * 
     * @return event description
     */
    String getDescription();
}
