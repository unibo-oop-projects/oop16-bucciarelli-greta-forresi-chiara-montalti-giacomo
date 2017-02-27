package it.unibo.coinquify.shoppinglist.model;

import java.text.DateFormat;

public class ItemImpl implements Item {
    private String item;
    private String quantity;

    public ItemImpl(String item, String quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    @Override
    public String getItem() {
        
        return this.item;
    }

    @Override
    public String getQuantity() {
       
        return this.quantity;
    }

    @Override
    public void setItem(final String item) {
       this.item=item;

    }

    @Override
    public void setQuantty(final String quantity) {
        this.quantity=quantity;

    }
    
    public String toString(){
        
        return "Prodotto = " + this.getItem()+ "\nQuantità = "
                + this.getQuantity();
    }

}
