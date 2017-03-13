package it.unibo.coinquify.balance.model;

import java.io.Serializable;

import it.unibo.coinquify.roommates.model.RoomMate;

/**
 *
 *
 */
public class LendingImpl implements Lending, Serializable {

    private static final long serialVersionUID = 1L;
    private final String description;
    private final RoomMate debitor;

    /**
     * New Lending.
     * 
     * @param debitor 
     * @param description 
     */
    public LendingImpl(final RoomMate debitor, final String description) {
        this.debitor = debitor;
        this.description = description;
    }

    @Override
    public RoomMate getDebitor() {

        return this.debitor;
    }

    @Override
    public String getDescription() {

        return this.description;
    }

}
