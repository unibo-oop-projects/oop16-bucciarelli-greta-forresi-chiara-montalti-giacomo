package it.unibo.coinquify.roommates.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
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
    // TODO it could be a room class
    private final String room;
    private final Date birthDay;
    private final List<Mansion> mansions;
    private final String phoneNumber;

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
     * @param phoneNumber
     *            of room mate
     * @param birthDay
     *            of room mate
     */
    public RoomMateImpl(final String name, final String surname, final String fiscalCode, final String room,
            final String phoneNumber, final Date birthDay) {
        this.name = name;
        this.surname = surname;
        this.fiscalCode = fiscalCode;
        this.mansions = new ArrayList<>();
        this.room = room;
        this.phoneNumber = phoneNumber;
        this.birthDay = birthDay;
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
        // TODO at all
        return this.getName() + " " + this.getSurname();
    }

    @Override
    public void deleteMansion(final Mansion mansion) {
        this.mansions.remove(mansion);
    }

    @Override
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    @Override
    public Date getBirthDay() {
        return birthDay;
    }

    @Override
    public boolean equals(final Object obj) {
        return obj != null && this.getName().equals(((RoomMate) obj).getName())
                && this.getSurname().equals(((RoomMate) obj).getSurname())
                && this.getFiscalCode().equals(((RoomMate) obj).getFiscalCode())
                && this.getPhoneNumber().equals(((RoomMate) obj).getPhoneNumber())
                && this.getRoom().equals(((RoomMate) obj).getRoom())
                && this.getMansions().equals(((RoomMate) obj).getMansions())
                //TODO rivedi 
                && this.getBirthDay().equals(((RoomMate) obj).getBirthDay());
    }

    @Override
    public int hashCode() {
        // return this.getHour() * this.getMinutes() + 1;
        // TODO Auto-generated method stub
        return this.getName().hashCode() + this.getSurname().hashCode() + this.getFiscalCode().hashCode()
                + this.getPhoneNumber().hashCode() + this.getRoom().hashCode() + this.getBirthDay().hashCode()
                + this.getMansions().hashCode() + 1;
    }
}
