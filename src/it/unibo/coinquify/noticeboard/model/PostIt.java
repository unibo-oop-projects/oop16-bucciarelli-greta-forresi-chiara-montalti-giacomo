package it.unibo.coinquify.noticeboard.model;

import java.util.Date;

/**
 * postit interface.
 */
public interface PostIt {

    String getTitle();

    String getBody();

    Date getDateOfCreation();
    
    void editPostIt(String title, String body);

    boolean isValid();
}
