package it.unibo.coinquify.calendar.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Implementation of calendar.
 */
public class CalendarImpl implements Calendar {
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

}
