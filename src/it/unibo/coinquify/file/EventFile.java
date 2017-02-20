package it.unibo.coinquify.file;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashSet;
import java.util.Set;

import it.unibo.coinquify.calendar.model.Event;

/**
 * 
 */
public final class EventFile {
    /**
     * 
     */
    private EventFile() {
        // TODO Auto-generated constructor stub
    }

    /**
     * Write the list of events in the file.
     * 
     * @param events
     *            list
     * @throws IOException
     *             if there're problems
     */
    public static void writeEvents(final Set<Event> events) throws IOException {
        //TODO don't work
        final ObjectOutputStream oos = new ObjectOutputStream(new BufferedOutputStream(
                new FileOutputStream("res/events.txt")));
        //" + System.getProperty("file.separator") + "
        events.stream().forEach(e -> {
            try {
                oos.writeObject((Object) e);
            } catch (IOException e1) {
                // TODO Auto-generated catch block
                e1.printStackTrace();
            }
        });
        oos.close();
    }

    /**
     * 
     * @return list of all events in the file
     * @throws FileNotFoundException
     *             if don't found the file
     * @throws IOException
     *             if there's an io exception
     * @throws ClassNotFoundException
     *             if the Event class isn't found
     */
    public static Set<Event> readEvents() throws FileNotFoundException, IOException, ClassNotFoundException {
        final Set<Event> events = new HashSet<>();
        final ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(
                new FileInputStream(EventFile.class.getResource("res/events.txt").getPath())));
        Event e;
        while ((e = (Event) ois.readObject()) != null) {
            events.add(e);
        }
        ois.close();
        return events;
    }
}
