package it.unibo.coinquify.shoppinglist.controller;

import java.io.IOException;
import java.util.List;

import it.unibo.coinquify.shoppinglist.model.Item;

public interface ShoppingListController {

    void saveAll() throws IOException;

    void addItem(String items, String quantity) throws IllegalArgumentException;

    List<Item> getItems();

    void update(Item item, String itemString, String quantity) throws IllegalArgumentException;
    
    void remove(String item, String quantity);
    
    void refresh(List<Item> itemList);
   

}
