package it.unibo.coinquify.home;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
/**
 * Home implementation.
 */
public class HomeImpl implements Home {
    private final Set<RoomMate> roomMates;
    /**
     * create new home.
     */
    public HomeImpl() {
        this.roomMates = new HashSet<>();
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
        //TODO cascade effect for all files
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
