package it.unibo.coinquify.shoppinglist.view;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import javax.swing.JCheckBox;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import it.unibo.coinquify.shoppinglist.controller.ShoppingListController;
import it.unibo.coinquify.shoppinglist.model.Item;
import it.unibo.coinquify.shoppinglist.model.ItemImpl;

//import it.unibo.coinquify.shoppinglist.controller.ShoppingListController;

public class StrategyImpl implements Strategy {
    private String i = " ";
    private String q = "0";
    private String l = null;
    private boolean flag = false;
    private boolean flag1 = false;
    List<Item> tmp = new ArrayList<>();

    public StrategyImpl() {
    }

    public void refresh(Map<JCheckBox, Integer> lCheck, ShoppingListController controller) {

        Set<JCheckBox> res = new HashSet<>(lCheck.keySet());

        for (JCheckBox c : res) {

            if (c.isSelected()) {
                lCheck.remove(c); // rimuovo l'elemento dalla mappa

            }
            Set<Entry<JCheckBox, Integer>> res1 = new HashSet<>(lCheck.entrySet());
            for (Entry<JCheckBox, Integer> i : res1) {
                tmp.add(new ItemImpl(i.getKey().getText(), String.valueOf(i.getValue())));
            }

            // svuoto il file
            try {
                FileWriter fw = new FileWriter("res\\shoppinglist.bin");
                fw.close();
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            controller.refresh(tmp);

        }

    }

    public void createPDF(final File file) throws DocumentException, IOException {
        Document documentPDF = new Document(PageSize.A4);
        PdfWriter.getInstance(documentPDF, new FileOutputStream("ShoppingList.pdf")); // metterlo nella home del computer
        BufferedReader out = new BufferedReader(new FileReader(file));
        documentPDF.open();
        documentPDF.addTitle("LISTA DELLA SPESA");
        
        while ((l = out.readLine()) != null) {
            documentPDF.add(new Paragraph(l));
            documentPDF.add(new Paragraph("/n"));
        }
        
        documentPDF.addAuthor("COINQUITEAM");
        documentPDF.close();
        out.close();
    }



}
