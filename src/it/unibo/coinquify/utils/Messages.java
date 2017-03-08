package it.unibo.coinquify.utils;

import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

public class Messages {
    private static final String BUNDLE_NAME = "it.unibo.coinquify.utils.MessagesBundle"; //$NON-NLS-1$
    

    private static ResourceBundle resourceBoundle = ResourceBundle.getBundle(BUNDLE_NAME, new Locale("it", "IT"));
    
    private Messages() {
    }

    public static String getString(final String key) {
        try {
            return resourceBoundle.getString(key);
        } catch (MissingResourceException e) {
            return '!' + key + '!';
        }
    }
    
    public static void setCurrentLocale(Locale l) {
        resourceBoundle = ResourceBundle.getBundle(BUNDLE_NAME, l);
    }
}
