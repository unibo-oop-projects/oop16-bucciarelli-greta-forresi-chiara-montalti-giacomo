package it.unibo.coinquify.calendar.controller;

import java.util.Date;

import it.unibo.coinquify.roommates.model.Person;

/**
 * Event to control class.
 */
public class EventToControl {
    private final Date date;
    private final String title;
    private final String description;
    private final String location;
    private final String startTime;
    private final String endTime;
    private final Person owner;

    /**
     * 
     * @param date
     *            to control
     * @param title
     *            to control
     * @param description
     *            to control
     * @param location
     *            to control
     * @param startTime
     *            to control
     * @param endTime
     *            to control
     * @param owner
     *            to control
     */
    public EventToControl(final Date date, final String title, final String description, final String location,
            final String startTime, final String endTime, final Person owner) {
        this.date = date;
        this.title = title;
        this.description = description;
        this.location = location;
        this.startTime = startTime;
        this.endTime = endTime;
        this.owner = owner;
    }

    /**
     * 
     * @return date to control
     */
    public Date getDate() {
        return date;
    }

    /**
     * 
     * @return title to control
     */
    public String getTitle() {
        return title;
    }

    /**
     * 
     * @return description to control
     */
    public String getDescription() {
        return description;
    }

    /**
     * 
     * @return location to control
     */
    public String getLocation() {
        return location;
    }

    /**
     * 
     * @return start time to control
     */
    public String getStartTime() {
        return startTime;
    }

    /**
     * 
     * @return end time to control
     */
    public String getEndTime() {
        return endTime;
    }

    /**
     * 
     * @return room mate to control
     */
    public Person getOwner() {
        return owner;
    }
}
