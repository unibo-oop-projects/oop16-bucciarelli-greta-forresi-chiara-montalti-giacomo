package it.unibo.coinquify.shoppinglist.view;

import java.awt.Checkbox;
import java.io.File;
import java.util.List;

public interface Strategy {

    List<Checkbox> refresh(List<Checkbox> lCheck);
    void createPDF(File file);
   // boolean isEmptyCheck(boolean flag);
}
