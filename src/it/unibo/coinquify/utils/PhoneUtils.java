package it.unibo.coinquify.utils;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

import javax.swing.JFormattedTextField;
import javax.swing.JTextField;

import it.unibo.coinquify.roommates.view.RoomMatesGUI;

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
        final NumberFormat numberFormat = NumberFormat.getNumberInstance(Locale.getDefault());
        final DecimalFormat decimalFormat = (DecimalFormat) numberFormat;
        decimalFormat.setGroupingUsed(false);
        phoneNumberF = new JFormattedTextField(decimalFormat);
        phoneNumberF.setColumns(RoomMatesGUI.PHONENUMBER_MAX_LENGTH);
        phoneNumberF.setDocument(new JTextFieldLimit(RoomMatesGUI.PHONENUMBER_MAX_LENGTH));
        return phoneNumberF;
    }
}
