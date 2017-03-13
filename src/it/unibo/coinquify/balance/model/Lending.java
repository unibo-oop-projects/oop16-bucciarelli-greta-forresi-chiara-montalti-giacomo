package it.unibo.coinquify.balance.model;

import it.unibo.coinquify.roommates.model.RoomMate;

/**
 *
 *
 */
public interface Lending {
    /**
     * @return the debitor
     */
    RoomMate getDebitor();
 
    /**
     * @return the description
     */
    String getDescription();
}
