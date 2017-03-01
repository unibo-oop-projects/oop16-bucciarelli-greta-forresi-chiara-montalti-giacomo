package it.unibo.coinquify.calendar.model;

import java.util.Comparator;

class EventComparator implements Comparator<Event> {
//TODO
    @Override
    public int compare(final Event o1, final Event o2) {
        return 0;
/*// return 1 if rhs should be before lhs
        // return -1 if lhs should be before rhs
        // return 0 otherwise
        if (o1.getDate().before(o2.getDate())) {
            return -1;
        }
        if (o1.getDate().after(o2.getDate())) {
            return 1;
        }
        if (o1.getStartTime().before(o2.getStartTime())) {
            return -1;
        }
        if (o1.getStartTime().after(o2.getStartTime())) {
            return 1;
        }
        if (o1.getEndTime().before(o2.getEndTime())) {
            return -1;
        }
        if (o1.getEndTime().after(o2.getEndTime())) {
            return 1;
        }
        return 0;*/
    }

}
