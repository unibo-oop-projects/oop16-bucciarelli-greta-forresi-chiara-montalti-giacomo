package it.unibo.coinquify.utils;

import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/**
 * Langue messages.
 */
public final class Messages {
    private static final String BUNDLE_NAME = "it.unibo.coinquify.utils.MessagesBundle"; //$NON-NLS-1$

    private static Locale currentLocale = new Locale("en", "US");
    private static ResourceBundle resourceBoundle = ResourceBundle.getBundle(BUNDLE_NAME, currentLocale);

    private Messages() {
    }

    /**
     * 
     * @param key
     *            of resource
     * @return string in this key
     */
    public static String getString(final String key) {
        try {
            return resourceBoundle.getString(key);
        } catch (MissingResourceException e) {
            return '!' + key + '!';
        }
    }

    /**
     * 
     * @param l
     *            to set.
     */
    public static void setCurrentLocale(final Locale l) {
        currentLocale = l;
        resourceBoundle = ResourceBundle.getBundle(BUNDLE_NAME, l);
    }

    /**
     * 
     * @return current locale
     */
    public static Locale getCurrentLocale() {
        return currentLocale;
    }
}
