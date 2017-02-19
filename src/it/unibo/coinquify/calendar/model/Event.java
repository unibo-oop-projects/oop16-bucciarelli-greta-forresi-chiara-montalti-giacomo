package it.unibo.coinquify.calendar.model;

import java.sql.Time;
import java.util.Date;

import it.unibo.coinquify.home.Person;

/**
 * Event interface.
 */
public interface Event {
    /**
     * 
     * @return the date
     */
    Date getDate();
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
