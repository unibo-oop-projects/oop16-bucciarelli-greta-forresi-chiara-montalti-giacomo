package it.unibo.coinquify.calendar;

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
     * @return the time.
     */
    //TODO meglio fare un time inizio e uno fine senza durata? da vedere
    Time getTime();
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
