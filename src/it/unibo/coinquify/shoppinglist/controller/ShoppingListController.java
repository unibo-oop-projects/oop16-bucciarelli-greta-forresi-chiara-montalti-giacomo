package it.unibo.coinquify.shoppinglist.controller;

import java.io.IOException;
import java.util.List;
import java.util.Optional;


import it.unibo.coinquify.shoppinglist.model.Item;

public interface ShoppingListController {

    void saveAll() throws IOException;
    
    void addEvent(String items, String quantity) throws IllegalArgumentException;
    
    List<Item> getEvents(Optional<Item> item);
    
    void update(Item item) throws IllegalArgumentException;
    

}
