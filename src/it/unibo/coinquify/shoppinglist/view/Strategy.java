package it.unibo.coinquify.shoppinglist.view;

import java.awt.Checkbox;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;

import com.itextpdf.text.DocumentException;

public interface Strategy {

    Map<Checkbox, Integer> refresh(Map<Checkbox, Integer> lCheck);
    void createPDF(File file) throws FileNotFoundException, DocumentException, IOException;

  
}
