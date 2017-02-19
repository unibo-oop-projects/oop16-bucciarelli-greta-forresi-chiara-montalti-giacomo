package it.unibo.coinquify.calendar.controller;

import java.util.Date;

import it.unibo.coinquify.calendar.model.Calendar;
import it.unibo.coinquify.calendar.model.CalendarImpl;
import it.unibo.coinquify.calendar.model.EventImpl;
import it.unibo.coinquify.calendar.model.Time;
import it.unibo.coinquify.calendar.model.TimeImpl;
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
     * @param date of event
     * @param title of event
     * @param description of event
     * @param location of event
     * @param startTime of event
     * @param endTime of event
     * @param owner of event
     */
    public void addEvent(final Date date, final String title, final String description, final String location,
            final String startTime, final String endTime, final Person owner) {
        if (date.before(java.util.Calendar.getInstance().getTime()) || title == null || startTime == null
                || endTime == null || startTime.equals("Ore:Minuti") || endTime.equals("Ore:Minuti")) {
            throw new IllegalArgumentException();
        }
        //TODO other control to time 
        this.calendar.addEvent(new EventImpl(date,
                new TimeImpl(Integer.parseInt(startTime.split(":")[0]), Integer.parseInt(startTime.split(":")[1])),
                new TimeImpl(Integer.parseInt(endTime.split(":")[0]), Integer.parseInt(endTime.split(":")[1])),
                title, description, location, owner));
    }
}
