package it.unibo.coinquify.file;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

import it.unibo.coinquify.roommates.model.RoomMate;
import it.unibo.coinquify.roommates.model.RoomMateImpl;

/**
 * Read and write room mates.
 */
public final class RoomMatesFile {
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
     * @throws ParseException if can't parse the date
     */
    public static Set<RoomMate> readRoomMates()
            throws FileNotFoundException, IOException, ClassNotFoundException, ParseException {
        final Set<RoomMate> roomMates = new HashSet<>();

        // init populate
       /* final DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd", Locale.ITALIAN);
        roomMates.add(new RoomMateImpl("Chiara", "Forresi", "MRRRAASS", "Stanza 3", "3296450649",
                dateFormat.parse("1996/12/09")));
        roomMates.add(new RoomMateImpl("Greta", "Bucciarelli", "GJJDJD", "Stanza 1", "3333333333",
                dateFormat.parse("1996/11/10")));
        roomMates.add(new RoomMateImpl("Giacomo", "Montalti", "DAJDJDAB", "Stanza 2", "333333333",
                dateFormat.parse("1996/12/12")));
        writeRoomMates(roomMates);
        roomMates.clear();*/

        final ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File("res/roomMates.txt")));

        for (Object obj = ois.readObject(); obj != null; obj = ois.readObject()) {
            roomMates.add((RoomMate) obj);
        }
        ois.close();
        return roomMates;
    }
}
