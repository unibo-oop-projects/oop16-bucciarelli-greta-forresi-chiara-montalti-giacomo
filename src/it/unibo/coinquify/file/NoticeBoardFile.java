package it.unibo.coinquify.file;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

import it.unibo.coinquify.noticeboard.model.PostIt;

public final class NoticeBoardFile {

    private NoticeBoardFile() {
    }

    public static void savePostIt(final List<PostIt> listToSave) throws IOException {

        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(new File(FilePathsConstants.NOTICE_BOARD_POSTIT)));) {
            for (PostIt post : listToSave) {
                out.writeObject(post);
            }
            out.writeObject(null);
            out.close();
        }
    }

    public static List<PostIt> readPostIt() throws ClassNotFoundException, IOException {
        List<PostIt> list = new ArrayList<>();
        PostIt post;
        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(new File(FilePathsConstants.NOTICE_BOARD_POSTIT)));) {

            while ((post = (PostIt) in.readObject()) != null) {
                if (post.isValid()) {
                    list.add(post);
                }
            }
            in.close();
            return list;
        } catch (Exception e) {
            return new ArrayList<PostIt>();
        }
    }

    public static void saveRules(final List<String> listToSave) throws IOException {

        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(new File(FilePathsConstants.NOTICE_BOARD_RULES)));) {
            for (String rule : listToSave) {
                out.writeObject(rule);
            }
            out.writeObject(null);
            out.close();
        }
    }

    public static List<String> readRules() throws ClassNotFoundException, IOException {
        List<String> list = new ArrayList<>();
        String rule;
        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(new File(FilePathsConstants.NOTICE_BOARD_RULES)));) {

            while ((rule = (String) in.readObject()) != null) {
                if (!rule.isEmpty()) {
                    list.add(rule);
                }
            }
            in.close();
            return list;
        } catch (Exception e) {
            return new ArrayList<String>();
        }
    }

}
