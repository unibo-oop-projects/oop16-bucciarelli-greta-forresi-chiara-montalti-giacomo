package it.unibo.coinquify.calendar.controller;

import it.unibo.coinquify.calendar.model.Calendar;
import it.unibo.coinquify.calendar.model.CalendarImpl;

/**
 * calendar controller.
 */
//TODO extract interface
public class CalendarControllerImpl {
    private Calendar calendar;
    /**
     * create a new calendar controller.
     */
    public CalendarControllerImpl() {
        this.calendar = new CalendarImpl();
    }
}
