package it.unibo.coinquify.shoppinglist.view;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;
import javax.swing.JCheckBox;
import com.itextpdf.text.DocumentException;
import it.unibo.coinquify.shoppinglist.controller.ShoppingListController;


public interface Strategy {

    void refresh(final Map<JCheckBox, Integer> lCheck, final ShoppingListController controller);
    void createPDF(File file) throws FileNotFoundException, DocumentException, IOException;
   
}
