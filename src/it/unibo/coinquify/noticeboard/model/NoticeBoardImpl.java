package it.unibo.coinquify.noticeboard.model;

import java.util.ArrayList;
import java.util.List;

public class NoticeBoardImpl implements NoticeBoard {

    private List<String> rules;
    private List<PostIt> postIt;

    public NoticeBoardImpl() {
        // TODO this.rules = Tira giu da file
        this.rules = new ArrayList<>(); // TODO DA cancellare

        // TODO this.postIt = Da file
        this.postIt = new ArrayList<>();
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
}
