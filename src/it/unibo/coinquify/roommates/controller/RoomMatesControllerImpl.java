package it.unibo.coinquify.roommates.controller;

import java.util.Date;

import javax.naming.OperationNotSupportedException;

import it.unibo.coinquify.home.Home;
import it.unibo.coinquify.roommates.model.RoomMate;
import it.unibo.coinquify.roommates.view.RoomMatesGUI;

/**
 * Room mate controller implementation.
 */
public class RoomMatesControllerImpl implements RoomMatesController {

    private final Home home;

    /**
     * 
     * @param home
     *            instance
     */
    public RoomMatesControllerImpl(final Home home) {
        this.home = home;
    }

    @Override
    public void remove(final RoomMate rm) throws OperationNotSupportedException, IllegalArgumentException {
        if (this.home.getRoomMates().size() <= 1) {
            throw new OperationNotSupportedException();
        }
        this.home.deleteRoomMate(rm);
    }

    @Override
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
        /*
         * for(RoomMate rm : this.home.getRoomMates()) {
         * if(rm.getPhoneNumber().equals(roomMate.getPhoneNumber())) { // TODO
         * throw new } }
         */
    }

    @Override
    public void update(final RoomMate roomMate, final RoomMate newRoomMate) throws IllegalArgumentException {
        this.controlFields(newRoomMate);
        if (!roomMate.getName().equals(newRoomMate.getName())
                || !roomMate.getSurname().equals(newRoomMate.getSurname())) {
            this.home.refreshMansionsBtn(roomMate, newRoomMate);
        }
        this.home.updateRoomMate(roomMate, newRoomMate);
    }
}
