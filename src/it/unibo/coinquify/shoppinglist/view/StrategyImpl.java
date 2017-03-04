package it.unibo.coinquify.shoppinglist.view;


import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import javax.swing.JCheckBox;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

//import it.unibo.coinquify.shoppinglist.controller.ShoppingListController;

public class StrategyImpl implements Strategy {
    private String l = null;
    private Map<JCheckBox, Integer> lRem = new HashMap<>();

    public StrategyImpl() {
    }

    public Map<JCheckBox, Integer> refresh(Map<JCheckBox, Integer> lCheck) {

     //   Set<Entry<JCheckBox, Integer>> res = new HashSet<>(lCheck.entrySet());
        Set<JCheckBox> res = new HashSet<>(lCheck.keySet());
     //   for (Entry<JCheckBox, Integer> c : res) {
        for(JCheckBox c : res){
          //  if (c.getKey().isSelected()) {
                if(c.isSelected()){
                lCheck.remove(c); //rimuovo l'elemento dalla mappa
                
               /* lRem.put(c.getKey(), c.getValue());*/
            }
        }
        return lCheck;
    }
    /*
    public ShoppingListController refreshController(ShoppingListController cont) throws FileNotFoundException, ClassNotFoundException, IOException{
        Set<Entry<JCheckBox, Integer>> res1 = new HashSet<>(lRem.entrySet());
        for (Entry<JCheckBox, Integer> c : res1) {
            cont.remove(c.getKey().getText(), String.valueOf(c.getValue()));
        }
        
        return cont;
        
    }*/
 

    public void createPDF(final File file) throws DocumentException, IOException {
        Document documentPDF = new Document(PageSize.A4);
        PdfWriter.getInstance(documentPDF, new FileOutputStream("ShoppingList.pdf"));
        BufferedReader out = new BufferedReader(new FileReader(file));
        documentPDF.open();

        while ((l = out.readLine()) != null) {
            documentPDF.add(new Paragraph(l));
            documentPDF.add(new Paragraph("/n"));
        }
        
        documentPDF.close();
        out.close();
    }

}
