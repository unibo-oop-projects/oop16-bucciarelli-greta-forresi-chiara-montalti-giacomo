package it.unibo.coinquify.calendar.controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Optional;

import it.unibo.coinquify.calendar.model.Calendar;
import it.unibo.coinquify.calendar.model.CalendarImpl;
import it.unibo.coinquify.calendar.model.Event;
import it.unibo.coinquify.calendar.model.EventImpl;
import it.unibo.coinquify.calendar.model.Time;
import it.unibo.coinquify.calendar.model.TimeImpl;
import it.unibo.coinquify.calendar.view.CalendarGUI;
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
        final Time startTimeT = createTime(startTime);
        final Time endTimeT = createTime(endTime);
        controlFields(title, startTimeT, endTimeT, date);
        this.calendar.addEvent(new EventImpl(date, startTimeT, endTimeT, title, description, location, owner));
    }

    /**
     * @param startTime
     * @return
     */
    private TimeImpl createTime(final String startTime) {
        return new TimeImpl(Integer.parseInt(startTime.substring(0, 2)),
                Integer.parseInt(startTime.substring(3, CalendarGUI.LAST_TIME_CHAR)));
    }

    /**
     * @param title
     * @param startTime
     * @param endTime
     * @param date
     */
    private void controlFields(final String title, final Time startTime, final Time endTime, final Date date) {
        final DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
        final Date d = new Date();
        final java.util.Calendar calendar = GregorianCalendar.getInstance();
        calendar.setTime(d); // assigns calendar to given date

        if ((!dateFormat.format(date).equals(dateFormat.format(d)) && date.before(d)) || title == null
                || startTime == null || endTime == null
                // TODO non va controllo su orario passato creare una classe
                // time tutta mia
                || startTime.before(new TimeImpl(calendar.get(java.util.Calendar.HOUR_OF_DAY),
                        calendar.get(java.util.Calendar.MINUTE)))
                || !startTime.before(endTime)) {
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
        final Time startTimeT = createTime(startTime);
        final Time endTimeT = createTime(endTime);
        controlFields(title, startTimeT, endTimeT, date);
        this.calendar.updateEvent(event,
                new EventImpl(date, startTimeT, endTimeT, title, description, location, event.getOwner()));
    }
}
