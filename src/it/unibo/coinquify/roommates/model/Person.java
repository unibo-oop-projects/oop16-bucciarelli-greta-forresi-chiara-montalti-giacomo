package it.unibo.coinquify.roommates.model;

import java.util.Date;

/**
 * Person interface.
 */
public interface Person {
    /**
     * 
     * @return the name
     */
    String getName();

    /**
     * 
     * @return the surname
     */
    String getSurname();

    /**
     * 
     * @return the fiscal code
     */
    String getFiscalCode();

    /**
     * 
     * @return the RoomMate's phone number
     */
    String getPhoneNumber();

    /**
     * 
     * @return birthday of room mate
     */
    Date getBirthDay();
}
