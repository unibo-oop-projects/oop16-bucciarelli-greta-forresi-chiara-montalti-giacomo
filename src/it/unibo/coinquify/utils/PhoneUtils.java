package it.unibo.coinquify.utils;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import javax.swing.JFormattedTextField;
import javax.swing.JTextField;

/**
 * Phone util class.
 */
public final class PhoneUtils {
    private PhoneUtils() {
    }

    /**
     * 
     * @return JTextField limited that accepts only numbers.
     */
    public static JTextField getPhoneNumberJTextField() {
        final JTextField phoneNumberF;
        final NumberFormat numberFormat = NumberFormat.getNumberInstance(Messages.getMessages().getCurrentLocale());
        final DecimalFormat decimalFormat = (DecimalFormat) numberFormat;
        decimalFormat.setGroupingUsed(false);
        phoneNumberF = new JFormattedTextField(decimalFormat);
        phoneNumberF.setColumns(Constants.PHONENUMBER_MAX_LENGTH);
        phoneNumberF.setDocument(new JTextFieldLimit(Constants.PHONENUMBER_MAX_LENGTH));
        return phoneNumberF;
    }

    public static List<String> getArrayOfFields() {
        return new ArrayList<String>(Arrays.asList("Nome", "Cognome", "Codice Fiscale", "Numero di Telefono", "Data di Nascita",
                "Indirizzo di Casa", "Email", "Numero di Casa", "Numero di lavoro"));
    }
}
