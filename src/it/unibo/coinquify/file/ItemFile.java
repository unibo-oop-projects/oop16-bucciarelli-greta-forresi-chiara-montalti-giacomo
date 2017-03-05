package it.unibo.coinquify.file;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

import javax.swing.JCheckBox;

import it.unibo.coinquify.shoppinglist.model.Item;
import it.unibo.coinquify.shoppinglist.model.ItemImpl;

/**
 * Read and write Items.
 */
public class ItemFile implements Serializable {

    private static final long serialVersionUID = 608479737266128134L;

    private ItemFile() {
    }
    

    public static Map<JCheckBox, Integer> read(File file) throws IOException {
        String i = " ", q = "0";
        Map<JCheckBox, Integer> res = new HashMap<>();

        try (BufferedReader out = new BufferedReader(new FileReader(file))) {

            while ((i = out.readLine()) != null) {

               // if (!flag) {
                   //flag = true;
               // } else {
                    q = out.readLine();
                    //flag = false;
                //}

                res.put(new JCheckBox(i, false), Integer.parseInt(q));
            }

        } catch (FileNotFoundException e) {

            e.printStackTrace();
        }
        return res;
    }

    public static void write(Map<JCheckBox, Integer> tmp, File file) {
        Set<Entry<JCheckBox, Integer>> res = new HashSet<>(tmp.entrySet());
        boolean flag1 = false;
        try (BufferedWriter in = new BufferedWriter(new FileWriter(file))) {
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

    /**
     * 
     * @throws IOException
     *             in writing
     */
    public static void writeItems(final List<Item> items) throws IOException {
        final ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(new File("res\\shoppinglist.bin")));
        Item itemEmpty = new ItemImpl(" ", " ");
        if (items.isEmpty()) {
            oos.writeObject(itemEmpty);
        }
        for (final Item e : items) {
            oos.writeObject(e);
            
        }
        oos.writeObject(null);
        oos.close();
    }

    /**
     * 
     * @return list of all items in the files
     * @throws IOException
     *             in reading
     * @throws ClassNotFoundException
     *             if class don't found
     */
    public static List<Item> readItems() throws ClassNotFoundException, EOFException, IOException {
        final List<Item> items = new ArrayList<>();

        ObjectInputStream ois = null;
        try {

            ois = new ObjectInputStream(new FileInputStream(new File("res\\shoppinglist.bin")));
        } catch (EOFException e) {

            writeItems(items);
            return items;
        } catch (IOException e2) {

            e2.printStackTrace();
            return items;
        }

        for (Object obj = ois.readObject(); obj != null; obj = ois.readObject()) {
            items.add((Item) obj);
        }
        ois.close();
        return items;
    }
}
