package it.unibo.coinquify.roommates.controller;

import java.util.Date;

import javax.naming.OperationNotSupportedException;

import it.unibo.coinquify.home.Home;
import it.unibo.coinquify.roommates.model.RoomMate;
import it.unibo.coinquify.roommates.view.RoomMatesGUI;
import it.unibo.coinquify.utils.PhoneNumberPresentException;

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
    public void add(final RoomMate newRoomMate) throws IllegalArgumentException, PhoneNumberPresentException {
        try {
            this.controlFields(newRoomMate);
        } catch (final PhoneNumberPresentException e) {
            finallyAdd(newRoomMate);
            throw e;
        }
        finallyAdd(newRoomMate);
    }

    /**
     * @param newRoomMate
     */
    private void finallyAdd(final RoomMate newRoomMate) {
        this.home.addRoomMate(newRoomMate);
    }

    private void controlFields(final RoomMate roomMate) throws IllegalArgumentException, PhoneNumberPresentException {
        if (roomMate.getName() == null || roomMate.getSurname() == null || roomMate.getFiscalCode() == null
                || roomMate.getFiscalCode().length() != RoomMatesGUI.FISCALCODE_LENGTH
                || roomMate.getRoom() == null/* TODO || room not in home */
                || roomMate.getPhoneNumber() == null
                || roomMate.getPhoneNumber().length() > RoomMatesGUI.PHONENUMBER_MAX_LENGTH
                || roomMate.getPhoneNumber().length() < RoomMatesGUI.PHONENUMBER_MIN_LENGTH
                || roomMate.getBirthDay().after(new Date())) {
            throw new IllegalArgumentException();
        }
        //TODO guarda anche nei contatti GIACOMOOOOOOOOOOOOOO
        for (final RoomMate rm : this.home.getRoomMates()) {
            if (rm.getPhoneNumber().equals(roomMate.getPhoneNumber())) { 
                throw new PhoneNumberPresentException();
            }
        }

    }

    @Override
    public void update(final RoomMate roomMate, final RoomMate newRoomMate) throws IllegalArgumentException, PhoneNumberPresentException {
        this.controlFields(newRoomMate);
        try {
            this.controlFields(newRoomMate);
        } catch (final PhoneNumberPresentException e) {
            finallyUpdate(roomMate, newRoomMate);
            throw e;
        }
        finallyUpdate(roomMate, newRoomMate);
    }

    /**
     * @param roomMate
     * @param newRoomMate
     */
    private void finallyUpdate(final RoomMate roomMate, final RoomMate newRoomMate) {
        if (!roomMate.getName().equals(newRoomMate.getName())
                || !roomMate.getSurname().equals(newRoomMate.getSurname())) {
            this.home.refreshMansionsBtn(roomMate, newRoomMate);
        }
        this.home.updateRoomMate(roomMate, newRoomMate);
    }
}
