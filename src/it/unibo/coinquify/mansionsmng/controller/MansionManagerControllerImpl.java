package it.unibo.coinquify.mansionsmng.controller;

import java.time.DayOfWeek;
import java.util.Set;

import it.unibo.coinquify.home.RoomMate;
import it.unibo.coinquify.mansionsmng.model.MansionType;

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
     */
    public void addMansion(final DayOfWeek day, final String startTime, final String endTime, final MansionType name,
            final RoomMate roomMate) {
        // TODO Auto-generated method stub
        // control fields
        // non va se il coinquilino è già impegnato in quell'orario o un altro
        // coinquilino sta facendo quella mansione
    }
}
