package it.unibo.coinquify.home;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import it.unibo.coinquify.mansionsmng.model.Mansion;

/**
 * implementation of room mate.
 */
public class RoomMateImpl implements RoomMate, Serializable {
    /**
     * 
     */
    private static final long serialVersionUID = 2646727699299292304L;
    private final String name;
    private final String surname;
    private final String fiscalCode;
    //optional nome coinquilini
    // TODO it could be a room class
    private final String room;
    private final List<Mansion> mansions;

    /**
     * 
     * @param name
     *            of room mate
     * @param surname
     *            of room mate
     * @param fiscalCode
     *            of room mate
     * @param room
     *            of room mate
     */
    public RoomMateImpl(final String name, final String surname, final String fiscalCode, final String room) {
        this.name = name;
        this.surname = surname;
        this.fiscalCode = fiscalCode;
        this.mansions = new ArrayList<>();
        this.room = room;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getSurname() {
        return this.surname;
    }

    @Override
    public String getFiscalCode() {
        return this.fiscalCode;
    }

    @Override
    public List<Mansion> getMansions() {
        return Collections.unmodifiableList(this.mansions);
    }

    @Override
    public String getRoom() {
        return this.room;
    }

    @Override
    public void addMansion(final Mansion mansion) {
        this.mansions.add(mansion);
    }

    @Override
    public String toString() {
        //TODO at all
        return this.getName() + " " + this.getSurname();
    }

    @Override
    public void deleteMansion(final Mansion mansion) {
        this.mansions.remove(mansion);
    }
}
