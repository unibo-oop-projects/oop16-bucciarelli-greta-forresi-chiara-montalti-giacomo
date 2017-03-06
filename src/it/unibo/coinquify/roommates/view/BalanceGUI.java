package it.unibo.coinquify.roommates.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Label;

import javax.swing.JLabel;
import javax.swing.JPanel;

import it.unibo.coinquify.utils.PaneGUI;

public class BalanceGUI implements PaneGUI {
    private JPanel mainPanel;
    private JPanel southPanel;
    private JPanel centerPanel;
    private JLabel labelTitle;
    
    public BalanceGUI() {
        this.mainPanel = new JPanel();
        this.centerPanel = new JPanel();
        this.southPanel = new JPanel();
        this.labelTitle = new JLabel("**BILANCIO DELLA CASA**");
        this.labelTitle.setHorizontalAlignment(JLabel.CENTER);
        this.southPanel.setLayout(new FlowLayout());
        this.centerPanel.setLayout( new GridLayout(1, 2));
        this.mainPanel.setLayout( new BorderLayout());
        
        this.mainPanel.add(BorderLayout.SOUTH, southPanel);
        this.mainPanel.add(BorderLayout.CENTER, centerPanel);
        this.mainPanel.add(BorderLayout.NORTH, labelTitle);
        this.mainDisplay();
    }
    
    private void mainDisplay(){
        
    }
    
    private void AddDebtDisplay(){
        
    }
    
  

    @Override
    public JPanel getPanel() {

        return this.mainPanel;
    }

}
