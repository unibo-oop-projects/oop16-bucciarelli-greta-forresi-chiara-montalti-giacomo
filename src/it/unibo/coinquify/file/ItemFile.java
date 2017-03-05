package it.unibo.coinquify.file;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import it.unibo.coinquify.shoppinglist.model.Item;
import it.unibo.coinquify.shoppinglist.model.ItemImpl;

/**
 * Read and write Items.
 */
public class ItemFile implements Serializable {

    private static final long serialVersionUID = 608479737266128134L;

    public ItemFile() {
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
            oos.writeObject("\n");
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
