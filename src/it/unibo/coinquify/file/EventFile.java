package it.unibo.coinquify.file;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

import it.unibo.coinquify.calendar.model.Event;

/**
 * Read and write events.
 */
public final class EventFile {
    private EventFile() {
    }

    /**
     * Write the list of events in the files.
     * 
     * @param events
     *            list
     * @throws IOException
     *             if there're problems
     */
    public static void writeEvents(final List<Event> events) throws IOException {
        final ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(new File("res/events.txt")));

        // TODO " + System.getProperty("files.separator") + "
        for (final Event e : events) {
            oos.writeObject(e);
        }
        oos.writeObject(null);
        oos.close();
    }

    /**
     * 
     * @return list of all events in the files
     * @throws IOException
     *             in reading
     * @throws ClassNotFoundException
     *             if class don't found
     */
    public static List<Event> readEvents() throws ClassNotFoundException, IOException {
        final List<Event> events = new ArrayList<>();

        ObjectInputStream ois;
        try {
            ois = new ObjectInputStream(new FileInputStream(new File("res/events.txt")));
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return events;
        }

        for (Object obj = ois.readObject(); obj != null; obj = ois.readObject()) {
            events.add((Event) obj);
        }
        ois.close();
        // TODO " + System.getProperty("files.separator") + "
        return events;
    }
}
