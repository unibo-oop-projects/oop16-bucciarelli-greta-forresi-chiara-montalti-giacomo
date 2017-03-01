package it.unibo.coinquify.utils;

import it.unibo.coinquify.home.HomeGUI;

/**
 * Time utils class.
 */
public final class TimeUtil {
    private TimeUtil() {
    }
//TODO elimina se non lo usi
    /**
     * @param time in string form, hour:minutes
     * @return the time implementation
     */
    public static TimeImpl createTime(final String time) {
        return new TimeImpl(Integer.parseInt(time.substring(0, 2)),
                Integer.parseInt(time.substring(3, HomeGUI.LAST_TIME_CHAR)));
    }
}
