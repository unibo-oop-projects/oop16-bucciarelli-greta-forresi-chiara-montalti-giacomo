package it.unibo.coinquify.noticeboard.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

import it.unibo.coinquify.noticeboard.controller.NoticeBoardController;
import it.unibo.coinquify.noticeboard.controller.NoticeBoardControllerImpl;
import it.unibo.coinquify.utils.PaneGUI;

public class NoticeBoardGUI implements PaneGUI{

    private JPanel panel;
    private NoticeBoardController controller;

    public NoticeBoardGUI() {
        this.panel = new JPanel();
        this.controller = new NoticeBoardControllerImpl();

        this.panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 0.3;
        gbc.weighty = 1.0;
        gbc.gridx = 0;
        gbc.gridy = 0;


        JPanel mainJpRules = new JPanel(new BorderLayout());
        mainJpRules.setBorder(new TitledBorder("Regole della casa"));
        JPanel listOfRules = new JPanel(new GridLayout(0, 1));
        mainJpRules.add(listOfRules, BorderLayout.CENTER);

        JPanel postIt = new JPanel(new FlowLayout());
        postIt.setBorder(new TitledBorder("Post It"));

        this.panel.add(mainJpRules, gbc);
        gbc.weightx = 0.7;
        gbc.gridx = 1;        this.panel.add(postIt, gbc);
        mainJpRules.setMinimumSize(new Dimension(400,100));

        postIt.add(new JButton("Apri PostIT1 di esempio"));
        postIt.add(new JButton("Apri PostIT2 di esempio"));

        listOfRules.add(new JLabel("1. Non avrò altro Dio all'infuori di Viroli"));
        listOfRules.add(new JLabel("2. Sempre sia lodato Java"));
        listOfRules.add(new JLabel("3. Sono cosciente del fatto che tutto sia tracciato"));

        mainJpRules.add(new JButton("Modifica"),BorderLayout.SOUTH);

        this.panel.setVisible(true);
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
