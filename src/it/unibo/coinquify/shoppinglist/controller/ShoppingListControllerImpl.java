package it.unibo.coinquify.shoppinglist.controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
 
import it.unibo.coinquify.file.EventFile;
import it.unibo.coinquify.file.ItemFile;
import it.unibo.coinquify.shoppinglist.model.Item;
import it.unibo.coinquify.shoppinglist.model.ItemImpl;
import it.unibo.coinquify.shoppinglist.model.ShoppingList;
import it.unibo.coinquify.shoppinglist.model.ShoppingListImpl;

public class ShoppingListControllerImpl implements ShoppingListController{
    private final ShoppingList shoppingList;
    
    public ShoppingListControllerImpl() throws FileNotFoundException, ClassNotFoundException, IOException {
        if (EventFile.readEvents().isEmpty()) {
            this.shoppingList = new ShoppingListImpl();
        } else {
            this.shoppingList = new ShoppingListImpl(ItemFile.readItems());
        }
    }
    
    @Override
    public void saveAll() throws IOException {
      ItemFile.writeItems(this.shoppingList.getItems());
    }

    @Override
    public void addItem(String item, String quantity) throws IllegalArgumentException {
        
       
        controlFields( item, quantity); //TODO: finire qui - addItem
        this.shoppingList.addItem(new ItemImpl(item, quantity));
    }

    
    
    private void controlFields(String item, String quantity){
        
       //TODO: finire qui - Che controlli posso fare???????  
        // controllo che nella quantità ci sia un numero e che
    }
    
    @Override
    public List<Item> getItems() {
       
        return this.shoppingList.getItems();
    }

    @Override
    public void update(Item item, String itemString, String quantity) throws IllegalArgumentException {
        controlFields(itemString, quantity);
        this.shoppingList.updateItem(item, new ItemImpl(itemString, quantity));
    }
}
