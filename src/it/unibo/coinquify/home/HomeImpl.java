package it.unibo.coinquify.home;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import it.unibo.coinquify.file.RoomMatesFile;
import it.unibo.coinquify.roommates.model.RoomMate;
import it.unibo.coinquify.utils.Pair;

/**
 * Home implementation.
 */
public class HomeImpl implements Home {
    private final Set<RoomMate> roomMates;

    /**
     * create new home.
     * @throws IOException 
     * @throws ClassNotFoundException 
     * @throws FileNotFoundException 
     */
    public HomeImpl() throws FileNotFoundException, ClassNotFoundException, IOException {
        this.roomMates = new HashSet<>();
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
    public boolean deleteRoomMate(final RoomMate roomMate) {
        // TODO cascade effect for all files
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

}
