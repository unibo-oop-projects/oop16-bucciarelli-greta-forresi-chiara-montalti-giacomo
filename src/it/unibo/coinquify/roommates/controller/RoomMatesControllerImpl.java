package it.unibo.coinquify.roommates.controller;

import java.util.Date;

import javax.naming.OperationNotSupportedException;

import it.unibo.coinquify.home.Home;
import it.unibo.coinquify.roommates.model.RoomMate;
import it.unibo.coinquify.roommates.model.RoomMateImpl;
import it.unibo.coinquify.roommates.view.RoomMatesGUI;

/**
 * Room mate controller implementation.
 */
public class RoomMatesControllerImpl {

    private final Home home;

    // TODO extract interface
    /**
     * 
     * @param home
     *            instance
     */
    public RoomMatesControllerImpl(final Home home) {
        this.home = home;
    }

    /**
     * 
     * @param rm
     *            to delete
     * @throws OperationNotSupportedException
     *             can't delete last room mate
     * @throws IllegalArgumentException
     *             if can't remove all
     */
    public void remove(final RoomMate rm) throws OperationNotSupportedException, IllegalArgumentException {
        if (this.home.getRoomMates().size() <= 1) {
            throw new OperationNotSupportedException();
        }
        this.home.deleteRoomMate(rm);
    }

    /**
     * Try to add new room mate.
     * 
     * @param name
     *            of room mate
     * @param surname
     *            of room mate
     * @param fiscalCode
     *            of room mate
     * @param room
     *            of room mate
     * @param phoneNumber
     *            of room mate
     * @param birthDay
     *            of room mate
     * @throws IllegalArgumentException
     *             if args aren't ok
     * @return the added room mate
     */
    public RoomMate add(final String name, final String surname, final String fiscalCode, final String room,
            final String phoneNumber, final Date birthDay) throws IllegalArgumentException {
        // TODO Auto-generated method stub
        this.controlFields(name, surname, fiscalCode, room, phoneNumber, birthDay);
        final RoomMate roomMate = new RoomMateImpl(name, surname, fiscalCode, room, phoneNumber, birthDay);
        this.home.addRoomMate(roomMate);
        return roomMate;
    }

    private void controlFields(final String name, final String surname, final String fiscalCode, final String room,
            final String phoneNumber, final Date birthDay) throws IllegalArgumentException {
        if (name == null || surname == null || fiscalCode == null
                || fiscalCode.length() != RoomMatesGUI.FISCALCODE_LENGTH
                || room == null/* TODO || room not in home */
                || phoneNumber == null /*
                                        * || TODO phoneNumber.length() !=
                                        * RoomMatesGUI.PHONENUMBER_LENGTH
                                        */
                || birthDay.after(new Date())) {
            throw new IllegalArgumentException();
        }
    }

    /**
     * 
     * @param roomMate
     *            to update
     * @param name
     *            new of room mate
     * @param surname
     *            new of room mate
     * @param fiscalCode
     *            new of room mate
     * @param room
     *            new of room mate
     * @param phoneNumber
     *            new of room mate
     * @param birthDay
     *            new of room mate
     * @throws IllegalArgumentException
     *             if args aren't ok
     */
    public RoomMate update(final RoomMate roomMate, final String name, final String surname, final String fiscalCode,
            final String room, final String phoneNumber, final Date birthDay) throws IllegalArgumentException {
        this.controlFields(name, surname, fiscalCode, room, phoneNumber, birthDay);
        final RoomMate newRoomMate = new RoomMateImpl(name, surname, fiscalCode, room, phoneNumber, birthDay);
        this.home.updateRoomMate(roomMate, newRoomMate);
        return newRoomMate;
    }

}
