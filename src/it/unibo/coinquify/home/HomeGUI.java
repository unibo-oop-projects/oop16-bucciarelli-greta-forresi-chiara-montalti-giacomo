package it.unibo.coinquify.home;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

import it.unibo.coinquify.calendar.view.CalendarGUI;

import java.awt.BorderLayout;

/**
 * The main GUI.
 */
public class HomeGUI extends JFrame {
    /**
     * 
     */
    private static final long serialVersionUID = 7223242357308163399L;

    /**
     * public constructor.
     */
    public HomeGUI() {
        this.getContentPane().setLayout(new BorderLayout());
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        /* now i add a tabbed pane to home gui, with the calendar panel */
        this.addPanel("Calendar", new CalendarGUI().getPanel());
        /* end */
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
        new HomeGUI();
    }
}
