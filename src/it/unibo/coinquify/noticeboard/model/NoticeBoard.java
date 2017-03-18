package it.unibo.coinquify.noticeboard.model;

import java.util.List;

/**
 * Shared notice board of postit.
 */
public interface NoticeBoard {
    /**
     * 
     * @return the list of all postIts in NoticeBoard
     */
    List<PostIt> getNoticeBoard();

    /**
     * Add a postIt to notice board.
     * 
     * @param postIt
     *            to add
     */
    void addPostIt(PostIt postIt);

    List<String> getRules();
    
    void deletePostIt(PostIt postItToDelete);
    
    void editPostIt(PostIt postIt, String title, String body);

    void loadRules(List<String> readRules);

    void loadPostIt(List<PostIt> readPostIt);
}
