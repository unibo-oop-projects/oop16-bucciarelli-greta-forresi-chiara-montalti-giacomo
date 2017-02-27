package it.unibo.coinquify.shoppinglist.controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
 
import it.unibo.coinquify.file.EventFile;
import it.unibo.coinquify.shoppinglist.model.Item;
import it.unibo.coinquify.shoppinglist.model.ShoppingList;
import it.unibo.coinquify.shoppinglist.model.ShoppingListImpl;

public class ShoppingListControllerImpl implements ShoppingListController{
    private final ShoppingList shoppingList;
    
    public ShoppingListControllerImpl() throws FileNotFoundException, ClassNotFoundException, IOException {
        if (EventFile.readEvents().isEmpty()) {
            this.shoppingList = new ShoppingListImpl();
        } else {
            this.shoppingList = new ShoppingListImpl(/*ItemsFile.readItems()*/);
        }
    }
    
    @Override
    public void saveAll() throws IOException {
      /*  ItemsFile.writeItems(this.shoppingList.getItems());*/
    }

    @Override
    public void addEvent(String items, String quantity) throws IllegalArgumentException {
        
        
    }

    @Override
    public List<Item> getEvents(Optional<Item> item) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void update(Item item) throws IllegalArgumentException {
        // TODO Auto-generated method stub
        
    }
}
