package it.unibo.coinquify.shoppinglist.view;


import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import javax.swing.JCheckBox;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

public class StrategyImpl implements Strategy {
    private String l = null;

    public StrategyImpl() {
    }

    public Map<JCheckBox, Integer> refresh(Map<JCheckBox, Integer> lCheck) {

        Set<JCheckBox> res = new HashSet<>(lCheck.keySet());
        for (JCheckBox c : res) {
            if (c.isSelected()) {
                lCheck.remove(c);
            }
        }
        return lCheck;
    }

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
