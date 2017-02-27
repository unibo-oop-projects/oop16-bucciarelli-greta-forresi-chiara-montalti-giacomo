package it.unibo.coinquify.file;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.List;

import it.unibo.coinquify.calendar.model.Event;

public class ItemFile {
    
public ItemFile() {}
    
public static void writeEvents(final List<Event> events) throws IOException {
    final ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(new File("res/events.txt")));

    for (final Event e : events) {
        oos.writeObject(e);
    }
    oos.writeObject(null);
    oos.close();
}
}
