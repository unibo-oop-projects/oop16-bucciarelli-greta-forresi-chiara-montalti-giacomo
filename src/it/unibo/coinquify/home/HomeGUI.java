package it.unibo.coinquify.home;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

import it.unibo.coinquify.calendar.view.CalendarGUI;
import it.unibo.coinquify.file.MainFile;
import it.unibo.coinquify.file.RoomMatesFile;
import it.unibo.coinquify.mansionsmng.view.MansionManagerGUI;
import it.unibo.coinquify.roommates.view.RoomMatesGUI;
import it.unibo.coinquify.shoppinglist.view.ShoppingListGUI;
import it.unibo.coinquify.telephonebook.TelephoneBookGUI;

import java.awt.BorderLayout;
import java.awt.event.KeyEvent;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * The main GUI.
 */
public class HomeGUI extends JFrame {
    private static final int BALANCE = 5;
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
        final TelephoneBookGUI telephoneBook = new TelephoneBookGUI();
        
        // TODO list di PaneGUI con tutto e funzione build per ridurre
        // costruttore troppo grande.
        final JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setTabLayoutPolicy(JTabbedPane.SCROLL_TAB_LAYOUT);

        final RoomMatesGUI roomMates = new RoomMatesGUI(this.home, telephoneBook.getModel().getContacts(null));
        tabbedPane.addTab("Coinquilini", roomMates.getPanel());
        tabbedPane.setMnemonicAt(0, KeyEvent.VK_1);

        /* now i add a tabbed pane to home gui, with the calendar panel */
        final CalendarGUI calendar = new CalendarGUI();
        tabbedPane.addTab("Calendario", calendar.getPanel());
        tabbedPane.setMnemonicAt(1, KeyEvent.VK_2);
        /* end */

        final MansionManagerGUI mansionManager = new MansionManagerGUI(this.home.getRoomMates(), this);
        this.home.setMansionManagerGUI(mansionManager);
        tabbedPane.addTab("Gestione turni casalinghi", mansionManager.getPanel());

        tabbedPane.setMnemonicAt(2, KeyEvent.VK_3);

        tabbedPane.addTab("Rubrica", telephoneBook.getPanel());
        tabbedPane.setMnemonicAt(3, KeyEvent.VK_4);

        final ShoppingListGUI shoppingList = new ShoppingListGUI();
        tabbedPane.addTab("Lista della spesa", shoppingList.getPanel());
        tabbedPane.setMnemonicAt(4, KeyEvent.VK_5);

        // final Balance
        tabbedPane.addTab("Balance", new JPanel());
        tabbedPane.setMnemonicAt(BALANCE, KeyEvent.VK_6);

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
        MainFile.checkResources();
        try {
            new HomeGUI();
        } catch (ClassNotFoundException | IOException e) {
            e.printStackTrace();
        }
    }
}
