package it.unibo.coinquify.utils;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import it.unibo.coinquify.telephonebook.model.Contact;

/**
 * @author ashraf
 * 
 */
public class CsvFileWriter {

    // Delimiter used in CSV file
    private static final String COMMA_DELIMITER = ",";
    private static final String NEW_LINE_SEPARATOR = System.lineSeparator();

    public static void writeCsvFile(String fileName, List<String> header, List<Contact> contactsToWrite) {

        FileWriter fileWriter = null;

        try {
            fileWriter = new FileWriter(fileName);

            // Write the CSV file header
            for (int i = 0; i < header.size() - 1; i++) {
                fileWriter.append(header.get(i));
                fileWriter.append(COMMA_DELIMITER);
            }

            // Save the last header
            fileWriter.append(header.get(header.size() - 1));
            fileWriter.append(NEW_LINE_SEPARATOR);

            // Write all contacts
            for (Contact cntct : contactsToWrite) {
                fileWriter.append(cntct.getName() + COMMA_DELIMITER);
                fileWriter.append(cntct.getSurname() + COMMA_DELIMITER);
                fileWriter.append(cntct.getFiscalCode() + COMMA_DELIMITER);
                fileWriter.append(cntct.getPhoneNumber() + COMMA_DELIMITER);
                fileWriter.append((cntct.getBirthday().isPresent() ? cntct.getBirthday().get() : "") + COMMA_DELIMITER);
                fileWriter.append(cntct.getAddress() + COMMA_DELIMITER);
                fileWriter.append(cntct.getEmail() + COMMA_DELIMITER);
                fileWriter.append(cntct.getHomePhoneNumber() + COMMA_DELIMITER);
                fileWriter.append(cntct.getWorkPhoneNumber() + NEW_LINE_SEPARATOR);

            }

            System.out.println("CSV file was created successfully !!!");

        } catch (Exception e) {
            System.out.println("Error in CsvFileWriter !!!");
            e.printStackTrace();
        } finally {

            try {
                fileWriter.close();
            } catch (IOException e) {
                System.out.println("Error while flushing/closing fileWriter !!!");
                e.printStackTrace();
            }

        }
    }
}