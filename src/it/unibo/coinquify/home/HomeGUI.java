package it.unibo.coinquify.home;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

import it.unibo.coinquify.calendar.view.CalendarGUI;
import it.unibo.coinquify.file.RoomMatesFile;

import java.awt.BorderLayout;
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
    private final Home home;

    /**
     * public constructor.
     * 
     * @throws IOException ex
     * @throws ClassNotFoundException ex
     * @throws FileNotFoundException ex
     */
    public HomeGUI() throws FileNotFoundException, ClassNotFoundException, IOException {
        this.home = new HomeImpl();
        this.getContentPane().setLayout(new BorderLayout());
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        /* now i add a tabbed pane to home gui, with the calendar panel */
        final CalendarGUI calendar = new CalendarGUI();
        this.addPanel("Calendar", calendar.getPanel());
        /* end */
        this.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(final java.awt.event.WindowEvent windowEvent) {
                if (JOptionPane.showConfirmDialog(null, "Vuoi davvero uscire?", "Esci?", JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION) {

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
            }
        });
        this.setVisible(true);
        this.pack();
    }

    private void addPanel(final String name, final JPanel panel) {
        final JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.add(panel);
        tabbedPane.setTitleAt(0, name);
        this.getContentPane().add(tabbedPane);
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
