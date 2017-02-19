package it.unibo.coinquify.home;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;

import it.unibo.coinquify.calendar.view.CalendarGUI;

import java.awt.FlowLayout;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import java.awt.GridLayout;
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
        /*now i add a tabbed pane to home gui, with the calendar panel*/
        final JTabbedPane calendar = new JTabbedPane(JTabbedPane.TOP);
        calendar.add(new CalendarGUI().getPanel());
        calendar.setTitleAt(0, "Calendar");
        this.getContentPane().add(calendar);
        /*end*/
        this.setVisible(true);
        this.pack();
    }
    /**
     * main.
     * @param args of main
     */
    public static void main(final String[] args) {
        new HomeGUI();
    }
}
