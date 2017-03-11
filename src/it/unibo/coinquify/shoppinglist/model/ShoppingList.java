package it.unibo.coinquify.shoppinglist.model;

import java.util.List;

/**
 * Shared ShoppingList.
 */
public interface ShoppingList {
    /**
     * 
     * @return the list of all items
     */
    List<Item> getItems();

    /**
     * Add an item to shopping list.
     * 
     * @param item
     *            to add
     */
    void addItem(Item item);

    void updateItem(final Item item, final ItemImpl itemImpl);

    void remove(Item item);

    void removeAll();

}
