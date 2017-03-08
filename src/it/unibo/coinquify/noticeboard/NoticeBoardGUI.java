package it.unibo.coinquify.noticeboard;

import javax.swing.JPanel;

import it.unibo.coinquify.utils.PaneGUI;

public class NoticeBoardGUI implements PaneGUI{

    private JPanel panel;

    public NoticeBoardGUI() {
        this.panel = new JPanel();
    }

    @Override
    public JPanel getPanel() {
        return this.panel;
    }

    @Override
    public String getName() {
        return "Bacheca";
    }

}
