package it.unibo.coinquify.calendar.controller;

import java.sql.Time;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import it.unibo.coinquify.calendar.model.Calendar;
import it.unibo.coinquify.calendar.model.CalendarImpl;
import it.unibo.coinquify.calendar.model.Event;
import it.unibo.coinquify.calendar.model.EventImpl;
import it.unibo.coinquify.home.Person;

/**
 * calendar controller.
 */
// TODO extract interface
public class CalendarControllerImpl {
    private Calendar calendar;

    /**
     * create a new calendar controller.
     */
    public CalendarControllerImpl() {
        this.calendar = new CalendarImpl();
    }

    /**
     * Controller add event.
     * 
     * @param date
     *            of event
     * @param title
     *            of event
     * @param description
     *            of event
     * @param location
     *            of event
     * @param startTime
     *            of event
     * @param endTime
     *            of event
     * @param owner
     *            of event
     * @throws IllegalArgumentException
     *             if the arguments are incorrects.
     */
    public void addEvent(final Date date, final String title, final String description, final String location,
            final String startTime, final String endTime, final Person owner) throws IllegalArgumentException {
        // TODO other control to time and
        // date.before(java.util.Calendar.getInstance().getTime()) ||
        if (title == null || startTime == null || endTime == null || startTime.equals("Ore:Minuti")
                || endTime.equals("Ore:Minuti")
                || !Time.valueOf(startTime + ":0").before(Time.valueOf(endTime + ":0"))) {
            throw new IllegalArgumentException();
        }
        this.calendar.addEvent(new EventImpl(date, Time.valueOf(startTime + ":0"), Time.valueOf(endTime + ":0"), title,
                description, location, owner));
    }

    /**
     * 
     * @param date
     *            if there is a date display only the events for this date
     * @return list of events
     */
    public List<Event> getEvents(final Optional<Date> date) {
        if (date.isPresent()) {
            return this.calendar.getEventsForADay(date.get());
        }
        return this.calendar.getEvents();
    }
}
