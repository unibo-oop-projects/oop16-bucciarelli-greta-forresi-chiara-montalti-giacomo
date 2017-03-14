package it.unibo.coinquify.file;

import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

import it.unibo.coinquify.home.Room;
import it.unibo.coinquify.roommates.model.RoomMate;
import it.unibo.coinquify.roommates.model.RoomMateImpl;

/**
 * Final classe that populates all file for demo.
 */
public final class Populates {
    private Populates() {
    }

    /**
     * populates all.
     */
    public static void all() {
        Populates.roomMates();
        Populates.events();
        Populates.mansions();
        Populates.phoneBook();
        Populates.shoppingList();
        Populates.balance();
        Populates.noticeBoard();
    }

    private static void noticeBoard() {
        // TODO Auto-generated method stub

    }

    private static void balance() {
        // TODO Auto-generated method stub

    }

    private static void roomMates() {
        final Set<RoomMate> roomMates = new HashSet<>();
        final DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.ITALIAN);
        try {
            roomMates.add(new RoomMateImpl("Mario", "Rossi", "MRARSS00A01H501B", Room.A, "3332323233", dateFormat.parse("01/02/1989")));
            roomMates.add(new RoomMateImpl("Giorgia", "Giorgi", "GGARSS00A01H501B", Room.B, "3332323233", dateFormat.parse("02/03/1993")));
        } catch (ParseException e1) {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        }
        try {
            RoomMatesFile.writeRoomMates(roomMates);
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    private static void events() {
        // TODO Auto-generated method stub
    }

    private static void phoneBook() {
        // TODO Auto-generated method stub
    }

    private static void shoppingList() {
        // TODO Auto-generated method stub
    }

    private static void mansions() {
        // TODO Auto-generated method stub
    }
}
