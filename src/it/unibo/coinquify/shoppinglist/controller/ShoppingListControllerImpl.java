package it.unibo.coinquify.shoppinglist.controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import it.unibo.coinquify.file.Constants;
import it.unibo.coinquify.file.ItemFile;
import it.unibo.coinquify.shoppinglist.model.Item;
import it.unibo.coinquify.shoppinglist.model.ItemImpl;
import it.unibo.coinquify.shoppinglist.model.ShoppingList;
import it.unibo.coinquify.shoppinglist.model.ShoppingListImpl;

public class ShoppingListControllerImpl implements ShoppingListController {
    private final ShoppingList shoppingList;

    /**
     * create a new ShoppingList controller.
     * 
     * @throws IOException
     *             if there's an IO exception
     * @throws ClassNotFoundException
     *             if the class isn't found
     * @throws FileNotFoundException
     *             if the files isn't found
     */
    public ShoppingListControllerImpl() throws FileNotFoundException, ClassNotFoundException, IOException {
        if (ItemFile.read().isEmpty()) {
            this.shoppingList = new ShoppingListImpl();
        } else {
            this.shoppingList = new ShoppingListImpl(ItemFile.read());
        }
    }

    /*
     * Save each file update
     * 
     * @throws IOException
     */
    @Override
    public void saveAll() throws IOException {
        ItemFile.write(this.shoppingList.getItems());
       
    }
    

    @Override
    public void addItem(final String item, final String quantity) throws IllegalArgumentException {
        
        this.controlFields(item, quantity);
        this.shoppingList.addItem(new ItemImpl(item, quantity));
    }

    /**
     * @param item's
     *            name
     * @param quantity
     *            of the item
     *
     */
    private void controlFields(final String item, final String quantity) {
        if (item == null || quantity == null || Integer.valueOf(quantity)<0 ) {
            throw new IllegalArgumentException();
        }
    }
    
   
    /*
     * 
     * @param item's
     *            name
     * @param quantity
     * 
     * remove an element from shoppingList
     * 
     * */
    public void remove(final String item, final String quantity) {
        this.shoppingList.remove( new ItemImpl(item, quantity));
    }

    @Override
    public List<Item> getItems() {
        return this.shoppingList.getItems();
    }

    /**
     * @param item
     * @param item's
     *            name
     * @param quantity
     *            of the item
     *
     */
    @Override
    public void update(final Item item, final String itemString, final String quantity)
            throws IllegalArgumentException {
        this.controlFields(itemString, quantity);
        this.shoppingList.updateItem(item, new ItemImpl(itemString, quantity));
    }
    
    /**
     * @param List<item> with the refresh elements
     * 
     *
     */
    @Override
    public void refresh(List<Item> itemList) {
        this.shoppingList.removeAll();
        for(Item i : itemList){
        this.shoppingList.addItem(i);
        }
        
        
    }
    
    
}
