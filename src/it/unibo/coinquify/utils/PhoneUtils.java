package it.unibo.coinquify.utils;

import java.text.DecimalFormat;
import java.text.NumberFormat;

import javax.swing.JFormattedTextField;
import javax.swing.JTextField;

import it.unibo.coinquify.utils.Constants;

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
        final NumberFormat numberFormat = NumberFormat.getNumberInstance(Messages.getCurrentLocale());
        final DecimalFormat decimalFormat = (DecimalFormat) numberFormat;
        decimalFormat.setGroupingUsed(false);
        phoneNumberF = new JFormattedTextField(decimalFormat);
        phoneNumberF.setColumns(Constants.PHONENUMBER_MAX_LENGTH);
        phoneNumberF.setDocument(new JTextFieldLimit(Constants.PHONENUMBER_MAX_LENGTH));
        return phoneNumberF;
    }
}
