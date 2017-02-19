package it.unibo.coinquify.calendar.model;

import java.util.List;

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
    List<Event> getEvents();
}
