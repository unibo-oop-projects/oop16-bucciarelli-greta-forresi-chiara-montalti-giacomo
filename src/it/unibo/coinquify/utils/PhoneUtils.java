package it.unibo.coinquify.utils;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.JFormattedTextField;
import javax.swing.JTextField;
import javax.swing.text.MaskFormatter;

/**
 * Phone util class.
 */
public final class PhoneUtils {
    private PhoneUtils() {
    }

    /**
     * * @return JTextField that accepts only numbers in ########## (where # is
     * a digit)
     * 
     * @throws ParseException
     *             if there's error in parsing
     */
    public static JTextField getPhoneNumberJTextField() throws ParseException {
        final MaskFormatter maskFormatter = new MaskFormatter("##########");
        maskFormatter.setPlaceholderCharacter('_');
        return new JFormattedTextField(maskFormatter);
    }

    /**
     * 
     * @return the list of contact fields.
     */
    public static List<String> getArrayOfFields() {
        return new ArrayList<String>(Arrays.asList("Nome", "Cognome", "Codice Fiscale", "Numero di Telefono",
                "Data di Nascita", "Indirizzo di Casa", "Email", "Numero di Casa", "Numero di lavoro"));
    }
}
