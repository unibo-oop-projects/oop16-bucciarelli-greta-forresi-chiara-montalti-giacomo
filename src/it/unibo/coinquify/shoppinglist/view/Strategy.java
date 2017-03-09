package it.unibo.coinquify.shoppinglist.view;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import javax.swing.JCheckBox;
import com.itextpdf.text.DocumentException;

import it.unibo.coinquify.shoppinglist.model.Item;

public interface Strategy {

    void refresh(final Map<JCheckBox, Integer> lCheck, final List<Item> lItem);
    void createPDF() throws FileNotFoundException, DocumentException, IOException;
   
}
