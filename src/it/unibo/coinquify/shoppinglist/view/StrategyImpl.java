package it.unibo.coinquify.shoppinglist.view;

import java.awt.Checkbox;
import java.io.File;
import java.util.Map;

public class StrategyImpl implements Strategy {

    
    public StrategyImpl() {

    }

    public Map<Checkbox, Integer> refresh(Map<Checkbox, Integer> lCheck) {
        
    
        for (Checkbox c : lCheck.keySet()) {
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
