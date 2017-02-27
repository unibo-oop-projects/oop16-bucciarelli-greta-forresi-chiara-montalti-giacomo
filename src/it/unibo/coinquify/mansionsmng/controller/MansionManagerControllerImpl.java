package it.unibo.coinquify.mansionsmng.controller;

import java.time.DayOfWeek;
import java.util.Set;

import it.unibo.coinquify.mansionsmng.model.Mansion;
import it.unibo.coinquify.mansionsmng.model.MansionImpl;
import it.unibo.coinquify.mansionsmng.model.MansionType;
import it.unibo.coinquify.roommates.model.RoomMate;
import it.unibo.coinquify.utils.Time;
import it.unibo.coinquify.utils.TimeUtil;

/**
 * Mansion mng controller class.
 */
public class MansionManagerControllerImpl {

    private final Set<RoomMate> roomMates;

    /**
     * Controller constructor.
     * 
     * @param roomMates
     *            of home
     */
    public MansionManagerControllerImpl(final Set<RoomMate> roomMates) {
        this.roomMates = roomMates;
    }

    /**
     * 
     * @param day
     *            of mansion
     * @param startTime
     *            of mansion
     * @param endTime
     *            of mansion
     * @param name
     *            of mansion
     * @param roomMate
     *            to do that
     * @return mansion
     * 
     * @throws IllegalArgumentException
     *             if the args are incorrected
     */
    public Mansion addMansion(final DayOfWeek day, final String startTime, final String endTime, final MansionType name,
            final RoomMate roomMate) throws IllegalArgumentException {
        final Time startTimeT = TimeUtil.createTime(startTime);
        final Time endTimeT = TimeUtil.createTime(endTime);
        this.controlFields(startTimeT, endTimeT, day, name, roomMate);
        final Mansion mansion = new MansionImpl(name, startTimeT, endTimeT, day);
        roomMate.addMansion(mansion);
        return mansion;
    }

    private void controlFields(final Time startTime, final Time endTime, final DayOfWeek day, final MansionType name,
            final RoomMate roomMate) {

        if (startTime == null || endTime == null || endTime.before(startTime)) {
            throw new IllegalArgumentException();
        }
        // non va se il coinquilino è già impegnato in quel giorno e orario
        for (final Mansion mansion : roomMate.getMansions()) {
            if (mansion.getDayOfWeek().equals(day)
                    && ((endTime.after(mansion.getStartTime()) && endTime.before(mansion.getEndTime())
                            || (endTime.after(mansion.getStartTime()) && endTime.equals(mansion.getEndTime()))
                            || (startTime.after(startTime) && startTime.before(mansion.getEndTime()))
                            || startTime.equals(mansion.getStartTime())))) {
                throw new IllegalArgumentException();
            }
        }
        // non va se un altro coinquilino sta facendo quella mansione in giorno
        for (final RoomMate rm : this.roomMates) {
            for (final Mansion mansion : rm.getMansions()) {
                if (mansion.getDayOfWeek().equals(day) && mansion.getName().equals(name)) {
                    throw new IllegalArgumentException();
                }
            }
        }
    }

    /**
     * 
     * @param mansion
     *            to delete
     * @param rm
     *            room mate of mansion
     */
    public void deleteMansion(final Mansion mansion, final RoomMate rm) {
        rm.deleteMansion(mansion);
    }
}
