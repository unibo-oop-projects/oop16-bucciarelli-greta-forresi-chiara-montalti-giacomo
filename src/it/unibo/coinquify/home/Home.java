package it.unibo.coinquify.home;

import java.util.List;
import java.util.Map;
import java.util.Set;

import it.unibo.coinquify.calendar.model.Calendar;
import it.unibo.coinquify.mansionsmng.view.MansionManagerGUI;
import it.unibo.coinquify.roommates.model.RoomMate;
import it.unibo.coinquify.utils.Pair;

/**
 * Principal home inferface.
 */
public interface Home {
    /**
     * 
     * @return the list of all room mates
     */
    Set<RoomMate> getRoomMates();

    /**
     * 
     * @return the list of all names of room mates
     */
    List<String> getNames();

    /**
     * Delete a room mate from home.
     * 
     * @param roomMate
     *            to delete
     * @return true if the cancellation has done
     */
    boolean deleteRoomMate(RoomMate roomMate);

    /**
     * Add a room mate from home.
     * 
     * @param roomMate
     *            to add
     */
    void addRoomMate(RoomMate roomMate);

    /**
     * The balance for every room mate.
     * 
     * @return the balance map for every room mate
     */
    Map<RoomMate, Set<Pair<RoomMate, Double>>> getBalance();

    /**
     * Set home calendar.
     * 
     * @param calendar
     *            to set
     */
    void setCalendar(Calendar calendar);

    /**
     * Set home mansion manager gui.
     * 
     * @param mansionManager
     *            to set.
     */
    void setMansionManagerGUI(MansionManagerGUI mansionManager);

    /**
     * 
     * @param roomMate
     *            to update
     * @param newRoomMate
     *            new room mate
     */
    void updateRoomMate(RoomMate roomMate, RoomMate newRoomMate);

    /**
     * Refresh mansion's buttons of room mate.
     * 
     * @param roomMate
     *            specifys
     * @param newRoomMate
     *            informations
     */
    void refreshMansionsBtn(RoomMate roomMate, RoomMate newRoomMate);
}
