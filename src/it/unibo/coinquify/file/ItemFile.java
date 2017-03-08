package it.unibo.coinquify.file;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

import javax.swing.JCheckBox;



/**
 * Read and write Items.
 */
public final class ItemFile implements Serializable {

    private static final long serialVersionUID = 608479737266128134L;

    private ItemFile() {
    }

    public static Map<JCheckBox, Integer> read(File file) throws IOException {
        String i = " ", q = "0";
        Map<JCheckBox, Integer> res = new HashMap<>();

        try (BufferedReader out = new BufferedReader(new FileReader(Constants.SHOPPING_LIST))) {

            while ((i = out.readLine()) != null) {
                q = out.readLine();
                res.put(new JCheckBox(i, false), Integer.parseInt(q));
            }

        } catch (FileNotFoundException e) {
            // TODO riguarda
            return res;
        }
        return res;
    }

    public static void write(Map<JCheckBox, Integer> tmp, File file) {
        Set<Entry<JCheckBox, Integer>> res = new HashSet<>(tmp.entrySet());
        boolean flag1 = false;
        try (BufferedWriter in = new BufferedWriter(new FileWriter(Constants.SHOPPING_LIST))) {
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
