package it.unibo.coinquify.noticeboard.controller;

import java.io.IOException;
import java.util.List;

import it.unibo.coinquify.noticeboard.model.PostIt;

public interface NoticeBoardController {

    List<String> getRules();

    void saveRules() throws IOException;

    List<PostIt> getPostIt();

    void savePostIt() throws IOException;

    void modifyPostIt(PostIt postToModify, String title, String body);

    void updateRules(List<String> newRules);

    void deletePostIt(PostIt postToDelete);

    void addNewPost();
}
