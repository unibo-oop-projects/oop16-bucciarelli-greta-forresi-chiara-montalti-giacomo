package it.unibo.coinquify.calendar.model;

import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Implementation of calendar.
 */
public class CalendarImpl implements Calendar {
    // TODO files implementation
    private final Set<Event> events;

    /**
     * empty calendar constructor.
     */
    public CalendarImpl() {
        this.events = new HashSet<>();
    }

    /**
     * calendar with some events.
     * 
     * @param events
     *            to add
     */
    public CalendarImpl(final Set<Event> events) {
        this.events = events;
    }

    @Override
    public void addEvent(final Event event) {
        this.events.add(event);
    }

    @Override
    public Set<Event> getEvents() {
        //TODO sort
        return Collections.unmodifiableSet(this.events);
    }

    @Override
    public Set<Event> getEventsForADay(final Date day) {
        //TODO sort
        return this.events.stream().filter(d -> d.getDate().equals(day)).collect(Collectors.toSet());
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

}
