package it.unibo.coinquify.calendar.model;

import java.io.Serializable;
import java.sql.Time;
import java.text.DateFormat;
import java.util.Date;

import it.unibo.coinquify.home.Person;

/**
 * Event class.
 */
public class EventImpl implements Event, Serializable {
    /**
     * 
     */
    private static final long serialVersionUID = 930145402358710471L;
    private Date date;
    private Time startTime;
    private Time endTime;
    private String title;
    private String description;
    private String location;
    private Person owner;

    /**
     * Constructor of event.
     * 
     * @param date
     *            of event
     * @param startTime
     *            of event
     * @param endTime
     *            of event
     * @param title
     *            of event
     * @param description
     *            of event
     * @param location
     *            of event
     * @param owner
     *            of event
     */
    public EventImpl(final Date date, final Time startTime, final Time endTime, final String title,
            final String description, final String location, final Person owner) {
        this.date = date;
        this.endTime = endTime;
        this.startTime = startTime;
        this.title = title;
        this.description = description;
        this.location = location;
        this.owner = owner;
    }

    @Override
    public Date getDate() {
        return this.date;
    }

    @Override
    public Time getStartTime() {
        return this.startTime;
    }

    @Override
    public Time getEndTime() {
        return this.endTime;
    }

    @Override
    public String getTitle() {
        return this.title;
    }

    @Override
    public Person getOwner() {
        return this.owner;
    }

    @Override
    public String getLocation() {
        return this.location;
    }

    @Override
    public String getDescription() {
        return this.description;
    }

    /**
     * Modify event date.
     * 
     * @param date
     *            to set
     */
    public void setDate(final Date date) {
        this.date = date;
    }

    /**
     * Modify event start time.
     * 
     * @param startTime
     *            to set
     */
    public void setStartTime(final Time startTime) {
        this.startTime = startTime;
    }

    /**
     * Modify event end time.
     * 
     * @param endTime
     *            to set
     */
    public void setEndTime(final Time endTime) {
        this.endTime = endTime;
    }

    /**
     * Modify event title.
     * 
     * @param title
     *            to set
     */
    public void setTitle(final String title) {
        this.title = title;
    }

    /**
     * Modify event description.
     * 
     * @param description
     *            to set
     */
    public void setDescription(final String description) {
        this.description = description;
    }

    /**
     * Modify event location.
     * 
     * @param location
     *            to set
     */
    public void setLocation(final String location) {
        this.location = location;
    }

    /**
     * Modify event owner.
     * 
     * @param owner
     *            to set
     */
    public void setOwner(final Person owner) {
        this.owner = owner;
    }

    @Override
    public String toString() {
        return "Data = " + DateFormat.getDateInstance(DateFormat.LONG).format(this.getDate()) + "\nTitolo = "
                + this.getTitle() + " Luogo = " + this.getLocation() + "\nDescrizione = " + this.getDescription()
                + "\nOra d'inizio = " + this.getStartTime() + " Ora di fine  = " + this.getEndTime()
                + "\nCoinquilino = " + this.getOwner();
    }
}
