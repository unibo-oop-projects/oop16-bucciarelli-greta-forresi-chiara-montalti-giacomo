package it.unibo.coinquify.mansionsmng.controller;

import it.unibo.coinquify.mansionsmng.model.Mansion;
import it.unibo.coinquify.roommates.model.RoomMate;


/**
 * Mansion manager controller interface.
 */
public interface MansionMangerController {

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
    Mansion addMansion(Mansion mansion, RoomMate roomMate) throws IllegalArgumentException;

    /**
     * 
     * @param mansion
     *            to delete
     * @param rm
     *            room mate of mansion
     */
    void deleteMansion(Mansion mansion, RoomMate rm);

}