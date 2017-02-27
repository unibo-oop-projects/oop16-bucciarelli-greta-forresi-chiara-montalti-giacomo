package it.unibo.coinquify.calendar.model;

import java.io.Serializable;
import java.text.DateFormat;
import java.util.Date;

import it.unibo.coinquify.roommates.model.Person;
import it.unibo.coinquify.utils.Time;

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

    @Override
    public void setDate(final Date date) {
        this.date = date;
    }

    @Override
    public void setStartTime(final Time startTime) {
        this.startTime = startTime;
    }

    @Override
    public void setEndTime(final Time endTime) {
        this.endTime = endTime;
    }

    @Override
    public void setTitle(final String title) {
        this.title = title;
    }

    @Override
    public void setDescription(final String description) {
        this.description = description;
    }

    @Override
    public void setLocation(final String location) {
        this.location = location;
    }

    @Override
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
