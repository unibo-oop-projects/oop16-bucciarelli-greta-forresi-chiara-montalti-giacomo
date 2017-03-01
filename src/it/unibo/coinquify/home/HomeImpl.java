package it.unibo.coinquify.home;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import it.unibo.coinquify.calendar.model.Calendar;
import it.unibo.coinquify.file.RoomMatesFile;
import it.unibo.coinquify.mansionsmng.view.MansionManagerGUI;
import it.unibo.coinquify.roommates.model.RoomMate;
import it.unibo.coinquify.utils.Pair;

/**
 * Home implementation.
 */
public class HomeImpl implements Home {
    private final Set<RoomMate> roomMates;
    private Calendar calendar;
    private MansionManagerGUI mansionManagerGUI;

    /**
     * create new home.
     * 
     * @throws IOException
     *             if there are errors in reading
     * @throws ClassNotFoundException
     *             if the class isn't found
     * @throws FileNotFoundException
     *             if the file isn't found
     * @throws  ParseException if can't parse a date
     */
    public HomeImpl() throws FileNotFoundException, ClassNotFoundException, IOException, ParseException {
        this.roomMates = new HashSet<>();
        this.calendar = null;
        if (!RoomMatesFile.readRoomMates().isEmpty()) {
            this.roomMates.addAll(RoomMatesFile.readRoomMates());
        }
    }

    @Override
    public Set<RoomMate> getRoomMates() {
        return Collections.unmodifiableSet(this.roomMates);
    }

    @Override
    public List<String> getNames() {
        return this.roomMates.stream().map(rm -> rm.getName()).collect(Collectors.toList());
    }

    @Override
    public boolean deleteRoomMate(final RoomMate roomMate) throws IllegalArgumentException {
        if (this.calendar == null) {
            throw new IllegalArgumentException();
        }
        this.calendar.removeAllRoomMateEvents(roomMate);
        //TODO non va molto
        this.mansionManagerGUI.deleteMansionOfRoomMates(roomMate);
        return this.roomMates.remove(roomMate);
    }

    @Override
    public void addRoomMate(final RoomMate roomMate) {
        this.roomMates.add(roomMate);
    }

    @Override
    public Map<RoomMate, Set<Pair<RoomMate, Double>>> getBalance() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void setCalendar(final Calendar calendar) {
        this.calendar = calendar;
    }

    @Override
    public void setMansionManagerGUI(final MansionManagerGUI mansionManager) {
        this.mansionManagerGUI = mansionManager;
    }

    @Override
    public void updateRoomMate(final RoomMate roomMate, final RoomMate newRoomMate) {
        //TODO change with setters roomMate fields
        roomMate.setName(newRoomMate.getName());
        roomMate.setSurname(newRoomMate.getSurname());
        roomMate.setBirthDay(newRoomMate.getBirthDay());
        roomMate.setFiscalCode(newRoomMate.getFiscalCode());
        roomMate.setRoom(newRoomMate.getRoom());
        roomMate.setPhoneNumber(newRoomMate.getPhoneNumber());
    }
}
