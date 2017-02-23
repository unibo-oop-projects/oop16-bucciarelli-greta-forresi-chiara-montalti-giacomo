package it.unibo.coinquify.file;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import it.unibo.coinquify.calendar.model.Event;
import it.unibo.coinquify.calendar.model.EventImpl;
import it.unibo.coinquify.calendar.model.TimeImpl;
import it.unibo.coinquify.home.Person;
import it.unibo.coinquify.calendar.model.Time;

/**
 * Read and write events.
 */
public final class EventFile {
    /**
     * 
     */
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
     * @throws FileNotFoundException
     *             if don't found the files
     * @throws IOException
     *             if there's an io exception
     * @throws ClassNotFoundException
     *             if the Event class isn't found
     */
    public static List<Event> readEvents() throws FileNotFoundException, IOException, ClassNotFoundException {
        final List<Event> events = new ArrayList<>();
        // TODO problemi con file vuoto
        /*
         * populate EventFile.writeEvents(new ArrayList<Event>(
         * Arrays.asList(new EventImpl(new Date(), (Time) new TimeImpl(18, 22),
         * (Time) new TimeImpl(22, 23), "title", "description", "location",
         * (Person) RoomMatesFile.readRoomMates().toArray()[0]))));
         */
        final ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File("res/events.txt")));
        // TODO " + System.getProperty("files.separator") + "
        Object obj;
        while ((obj = ois.readObject()) != null) {
            events.add((Event) obj);
        }
        ois.close();
        return events;
    }
}
