package it.unibo.coinquify.mansionsmng.controller;

import java.util.Set;

import it.unibo.coinquify.mansionsmng.model.Mansion;
import it.unibo.coinquify.roommates.model.RoomMate;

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
     * @param mansion
     *            to add
     * @param roomMate
     *            to do that
     * @return mansion
     * 
     * @throws IllegalArgumentException
     *             if the args are incorrected
     */
    public Mansion addMansion(final Mansion mansion, final RoomMate roomMate) throws IllegalArgumentException {
        this.controlFields(mansion, roomMate);
        roomMate.addMansion(mansion);
        return mansion;
    }

    private void controlFields(final Mansion mansionToControl, final RoomMate roomMate) {

        if (mansionToControl.getStartTime() == null || mansionToControl.getEndTime() == null
                || mansionToControl.getEndTime().before(mansionToControl.getStartTime())) {
            throw new IllegalArgumentException();
        }
        // non va se il coinquilino è già impegnato in quel giorno e orario
        for (final Mansion mansion : roomMate.getMansions()) {
            // TODO rivedi
            if (mansion.getDayOfWeek().equals(mansionToControl.getDayOfWeek())
                    && ((mansionToControl.getEndTime().after(mansion.getStartTime()) && mansionToControl.getEndTime().before(mansion.getEndTime())
                            || (mansionToControl.getEndTime().after(mansion.getStartTime()) && mansionToControl.getEndTime().equals(mansion.getEndTime()))
                            || (mansionToControl.getStartTime().after(mansion.getStartTime()) && mansionToControl.getStartTime().before(mansion.getEndTime()))
                            || mansionToControl.getStartTime().equals(mansion.getStartTime())))) {
                throw new IllegalArgumentException();
            }
        }
        // non va se un altro coinquilino sta facendo quella mansione in giorno
        for (final RoomMate rm : this.roomMates) {
            for (final Mansion mansion : rm.getMansions()) {
                if (mansion.getDayOfWeek().equals(mansionToControl.getDayOfWeek()) && mansion.getName().equals(mansionToControl.getName())) {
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
