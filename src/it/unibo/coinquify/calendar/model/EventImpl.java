package it.unibo.coinquify.calendar.model;

import java.util.GregorianCalendar;

import it.unibo.coinquify.home.Person;
/**
 * Event class.
 */
public class EventImpl implements Event {
    private GregorianCalendar date;
    private Time startTime;
    private Time endTime;
    private String title;
    private String description;
    private String location;
    private Person owner;
    @Override
    public GregorianCalendar getDate() {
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

}
