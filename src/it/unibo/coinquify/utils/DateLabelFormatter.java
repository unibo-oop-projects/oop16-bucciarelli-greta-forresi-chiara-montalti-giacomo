package it.unibo.coinquify.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import javax.swing.JFormattedTextField.AbstractFormatter;


public class DateLabelFormatter extends AbstractFormatter{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private static final String PATTERN = "dd-MM-yyyy";
    private SimpleDateFormat dateFormatter = new SimpleDateFormat(PATTERN);

    @Override
    public Object stringToValue(final String text) throws ParseException {
        return dateFormatter.parseObject(text);
    }

    @Override
    public String valueToString(final Object value) throws ParseException {
        if (value != null) {
            Calendar cal = (Calendar) value;
            return dateFormatter.format(cal.getTime());
        }

        return "";
    }
}
