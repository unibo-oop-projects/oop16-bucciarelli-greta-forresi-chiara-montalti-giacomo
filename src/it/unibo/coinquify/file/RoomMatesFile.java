package it.unibo.coinquify.file;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashSet;
import java.util.Set;

import it.unibo.coinquify.home.RoomMate;
import it.unibo.coinquify.home.RoomMateImpl;

/**
 * Read and write room mates.
 */
public final class RoomMatesFile {
    /**
     * 
     */
    private RoomMatesFile() {
    }

    /**
     * 
     * @param roomMates
     *            of house
     * @throws IOException
     *             if there're problems with the file
     */
    public static void writeRoomMates(final Set<RoomMate> roomMates) throws IOException {
        final ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(new File("res/roomMates.txt")));

        // TODO " + System.getProperty("files.separator") + "
        for (final RoomMate rm : roomMates) {
            oos.writeObject(rm);
        }
        oos.writeObject(null);
        oos.close();
    }

    /**
     * 
     * @return set of all room mates
     * @throws FileNotFoundException
     *             if the file isn't found
     * @throws IOException
     *             if there're problems with the file
     * @throws ClassNotFoundException
     *             if the class isn't found
     */
    public static Set<RoomMate> readRoomMates() throws FileNotFoundException, IOException, ClassNotFoundException {
        final Set<RoomMate> roomMates = new HashSet<>();
        /*
         * init populate roomMates.add(new RoomMateImpl("Chiara", "Forresi",
         * "MRRRAASS", "Stanza 3")); roomMates.add(new RoomMateImpl("Greta",
         * "Bucciarelli", "GJJDJD", "Stanza 1")); roomMates.add(new
         * RoomMateImpl("Giacomo", "Montalti", "DAJDJDAB", "Stanza 2"));
         * writeRoomMates(roomMates); roomMates.clear();
         */

        final ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File("res/roomMates.txt")));
        // TODO " + System.getProperty("files.separator") + "

        Object obj;
        while ((obj = ois.readObject()) != null) {
            roomMates.add((RoomMate) obj);
        }
        ois.close();
        return roomMates;
    }
}
