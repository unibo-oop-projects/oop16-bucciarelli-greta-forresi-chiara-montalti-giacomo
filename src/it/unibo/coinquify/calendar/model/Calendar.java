package it.unibo.coinquify.calendar.model;

import java.util.Date;
import java.util.List;

import it.unibo.coinquify.roommates.model.RoomMate;

/**
 * Shared calendar.
 */
public interface Calendar {
    /**
     * add event to calendar.
     * 
     * @param event
     *            to add
     */
    void addEvent(Event event);

    /**
     * 
     * @return all events
     */
    List<Event> getEvents();

    /**
     * 
     * @param day
     *            to see events
     * @return list of events for this day
     */
    List<Event> getEventsForADay(Date day);

    /**
     * Remove an event.
     * 
     * @param e
     *            event
     */
    void remove(Event e);

    /**
     * 
     * @param event
     *            to update
     * @param eventImpl
     *            new event
     */
    void updateEvent(Event event, EventImpl eventImpl);

    /**
     * remove all events created by a specific room mate.
     * 
     * @param roomMate
     *            that create events
     */
    void removeAllRoomMateEvents(RoomMate roomMate);
}
