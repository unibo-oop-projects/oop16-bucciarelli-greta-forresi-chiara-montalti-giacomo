package it.unibo.coinquify.telephoneboook;

import it.unibo.coinquify.roommates.model.Person;

/**
 * contact interface.
 */
public interface Contact extends Person {

    String getAddress();

    String getEmail();

    String getHomePhoneNumber();

    String getWorkPhoneNumber();
}
