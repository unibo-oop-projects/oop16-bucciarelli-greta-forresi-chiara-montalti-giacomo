package it.unibo.coinquify.calendar.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of calendar.
 */
public class CalendarImpl implements Calendar {
    //TODO file implementation
    private final List<Event> events;
    /**
     * Calendar constructor.
     */
    public CalendarImpl() {
        //TODO a set?
        this.events = new ArrayList<>();
    }
    @Override
    public void addEvent(final Event event) {
        this.events.add(event);
    }

    @Override
    public List<Event> getEvents() {
        return Collections.unmodifiableList(this.events);
    }
    @Override
    public List<Event> getEventsForADay(final Date day) {
        return this.events.stream().filter(d -> d.getDate().equals(day)).collect(Collectors.toList());
    }

}
