package it.unibo.coinquify.shoppinglist.view;
 
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.swing.JCheckBox;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import it.unibo.coinquify.file.Constants;


public class StrategyImpl implements Strategy {
    private String l = " ";
    

    public StrategyImpl() {
    }

    public void refresh(Map<JCheckBox, Integer> lCheck) {

        Set<JCheckBox> res = new HashSet<>(lCheck.keySet());

        for (JCheckBox c : res) {

            if (c.isSelected()) {
                lCheck.remove(c); 

            }
            
            try {
                FileWriter fw = new FileWriter(Constants.SHOPPING_LIST1);
                fw.close();
            } catch (IOException e) {

                e.printStackTrace();
            }
          

        }

    }

    public void createPDF(final File file) throws DocumentException, IOException {
        Document documentPDF = new Document(PageSize.A4);
        PdfWriter.getInstance(documentPDF, new FileOutputStream(
        System.getProperty("user.home") + System.getProperty("file.separator") + "shoppinglist.pdf")); 
        
        BufferedReader out = new BufferedReader(new FileReader(file));
        documentPDF.open();

        Font font1 = new Font();
        font1.setStyle(Font.NORMAL);
        font1.setSize(11);

        Font font2 = new Font();
        font2.setStyle(Font.BOLD);
        font2.setSize(14);

        documentPDF.add(new Paragraph("\n"));
        Paragraph title = new Paragraph("LISTA DELLA SPESA", font2);
        title.setAlignment(Element.ALIGN_CENTER);
        documentPDF.add(title);
        documentPDF.add(new Paragraph("\n"));

        while ((l = out.readLine()) != null) {
            Paragraph para = new Paragraph(l + " " + out.readLine() + "\n", font1);
            para.setAlignment(Element.ALIGN_JUSTIFIED);
            documentPDF.add(para);
        }
        
        Paragraph author = new Paragraph("Creato da Coinquify", font2);
        font2.setSize(10);
        author.setAlignment(Element.ALIGN_CENTER);
        documentPDF.add(new Paragraph("\n"));
        documentPDF.add(new Paragraph("\n"));
        documentPDF.add(author);
        documentPDF.close();
        out.close();
    }

}
