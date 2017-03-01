package it.unibo.coinquify.roommates.controller;

import javax.naming.OperationNotSupportedException;

import it.unibo.coinquify.roommates.model.RoomMate;

/**
 * Room mates controller interface.
 */
public interface RoomMatesController {

    /**
     * 
     * @param rm
     *            to delete
     * @throws OperationNotSupportedException
     *             can't delete last room mate
     * @throws IllegalArgumentException
     *             if can't remove all
     */
    void remove(RoomMate rm) throws OperationNotSupportedException, IllegalArgumentException;

    /**
     * Try to add new room mate.
     * 
     * @param newRoomMate
     *            new room mate
     * @throws IllegalArgumentException
     *             if args aren't ok
     */
    void add(RoomMate newRoomMate) throws IllegalArgumentException;

    /**
     * 
     * @param roomMate
     *            to update
     * @param newRoomMate
     *            with new fields uptated
     * @throws IllegalArgumentException
     *             if args aren't ok
     */
    void update(RoomMate roomMate, RoomMate newRoomMate) throws IllegalArgumentException;

}