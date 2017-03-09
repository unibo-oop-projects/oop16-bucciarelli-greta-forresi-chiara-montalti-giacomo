package it.unibo.coinquify.tests;

import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Assert;

import it.unibo.coinquify.shoppinglist.model.Item;
import it.unibo.coinquify.shoppinglist.model.ItemImpl;
import it.unibo.coinquify.shoppinglist.model.ShoppingList;
import it.unibo.coinquify.shoppinglist.model.ShoppingListImpl;

public class TestShoppingList {
    
    private static final String NO_EXCEPTION = "Shouldn't have thrown an exception";
    private static final String ITEM = "Pane";
    private static final String QUANT = "6";
    private static final String QUANT_MINORE = "-6";


    @org.junit.Test
    public void testSingleItem() {
      
           final Item itemPane = new ItemImpl(ITEM, QUANT);
           
           assertTrue(itemPane.getItem().equals(ITEM));
           assertFalse(itemPane.getQuantity().equals(QUANT_MINORE));
           
           assertEquals(itemPane.getItem(), "Pane");
           assertNotEquals(itemPane.getQuantity(), "-6");
           
    }

    // COSE CHE DOVREI TESTARE
//    -inserimenti
//    - vari elementi da aggiungere
//    - da eliminare
//    - se inserisco un campo sbagliato
 //   - inserire un elemento già presente
}
