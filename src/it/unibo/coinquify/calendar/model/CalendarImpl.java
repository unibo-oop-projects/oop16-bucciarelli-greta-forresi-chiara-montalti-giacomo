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
    public List<Event> getEventsStartingInADay(final Date startDate) {
        return this.events.stream().filter(d -> d.getStartDate().equals(startDate)).sorted(new EventComparator())
                .collect(Collectors.toList());
    }

    @Override
    public void remove(final Event e) {
        this.events.remove(e);
    }

    @Override
    public void updateEvent(final Event event, final Event eventImpl) {
        this.events.remove(event);
        this.events.add(eventImpl);
    }

    @Override
    public void deleteOldEvents() {
        for (final Event e : this.events) {
            if (!e.isActive()) {
                this.events.remove(e);
            }
        }
    }

}
