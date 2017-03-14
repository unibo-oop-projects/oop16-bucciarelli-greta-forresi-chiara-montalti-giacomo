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
        final boolean madeDir = createDirIfNotExist(FilePathsConstants.DIR_PATH);
        FilePathsConstants.getFiles().forEach(MainFile::createFileIfNotExist);
        if (madeDir) {
            Populates.all();
        }
    }

    // returns true if it have to create new folder
    private static boolean createDirIfNotExist(final String path) {
        final File f = new File(path);
        if (!f.exists()) {
            f.mkdir();
            return true;
        }
        return false;
    }

    private static boolean createFileIfNotExist(final String path) {
        final File f = new File(path);
        if (!f.exists()) {
            try {
                return f.createNewFile();
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        } else {
            return true;
        }
    }
}
