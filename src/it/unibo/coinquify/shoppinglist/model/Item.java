package it.unibo.coinquify.shoppinglist.model;

/**
 * item interface.
 */

public interface Item {

    String getItem();

    String getQuantity();

    void setItem(final String item);

    void setQuantty(final String quantity);
    
    String toString();
}
