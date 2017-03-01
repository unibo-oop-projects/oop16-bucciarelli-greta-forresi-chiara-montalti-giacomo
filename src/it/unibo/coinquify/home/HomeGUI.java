<<<<<<< HEAD
package it.unibo.coinquify.home;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;

import it.unibo.coinquify.calendar.view.CalendarGUI;
import it.unibo.coinquify.file.RoomMatesFile;
import it.unibo.coinquify.mansionsmng.view.MansionManagerGUI;
import it.unibo.coinquify.roommates.view.RoomMatesGUI;

import java.awt.BorderLayout;
import java.awt.event.KeyEvent;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;

/**
 * The main GUI.
 */
public class HomeGUI extends JFrame {
    /**
     * 
     */
    private static final long serialVersionUID = 7223242357308163399L;
    /**
     * Last character of time.
     */
    public static final int LAST_TIME_CHAR = 5;
    private final Home home;

    /**
     * public constructor.
     * 
     * @throws IOException
     *             ex
     * @throws ClassNotFoundException
     *             ex
     * @throws FileNotFoundException
     *             ex
     * @throws ParseException
     *             ex
     */
    public HomeGUI() throws FileNotFoundException, ClassNotFoundException, IOException, ParseException {
        this.home = new HomeImpl();

        final JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setTabLayoutPolicy(JTabbedPane.SCROLL_TAB_LAYOUT);

        final RoomMatesGUI roomMates = new RoomMatesGUI(this.home);
        tabbedPane.addTab("Coinquilini", roomMates.getPanel());
        tabbedPane.setMnemonicAt(0, KeyEvent.VK_1);

        /* now i add a tabbed pane to home gui, with the calendar panel */
        final CalendarGUI calendar = new CalendarGUI(this.home.getRoomMates());
        this.home.setCalendar(calendar.getController().getModel());
        tabbedPane.addTab("Calendario", calendar.getPanel());
        tabbedPane.setMnemonicAt(1, KeyEvent.VK_2);
        /* end */

        final MansionManagerGUI mansionManager = new MansionManagerGUI(this.home.getRoomMates());
        this.home.setMansionManagerGUI(mansionManager);
        tabbedPane.addTab("Gestione turni casalinghi", mansionManager.getPanel());
        tabbedPane.setMnemonicAt(2, KeyEvent.VK_3);

        this.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(final java.awt.event.WindowEvent windowEvent) {
                try {
                    // save all room mates
                    RoomMatesFile.writeRoomMates(home.getRoomMates());
                } catch (IOException e) {
                    JOptionPane.showMessageDialog(calendar.getPanel(), "Errore nel salvataggio dei coinquilini!");
                }

                try {
                    // save all events
                    calendar.saveAll();
                } catch (final Exception e) {
                    JOptionPane.showMessageDialog(calendar.getPanel(), "Errore nel salvataggio calendario!");
                }
                System.exit(0);
            }
        });
        this.setTitle("Coinquify");
        this.getContentPane().setLayout(new BorderLayout());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.add(tabbedPane, BorderLayout.CENTER);
        this.setVisible(true);
        this.pack();
    }

    /**
     * main.
     * 
     * @param args
     *            of main
     */
    public static void main(final String[] args) {
        try {
            new HomeGUI();
        } catch (ParseException | ClassNotFoundException | IOException e) {
            e.printStackTrace();
        }
    }
}
=======
package it.unibo.coinquify.home;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;

import it.unibo.coinquify.calendar.view.CalendarGUI;
import it.unibo.coinquify.file.RoomMatesFile;
import it.unibo.coinquify.mansionsmng.view.MansionManagerGUI;
import it.unibo.coinquify.roommates.view.RoomMatesGUI;
import it.unibo.coinquify.telephoneboook.TelephoneBookGUI;

import java.awt.BorderLayout;
import java.awt.event.KeyEvent;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * The main GUI.
 */
public class HomeGUI extends JFrame {
    /**
     * 
     */
    private static final long serialVersionUID = 7223242357308163399L;
    /**
     * Last character of time.
     */
    public static final int LAST_TIME_CHAR = 5;
    private final Home home;

    /**
     * public constructor.
     * 
     * @throws IOException
     *             ex
     * @throws ClassNotFoundException
     *             ex
     * @throws FileNotFoundException
     *             ex
     */
    public HomeGUI() throws FileNotFoundException, ClassNotFoundException, IOException {
        this.home = new HomeImpl();

        final JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setTabLayoutPolicy(JTabbedPane.SCROLL_TAB_LAYOUT);

        final RoomMatesGUI roomMates = new RoomMatesGUI(this.home.getRoomMates(), this.home);
        tabbedPane.addTab("Coinquilini", roomMates.getPanel());
        tabbedPane.setMnemonicAt(0, KeyEvent.VK_1);

        /* now i add a tabbed pane to home gui, with the calendar panel */
        final CalendarGUI calendar = new CalendarGUI(this.home.getRoomMates());
        tabbedPane.addTab("Calendario", calendar.getPanel());
        tabbedPane.setMnemonicAt(1, KeyEvent.VK_2);
        /* end */

        final MansionManagerGUI mansionManager = new MansionManagerGUI(this.home.getRoomMates());
        tabbedPane.addTab("Gestione turni casalinghi", mansionManager.getPanel());
        tabbedPane.setMnemonicAt(2, KeyEvent.VK_3);

        final TelephoneBookGUI telephoneBook = new TelephoneBookGUI();
        tabbedPane.addTab("Rubrica", telephoneBook.getPanel());
        tabbedPane.setMnemonicAt(3, KeyEvent.VK_4);

        this.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(final java.awt.event.WindowEvent windowEvent) {
                try {
                    // save all room mates
                    RoomMatesFile.writeRoomMates(home.getRoomMates());
                } catch (IOException e) {
                    JOptionPane.showMessageDialog(calendar.getPanel(), "Errore nel salvataggio dei coinquilini!");
                }

                try {
                    // save all events
                    calendar.saveAll();
                } catch (final Exception e) {
                    JOptionPane.showMessageDialog(calendar.getPanel(), "Errore nel salvataggio calendario!");
                }
                System.exit(0);
            }
        });
        this.setTitle("Coinquify");
        this.getContentPane().setLayout(new BorderLayout());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.add(tabbedPane, BorderLayout.CENTER);
        this.setVisible(true);
        this.pack();
    }

    /**
     * main.
     * 
     * @param args
     *            of main
     */
    public static void main(final String[] args) {
        try {
            new HomeGUI();
        } catch (ClassNotFoundException | IOException e) {
            e.printStackTrace();
        }
    }
}
>>>>>>> d8656efcecff819b4ed0e5dbb310a747b4b52c19
