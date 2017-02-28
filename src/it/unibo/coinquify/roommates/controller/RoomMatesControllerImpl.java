package it.unibo.coinquify.roommates.controller;

import java.io.IOException;

import javax.naming.OperationNotSupportedException;

import it.unibo.coinquify.file.RoomMatesFile;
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
     */
    public void remove(final RoomMate rm) throws OperationNotSupportedException {
        if (this.home.getRoomMates().size() <= 1) {
            throw new OperationNotSupportedException();
        }
        this.home.deleteRoomMate(rm);
        /*TODO doesn't work try {
            RoomMatesFile.writeRoomMates(this.home.getRoomMates());
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }*/
    }

}
