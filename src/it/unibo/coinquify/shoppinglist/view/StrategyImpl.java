package it.unibo.coinquify.shoppinglist.view;

import java.awt.Checkbox;
import java.io.File;
import java.util.List;

public class StrategyImpl implements Strategy {

    public StrategyImpl() {

    }

    public List<Checkbox> refresh(List<Checkbox> lCheck) {
        
       
        for (Checkbox c : lCheck) {
            if (c.getState()) {
                lCheck.remove(c);
            }
            

        }
        return lCheck;
    }
/*
    public boolean isEmptyCheck(boolean flag){
       
        return flag;
    }*/
    
    public void createPDF(File file) {

    }

}
