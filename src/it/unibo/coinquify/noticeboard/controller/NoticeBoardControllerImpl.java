package it.unibo.coinquify.noticeboard.controller;

import java.util.List;

import it.unibo.coinquify.noticeboard.model.NoticeBoard;
import it.unibo.coinquify.noticeboard.model.NoticeBoardImpl;
import it.unibo.coinquify.noticeboard.model.PostIt;
import it.unibo.coinquify.noticeboard.model.PostItImpl;

public class NoticeBoardControllerImpl implements NoticeBoardController {

    private NoticeBoard model;

    public NoticeBoardControllerImpl() {
        this.model = new NoticeBoardImpl();
    }

    @Override
    public List<String> getRules() {
        return this.model.getRules();
    }

    @Override
    public void saveRules(final List<String> rulesToSave) {
        // TODO Auto-generated method stub
    }

    @Override
    public List<PostIt> getPostIt() {
        return this.model.getNoticeBoard();
    }

    @Override
    public void savePostIt(final List<PostIt> postItToSave) {
        // TODO Auto-generated method stub

    }

    @Override
    public void modifyPostIt(final PostIt postToModify, final String title, final String body) {
        this.model.editPostIt(postToModify, title, body);
    }

    @Override
    public void deletePostIt(final PostIt postToDelete) {
        this.model.deletePostIt(postToDelete);
    }

    @Override
    public void addNewPost() {
        this.model.addPostIt(new PostItImpl("Nuovo PostIt", "Testo del PostIt"));
    }
}
