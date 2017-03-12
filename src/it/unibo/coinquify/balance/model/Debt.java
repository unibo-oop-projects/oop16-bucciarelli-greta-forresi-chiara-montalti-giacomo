package it.unibo.coinquify.balance.model;

import it.unibo.coinquify.roommates.model.RoomMate;

/**
 *
 *
 */
public interface Debt {

    /**
     * @return the debitor
     */
    RoomMate getDebitor();
    /**
     * @return the quantity
     */
    Double getQuantity();
    /**
     * @return the description
     */
    String getDescription();
}
