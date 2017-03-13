package it.unibo.coinquify.balance.view;

import java.util.List;

import it.unibo.coinquify.balance.model.Debt;

/**
 *
 *
 */
public interface Strategy {

    /**
     * 
     *refresh the list. 
     *
     * @param listDebts 
     */
    void refresh(List<Debt> listDebts);
}
