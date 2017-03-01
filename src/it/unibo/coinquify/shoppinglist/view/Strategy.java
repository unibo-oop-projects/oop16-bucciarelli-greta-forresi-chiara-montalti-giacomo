package it.unibo.coinquify.shoppinglist.view;

import java.awt.Checkbox;
import java.io.File;
import java.util.List;
import java.util.Map;

public interface Strategy {

    Map<Checkbox, Integer> refresh(Map<Checkbox, Integer> lCheck);
    void createPDF(File file);
   // boolean isEmptyCheck(boolean flag);
}
