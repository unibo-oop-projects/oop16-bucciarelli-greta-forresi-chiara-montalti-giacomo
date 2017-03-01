package it.unibo.coinquify.roommates.controller;

import java.util.Date;

import javax.naming.OperationNotSupportedException;

import it.unibo.coinquify.home.Home;
import it.unibo.coinquify.roommates.model.RoomMate;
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
     * @param newRoomMate
     *            new room mate
     * @throws IllegalArgumentException
     *             if args aren't ok
     */
    public void add(final RoomMate newRoomMate) throws IllegalArgumentException {
        this.controlFields(newRoomMate);
        this.home.addRoomMate(newRoomMate);
    }

    private void controlFields(final RoomMate roomMate) throws IllegalArgumentException {
        if (roomMate.getName() == null || roomMate.getSurname() == null || roomMate.getFiscalCode() == null
                || roomMate.getFiscalCode().length() != RoomMatesGUI.FISCALCODE_LENGTH
                || roomMate.getRoom() == null/* TODO || room not in home */
                || roomMate
                        .getPhoneNumber() == null /*
                                                   * || TODO
                                                   * roomMate.getPhoneNumber().
                                                   * length() != RoomMatesGUI.
                                                   * PHONENUMBER_LENGTH
                                                   */
                || roomMate.getBirthDay().after(new Date())) {
            throw new IllegalArgumentException();
        }
    }

    /**
     * 
     * @param roomMate
     *            to update
     * @param newRoomMate
     *            with new fields uptated
     * @throws IllegalArgumentException
     *             if args aren't ok
     */
    public void update(final RoomMate roomMate, final RoomMate newRoomMate) throws IllegalArgumentException {
        this.controlFields(newRoomMate);
        this.home.updateRoomMate(roomMate, newRoomMate);
    }

}
