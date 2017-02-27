package it.unibo.coinquify.calendar.model;

import java.util.Date;

import it.unibo.coinquify.roommates.model.Person;
import it.unibo.coinquify.utils.Time;

/**
 * Event interface.
 */
public interface Event {
    /**
     * 
     * @return the date
     */
    Date getDate();

    /**
     * 
     * @return the start time.
     */
    Time getStartTime();

    /**
     * 
     * @return the end time.
     */
    Time getEndTime();

    /**
     * 
     * @return title of event
     */
    String getTitle();

    /**
     * 
     * @return the owner of event
     */
    Person getOwner();

    /**
     * 
     * @return the event location
     */
    String getLocation();

    /**
     * 
     * @return event description
     */
    String getDescription();

    /**
     * Modify event date.
     * 
     * @param date
     *            to set
     */
    void setDate(Date date);

    /**
     * Modify event start time.
     * 
     * @param startTime
     *            to set
     */
    void setStartTime(Time startTime);

    /**
     * Modify event end time.
     * 
     * @param endTime
     *            to set
     */
    void setEndTime(Time endTime);

    /**
     * Modify event title.
     * 
     * @param title
     *            to set
     */
    void setTitle(String title);

    /**
     * Modify event description.
     * 
     * @param description
     *            to set
     */
    void setDescription(String description);

    /**
     * Modify event location.
     * 
     * @param location
     *            to set
     */
    void setLocation(String location);

    /**
     * Modify event owner.
     * 
     * @param owner
     *            to set
     */
    void setOwner(Person owner);
}
