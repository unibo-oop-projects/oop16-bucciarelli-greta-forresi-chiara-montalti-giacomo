package it.unibo.coinquify.calendar.controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import it.unibo.coinquify.calendar.model.Calendar;
import it.unibo.coinquify.calendar.model.CalendarImpl;
import it.unibo.coinquify.calendar.model.Event;
import it.unibo.coinquify.calendar.model.EventImpl;
import it.unibo.coinquify.file.EventFile;
import it.unibo.coinquify.home.Person;

/**
 * calendar controller.
 */
public class CalendarControllerImpl implements CalendarController {
    private final Calendar calendar;

    /**
     * create a new calendar controller.
     * 
     * @throws IOException
     *             if there's an io exception
     * @throws ClassNotFoundException
     *             if the class isn't found
     * @throws FileNotFoundException
     *             if the files isn't found
     */
    public CalendarControllerImpl() throws FileNotFoundException, ClassNotFoundException, IOException {
        if (EventFile.readEvents().isEmpty()) {
            this.calendar = new CalendarImpl();
        } else {
            this.calendar = new CalendarImpl(EventFile.readEvents());
        }
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * it.unibo.coinquify.calendar.controller.CalendarController#addEvent(java.
     * util.Date, java.lang.String, java.lang.String, java.lang.String,
     * java.lang.String, java.lang.String, it.unibo.coinquify.home.Person)
     */
    @Override
    public void addEvent(final Date date, final String title, final String description, final String location,
            final String startTime, final String endTime, final Person owner) throws IllegalArgumentException {
        controlFields(title, startTime, endTime, date);
        this.calendar.addEvent(new EventImpl(date, Time.valueOf(startTime + ":0"), Time.valueOf(endTime + ":0"), title,
                description, location, owner));
    }

    /**
     * @param title
     * @param startTime
     * @param endTime
     * @param date
     */
    private void controlFields(final String title, final String startTime, final String endTime, final Date date) {
        final DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
        final Date d = new Date();
        if ((!dateFormat.format(date).equals(dateFormat.format(d)) && date.before(d)) || title == null
                || startTime == null || endTime == null
                // TODO non va controllo su orario passato creare una classe time tutta mia
                || startTime.equals("Ore:Minuti") || endTime.equals("Ore:Minuti")
                || !Time.valueOf(startTime + ":0").before(Time.valueOf(endTime + ":0"))) {
            throw new IllegalArgumentException();
        }
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * it.unibo.coinquify.calendar.controller.CalendarController#getEvents(java.
     * util.Optional)
     */
    @Override
    public List<Event> getEvents(final Optional<Date> date) {
        if (date.isPresent()) {
            return this.calendar.getEventsForADay(date.get());
        }
        return this.calendar.getEvents();
    }

    /*
     * (non-Javadoc)
     * 
     * @see it.unibo.coinquify.calendar.controller.CalendarController#saveAll()
     */
    @Override
    public void saveAll() throws IOException {
        EventFile.writeEvents(this.calendar.getEvents());
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * it.unibo.coinquify.calendar.controller.CalendarController#remove(it.unibo
     * .coinquify.calendar.model.Event)
     */
    @Override
    public void remove(final Event e) {
        this.calendar.remove(e);
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * it.unibo.coinquify.calendar.controller.CalendarController#update(it.unibo
     * .coinquify.calendar.model.Event, java.util.Date, java.lang.String,
     * java.lang.String, java.lang.String, java.lang.String, java.lang.String)
     */
    @Override
    public void update(final Event event, final Date date, final String title, final String description,
            final String location, final String startTime, final String endTime) throws IllegalArgumentException {
        // TODO i may update only some args.
        controlFields(title, startTime, endTime, date);
        this.calendar.updateEvent(event, new EventImpl(date, Time.valueOf(startTime + ":0"),
                Time.valueOf(endTime + ":0"), title, description, location, event.getOwner()));
    }
}
