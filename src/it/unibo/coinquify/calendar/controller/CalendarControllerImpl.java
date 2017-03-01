package it.unibo.coinquify.calendar.controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import it.unibo.coinquify.calendar.model.Calendar;
import it.unibo.coinquify.calendar.model.CalendarImpl;
import it.unibo.coinquify.calendar.model.Event;
import it.unibo.coinquify.calendar.model.EventImpl;
import it.unibo.coinquify.file.EventFile;
import it.unibo.coinquify.utils.Time;
import it.unibo.coinquify.utils.TimeImpl;
import it.unibo.coinquify.utils.TimeUtil;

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

    @Override
    public void addEvent(final EventToControl eventToControl) throws IllegalArgumentException {
        final Time startTimeT = TimeUtil.createTime(eventToControl.getStartTime());
        final Time endTimeT = TimeUtil.createTime(eventToControl.getEndTime());
        controlFields(eventToControl.getTitle(), startTimeT, endTimeT, eventToControl.getDate());
        this.calendar.addEvent(new EventImpl(eventToControl.getDate(), startTimeT, endTimeT, eventToControl.getTitle(),
                eventToControl.getDescription(), eventToControl.getLocation(), eventToControl.getOwner()));
    }

    /**
     * @param title
     * @param startTime
     * @param endTime
     * @param date
     */
    private void controlFields(final String title, final Time startTime, final Time endTime, final Date date) {
        final DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd", Locale.ITALIAN);
        final Date d = new Date();
        final java.util.Calendar calendar = GregorianCalendar.getInstance();
        calendar.setTime(d); // assigns calendar to given date

        if ((!dateFormat.format(date).equals(dateFormat.format(d)) && date.before(d)) || title == null
                || startTime == null || endTime == null
                || (dateFormat.format(date).equals(dateFormat.format(d))
                        && startTime.before(new TimeImpl(calendar.get(java.util.Calendar.HOUR_OF_DAY),
                                calendar.get(java.util.Calendar.MINUTE))))
                || !startTime.before(endTime)) {
            throw new IllegalArgumentException();
        }
    }

    @Override
    public List<Event> getEvents(final Optional<Date> date) {
        if (date.isPresent()) {
            return this.calendar.getEventsForADay(date.get());
        }
        return this.calendar.getEvents();
    }

    @Override
    public void saveAll() throws IOException {
        // TODO rivedi
        EventFile.writeEvents(this.calendar.getEvents());
    }

    @Override
    public void remove(final Event e) {
        this.calendar.remove(e);
    }

    @Override
    public void update(final Event event, final EventToControl eventToControl) throws IllegalArgumentException {
        // TODO i may update only some args.
        final Time startTimeT = TimeUtil.createTime(eventToControl.getStartTime());
        final Time endTimeT = TimeUtil.createTime(eventToControl.getEndTime());
        controlFields(eventToControl.getTitle(), startTimeT, endTimeT, eventToControl.getDate());
        this.calendar.updateEvent(event,
                new EventImpl(eventToControl.getDate(), startTimeT, endTimeT, eventToControl.getTitle(),
                        eventToControl.getDescription(), eventToControl.getLocation(), event.getOwner()));
    }

    @Override
    public Calendar getModel() {
        return this.calendar;
    }
}
