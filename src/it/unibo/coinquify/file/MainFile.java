package it.unibo.coinquify.file;

import java.io.File;

/**
 * Main file resurces.
 */
public final class MainFile {

    private MainFile() {
    }

    /**
     * Check resources and creates them.
     */
    public static void checkResources() {
        createDirIfNotExist(Constants.DIR_PATH);
        Constants.getFiles().forEach(MainFile::createFileIfNotExist);

    }

    private static void createDirIfNotExist(final String path) {
        final File f = new File(path);
        if (!f.exists()) {
            f.mkdir();
        }
    }

    private static boolean createFileIfNotExist(final String path) {
        final File f = new File(path);
        if (!f.exists()) {
            try {
                return f.createNewFile();
            } catch (Exception e) {
                // TODO
                e.printStackTrace();
                return false;
            } 
        } else {
            return true;
        }
    }
}
