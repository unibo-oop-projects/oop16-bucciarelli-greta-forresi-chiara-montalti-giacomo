package it.unibo.coinquify.calendar.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import it.unibo.coinquify.roommates.model.RoomMate;

/**
 * Implementation of calendar.
 */
public class CalendarImpl implements Calendar {
    private final List<Event> events;

    /**
     * empty calendar constructor.
     */
    public CalendarImpl() {
        this.events = new ArrayList<>();
    }

    /**
     * calendar with some events.
     * 
     * @param events
     *            to add
     */
    public CalendarImpl(final List<Event> events) {
        this.events = events;
    }

    @Override
    public void addEvent(final Event event) {
        this.events.add(event);
    }

    @Override
    public List<Event> getEvents() {
        return Collections
                .unmodifiableList(this.events.stream().sorted(new EventComparator()).collect(Collectors.toList()));
    }

    @Override
    public List<Event> getEventsForADay(final Date day) {
        return this.events.stream().filter(d -> d.getDate().equals(day)).sorted(new EventComparator())
                .collect(Collectors.toList());
    }

    @Override
    public void remove(final Event e) {
        this.events.remove(e);
    }

    @Override
    public void updateEvent(final Event event, final EventImpl eventImpl) {
        this.events.remove(event);
        this.events.add(eventImpl);
    }

    @Override
    public void removeAllRoomMateEvents(final RoomMate roomMate) {
        // iteretor for not have ConcurrentModificationException
        final Iterator<Event> iter = this.events.iterator();
        while (iter.hasNext()) {
            final Event event = iter.next();
            if (event.getOwner().equals(roomMate)) {
                iter.remove(); // Removes the 'current' event
            }
        }
    }

}
