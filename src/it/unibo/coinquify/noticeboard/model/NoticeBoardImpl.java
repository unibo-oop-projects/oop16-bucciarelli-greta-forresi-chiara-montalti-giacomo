package it.unibo.coinquify.noticeboard.model;

import java.io.IOException;
import java.util.List;

import it.unibo.coinquify.file.NoticeBoardFile;

public class NoticeBoardImpl implements NoticeBoard {

    private List<String> rules;
    private List<PostIt> postIt;

    public NoticeBoardImpl() throws ClassNotFoundException, IOException {

        this.postIt = NoticeBoardFile.readPostIt();
        this.rules = NoticeBoardFile.readRules();
        this.postIt.add(new PostItImpl("Titolo", " Corpo Bla"));
        this.postIt.add(new PostItImpl("Titolo2", " Corpo Bla Bla"));
        this.postIt.add(new PostItImpl("Titolo3", " Corpo Bla Bla Bla"));
        this.postIt.add(new PostItImpl("Titolo4", " Corpo Bla Bla Bla Bla"));
        this.postIt.add(new PostItImpl("Titol5", " Corpo Bla Bla Bla Bla Bla"));

        this.rules.add("Non avrò altro Dio all'infuori di Viroli");
        this.rules.add("Non avrò altro Dio all'infuori di Viroli");
        this.rules.add("Non avrò altro Dio all'infuori di Viroli");
        this.rules.add("Non avrò altro Dio all'infuori di Viroli");
        this.rules.add("Non avrò altro Dio all'infuori di Viroli");
        this.rules.add("Non avrò altro Dio all'infuori di Viroli");
        this.rules.add("Non avrò altro Dio all'infuori di Viroli");
        this.rules.add("Non avrò altro Dio all'infuori di Viroli");
        this.rules.add("Non avrò altro Dio all'infuori di Viroli");
        this.rules.add("Non avrò altro Dio all'infuori di Viroli");
        this.rules.add("Sempre sia lodato Java");
        this.rules.add("Sono cosciente del fatto che tutto sia tracciato");
    }

    @Override
    public List<PostIt> getNoticeBoard() {
        return this.postIt;
    }

    @Override
    public void addPostIt(final PostIt postIt) {
        this.postIt.add(postIt);
    }

    @Override
    public List<String> getRules() {
        return this.rules;
    }

    @Override
    public void deletePostIt(final PostIt postItToDelete) {
        this.postIt.remove(postItToDelete);

    }

    @Override
    public void editPostIt(final PostIt postIt, final String title, final String body) {
        postIt.editPostIt(title, body);
    }

    @Override
    public void loadRules(final List<String> readRules) {
        this.rules = readRules;
    }

    @Override
    public void loadPostIt(final List<PostIt> readPostIt) {
        this.postIt = readPostIt;
    }
}
