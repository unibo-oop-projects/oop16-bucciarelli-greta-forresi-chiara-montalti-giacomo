package it.unibo.coinquify.file;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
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
     * Write the list of events in the files.
     * 
     * @param events
     *            list
     * @throws IOException
     *             if there're problems
     */
    public static void writeEvents(final Set<Event> events) throws IOException {
        // TODO don't work
        /*final ObjectOutputStream oos = 

        // " + System.getProperty("files.separator") + "
        events.stream().forEach(e -> {
            try {
                oos.writeObject((Object) e);
            } catch (IOException e1) {
                // TODO Auto-generated catch block
                e1.printStackTrace();
            }
        });
        oos.close();*/
    }

    /**
     * 
     * @return list of all events in the files
     * @throws FileNotFoundException
     *             if don't found the files
     * @throws IOException
     *             if there's an io exception
     * @throws ClassNotFoundException
     *             if the Event class isn't found
     */
    public static Set<Event> readEvents() throws FileNotFoundException, IOException, ClassNotFoundException {
        final Set<Event> events = new HashSet<>();
       /* final ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(EventFile.class.getClassLoader().getResource("/files/events.txt").getFile()));
        Event e;
        while ((e = (Event) ois.readObject()) != null) {
            events.add(e);
        }
        ois.close();*/
        return events;
    }
}
