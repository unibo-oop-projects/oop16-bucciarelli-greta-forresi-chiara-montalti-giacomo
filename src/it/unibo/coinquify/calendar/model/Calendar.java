package it.unibo.coinquify.calendar.model;

import java.util.Date;
import java.util.Set;

/**
 * Shared calendar.
 */
public interface Calendar {
    /**
     * add event to calendar.
     * @param event to add
     */
    void addEvent(Event event);
    /**
     * 
     * @return all events
     */
    Set<Event> getEvents();
    /**
     * 
     * @param day to see events
     * @return list of events for this day
     */
    Set<Event> getEventsForADay(Date day);
    /**
     * Remove an event.
     * @param e event
     */
    void remove(Event e);
    /**
     * 
     * @param event to update
     * @param eventImpl new event
     */
    void updateEvent(Event event, EventImpl eventImpl);
}
