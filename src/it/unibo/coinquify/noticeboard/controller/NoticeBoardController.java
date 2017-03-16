package it.unibo.coinquify.noticeboard.controller;

import java.util.List;

public interface NoticeBoardController {

    List<String> getRules();

    void saveRules(List<String> rulesToSave);



}
