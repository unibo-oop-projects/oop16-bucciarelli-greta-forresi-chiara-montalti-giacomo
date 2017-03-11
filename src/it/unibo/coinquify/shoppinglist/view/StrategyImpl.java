package it.unibo.coinquify.shoppinglist.view;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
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

<<<<<<< HEAD
import it.unibo.coinquify.file.FilePathsConstants;
import it.unibo.coinquify.shoppinglist.controller.ShoppingListController;
=======
import it.unibo.coinquify.file.Constants;
>>>>>>> feature/shoppinglist
import it.unibo.coinquify.shoppinglist.model.Item;

public class StrategyImpl implements Strategy {
    private String l = " ";

    public StrategyImpl() {
    }

    public void refresh(final Map<JCheckBox, Integer> lCheck, final List<Item> lItem) {

        Set<JCheckBox> res = new HashSet<>(lCheck.keySet());
        List<Item> tmp = new ArrayList<>(lItem);
        for (JCheckBox c : res) {

            if (c.isSelected()) {

                lCheck.remove(c);

                for (Item i : tmp) {
                    if (i.getItem().equals(c.getText())) {
                        lItem.remove(i);

                    }
                }

            }

            try {
<<<<<<< HEAD
                FileWriter fw = new FileWriter(FilePathsConstants.SHOPPING_LIST1);
=======
                FileWriter fw = new FileWriter(Constants.SHOPPING_LIST);
>>>>>>> feature/shoppinglist
                fw.close();
            } catch (IOException e) {

                e.printStackTrace();
            }

        }

    }

    public void createPDF() throws DocumentException, IOException {
        Document documentPDF = new Document(PageSize.A4);
        PdfWriter.getInstance(documentPDF, new FileOutputStream(
                System.getProperty("user.home") + System.getProperty("file.separator") + "shoppinglist.pdf"));

        BufferedReader out = new BufferedReader(new FileReader(Constants.SHOPPING_LIST));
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
            System.out.println(l);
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
