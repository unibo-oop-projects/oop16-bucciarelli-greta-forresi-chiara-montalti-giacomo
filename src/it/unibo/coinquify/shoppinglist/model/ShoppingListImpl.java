package it.unibo.coinquify.shoppinglist.model;

import java.util.ArrayList;
import java.util.List;

public class ShoppingListImpl implements ShoppingList {

    private final List<Item> listItem;

    public ShoppingListImpl() {
        this.listItem = new ArrayList<>();
    }

    public ShoppingListImpl(final List<Item> lItem) {
        this.listItem = new ArrayList<>(lItem);
    }

    @Override
    public List<Item> getItems() {
        return this.listItem;
    }

    @Override
    public void addItem(final Item item) {
        this.listItem.add(item);
    }

    @Override
    public void updateItem(final Item item, final ItemImpl itemImpl) {
        this.listItem.add(item);
        this.listItem.remove(itemImpl);
    }

    @Override
    public void remove(Item item) {
       this.listItem.remove(item);
        
    }

    @Override
    public void removeAll() {
        List<Item> res = new ArrayList<>(listItem);
        for(Item i : res){
            this.listItem.remove(i);
        }
         
     }
        
    }


