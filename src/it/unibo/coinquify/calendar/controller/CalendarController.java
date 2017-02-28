package it.unibo.coinquify.calendar.controller;

import java.io.IOException;
import java.text.ParseException;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import it.unibo.coinquify.calendar.model.Calendar;
import it.unibo.coinquify.calendar.model.Event;
import it.unibo.coinquify.roommates.model.Person;

/**
 * Calendar controller interface.
 */
public interface CalendarController {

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
     * @throws ParseException
     */
    void addEvent(Date date, String title, String description, String location, String startTime, String endTime,
            Person owner) throws IllegalArgumentException;

    /**
     * 
     * @param date
     *            if there is a date display only the events for this date
     * @return list of events
     */
    List<Event> getEvents(Optional<Date> date);

    /**
     * 
     * @throws IOException
     *             if there're problem with files
     */
    void saveAll() throws IOException;

    /**
     * Remove an event.
     * 
     * @param e
     *            event
     */
    void remove(Event e);

    /**
     * Update an event.
     * 
     * @param event
     *            to update.
     * @param date
     *            of event.
     * @param title
     *            of event.
     * @param description
     *            of event.
     * @param location
     *            of event.
     * @param startTime
     *            of event.
     * @param endTime
     *            of event.
     * @throws IllegalArgumentException
     *             if the argument aren't ok.
     */
    void update(Event event, Date date, String title, String description, String location, String startTime,
            String endTime) throws IllegalArgumentException;

    /**
     * 
     * @return calendar model
     */
    Calendar getModel();

}