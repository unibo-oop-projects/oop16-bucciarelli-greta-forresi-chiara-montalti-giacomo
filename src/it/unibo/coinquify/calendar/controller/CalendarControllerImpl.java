package it.unibo.coinquify.calendar.controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Time;
import java.util.Date;
import java.util.Optional;
import java.util.Set;

import it.unibo.coinquify.calendar.model.Calendar;
import it.unibo.coinquify.calendar.model.CalendarImpl;
import it.unibo.coinquify.calendar.model.Event;
import it.unibo.coinquify.calendar.model.EventImpl;
import it.unibo.coinquify.file.EventFile;
import it.unibo.coinquify.home.Person;

/**
 * calendar controller.
 */
// TODO extract interface
public class CalendarControllerImpl {
    private final Calendar calendar;

    /**
     * create a new calendar controller.
     * 
     * @throws IOException if there's an io exception
     * @throws ClassNotFoundException if the class isn't found
     * @throws FileNotFoundException if the files isn't found
     */
    public CalendarControllerImpl() throws FileNotFoundException, ClassNotFoundException, IOException {
        if (EventFile.readEvents().isEmpty()) {
            this.calendar = new CalendarImpl();
        } else {
            this.calendar = new CalendarImpl(EventFile.readEvents());
        }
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
    public Set<Event> getEvents(final Optional<Date> date) {
        if (date.isPresent()) {
            return this.calendar.getEventsForADay(date.get());
        }
        return this.calendar.getEvents();
    }
    /**
     * 
     * @throws IOException if there're problem with files
     */
    public void saveAll() throws IOException {
        EventFile.writeEvents(this.calendar.getEvents());
    }

    public void remove(final Event e) {
        this.calendar.remove(e);
    }
}
