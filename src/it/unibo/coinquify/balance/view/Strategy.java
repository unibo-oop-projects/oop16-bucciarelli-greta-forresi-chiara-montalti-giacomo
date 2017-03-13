package it.unibo.coinquify.balance.view;

import java.util.List;

import it.unibo.coinquify.balance.model.Debt;

/**
 * 
 *
 */
public interface Strategy {

    /**
     * @param listDebts 
     * @param listRoomMate
     */
    void refresh(List<Debt> listDebts);
}
