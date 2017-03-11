package it.unibo.coinquify.file;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import javax.swing.JCheckBox;

import it.unibo.coinquify.shoppinglist.model.Item;
import it.unibo.coinquify.shoppinglist.model.ItemImpl;

/**
 * Read and write Items.
 */
public final class ItemFile implements Serializable {

    private static final long serialVersionUID = 608479737266128134L;

    private ItemFile() {
    }

    /**
     * @return List<Item>
     * @throws IOException
     */
    public static List<Item> read() throws IOException {
        String i = " ", q = "0";
        List<Item> res = new ArrayList<>();
        // Map<JCheckBox, Integer> res = new HashMap<>();

        try (BufferedReader out = new BufferedReader(new FileReader(FilePathsConstants.SHOPPING_LIST))) {

            while ((i = out.readLine()) != null) {
                q = out.readLine();
                res.add(new ItemImpl(i, q));
            }

        } catch (FileNotFoundException e) {
            // TODO riguarda
            return res;
        }
        return res;
    }

    /**
     * @param tmp
     */
    public static void write(final Map<JCheckBox, Integer> tmp){
        Set<Entry<JCheckBox, Integer>> res = new HashSet<>(tmp.entrySet());
        boolean flag1 = false;
        try (BufferedWriter in = new BufferedWriter(new FileWriter(FilePathsConstants.SHOPPING_LIST))) {
            for (Entry<JCheckBox, Integer> i : res) {
                for (int o = 0; o < 2; o++) {
                    if (!flag1) {
                        in.write(i.getKey().getText());
                        in.newLine();
                        flag1 = true;
                    } else {
                        in.write(String.valueOf(i.getValue()));
                        in.newLine();
                        flag1 = false;
                    }
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
