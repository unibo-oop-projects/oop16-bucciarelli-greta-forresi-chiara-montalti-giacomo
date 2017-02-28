package it.unibo.coinquify.roommates.controller;

import javax.naming.OperationNotSupportedException;

import it.unibo.coinquify.home.Home;
import it.unibo.coinquify.roommates.model.RoomMate;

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

}
