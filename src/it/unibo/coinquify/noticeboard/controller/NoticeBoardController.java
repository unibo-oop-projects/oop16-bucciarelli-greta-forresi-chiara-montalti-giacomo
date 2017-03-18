package it.unibo.coinquify.noticeboard.controller;

import java.util.List;

import it.unibo.coinquify.noticeboard.model.PostIt;

public interface NoticeBoardController {

    List<String> getRules();

    void saveRules(List<String> rulesToSave);

    List<PostIt> getPostIt();

    void savePostIt(List<PostIt> postItToSave);

    void modifyPostIt(PostIt postToModify, String title, String body);

    void deletePostIt(PostIt postToDelete);

    void addNewPost();
}
