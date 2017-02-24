package it.unibo.coinquify.home;

import java.util.List;

import it.unibo.coinquify.mansionsmng.model.Mansion;

/**
 * Room mate inferface.
 */
public interface RoomMate extends Person {
    /**
     * 
     * @return the list of a room mate mansions
     */
    List<Mansion> getMansions();
    /**
     * Add new mansion.
     * @param mansion to add
     */
    void addMansions(Mansion mansion);
    /**
     * 
     * @return the RoomMate's room
     */
    String getRoom();
}
