package it.unibo.coinquify.telephonebook.model;

import java.io.Serializable;
import java.util.Date;
import java.util.Optional;

import it.unibo.coinquify.roommates.model.Person;

/**
 * contact interface.
 */
public interface Contact extends Person, Serializable {

    String getAddress();

    String getEmail();

    String getHomePhoneNumber();

    String getWorkPhoneNumber();

    Optional<Date> getBirthday();
}
