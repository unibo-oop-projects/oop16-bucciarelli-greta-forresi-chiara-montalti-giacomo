package it.unibo.coinquify.file;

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

public class ItemFile implements Serializable {
    
/**
     * 
     */
    private static final long serialVersionUID = 608479737266128134L;

public ItemFile()  {}
    
public static void writeItems(final List<Item> items) throws IOException {
    final ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(new File("res/shoppinglist.txt")));

    for (final Item e : items) {
        oos.writeObject(e);
    }
    oos.writeObject(null);
    oos.close();
}

public static List<Item> readItems() throws ClassNotFoundException, IOException {
    final List<Item> items = new ArrayList<>();

    ObjectInputStream ois;
    try {
        ois = new ObjectInputStream(new FileInputStream(new File("res/shoppinglist.txt")));
    } catch (IOException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
        return items;
    }

    for (Object obj = ois.readObject(); obj != null; obj = ois.readObject()) {
        items.add((Item) obj);
    }
    ois.close();
    return items;
}
}
