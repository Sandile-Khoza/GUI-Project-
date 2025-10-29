/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gui02;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;

public class MyWindow extends JFrame implements ActionListener {
    
    private JMenu fileM, editM;
    private JMenuItem newOrderI, exitI, aboutI;
    private JMenuBar bar;
    private ButtonGroup group;
    
    private JRadioButton rbSmall, rbMedium, rbLarge;
    private JCheckBox chkCheese, chkOlive, chkMushroom, chkMeat;
    private JLabel lblTitle, lblAmountDue;
    private JTextField txtAmountDue;
    private JPanel p1, p2, p3, p4, p5;
    
    private JComboBox cboList;
    private JTextArea txtArea;
    
    public MyWindow() {
        
        super("Pizza Hut");
        //setSize(300,300);
        //setVisible(true);
        setLayout(new BorderLayout());
        createMenu();
        createRadio();
        createCheckBox();
        createTitle();
        createLabel();
        createArea();
}
    public void createArea() {
        String [] list = {"Something Meat", "Something Beer", "Something Soweto"};
        cboList = new JComboBox(list);
        cboList.addActionListener(this);
        
        txtArea = new JTextArea();
        
        p5 = new JPanel();
        p5.setLayout(new GridLayout (2,1));
        
        p5.add(cboList);
        p5.add(txtArea);
        
        add(p5, BorderLayout.CENTER);
    }
    public void actionPerformed(ActionEvent e) {
        int total = 0;
        Object source = e.getSource();
        if(rbSmall.isSelected())
            total += 15;
        
        else if(rbMedium.isSelected())
            total += 25;
        
        else if(rbLarge.isSelected())
            total += 40;
        
        txtAmountDue.setText("" + total);
        
        if(chkCheese.isSelected())
            total += 5;
        
        if(chkOlive.isSelected())
            total += 10;
        
        if(chkMushroom.isSelected())
            total += 15;
        
        if(chkMeat.isSelected())
            total += 20;
        
        txtAmountDue.setText("" + total);
        
        if(source == newOrderI) {
            rbSmall.setSelected(false);
            rbMedium.setSelected(false);
            rbLarge.setSelected(false);
            
            chkCheese.setSelected(false);
            chkOlive.setSelected(false);
            chkMushroom.setSelected(false);
            chkMeat.setSelected(false);
            txtAmountDue.setText(null);
            txtArea.setText(null);
            
            
        }
        if(cboList == source) {
            txtArea.setText(""+ cboList.getSelectedItem());
        }
    }
    public void createLabel() {
        lblAmountDue = new JLabel("Amount Due: R");
        txtAmountDue = new JTextField();
        
        p4 = new JPanel();
        p4.setLayout(new GridLayout (1,2));
        p4.setBorder(new TitledBorder("Display"));
        
        p4.add(lblAmountDue);
        p4.add(txtAmountDue);
        
        add(p4, BorderLayout.SOUTH);
        
    }
    public void createTitle() {
        lblTitle = new JLabel("Pizza Hut");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 28));
        
        p3 = new JPanel();
        p3.setLayout(new FlowLayout());
        
        p3.add(lblTitle);
        add(p3, BorderLayout.NORTH);
        
        
    }
    public void createCheckBox() {
        chkCheese = new JCheckBox("Cheese");
        chkCheese.addActionListener(this);
        
        chkOlive = new JCheckBox("Olives");
        chkOlive.addActionListener(this);
        
        chkMushroom = new JCheckBox("Mushrooms");
        chkMushroom.addActionListener(this);
        
        chkMeat = new JCheckBox("Meat");
        chkMeat.addActionListener(this);  
        
        p2 = new JPanel();
        p2.setBorder(new TitledBorder("Extras"));
        p2.setLayout(new GridLayout(4,1));
        
        p2.add(chkCheese);
        p2.add(chkOlive);
        p2.add(chkMushroom);
        p2.add(chkMeat);
        
        add(p2, BorderLayout.EAST);
        
    }
    
    public void createRadio() {
        rbSmall = new JRadioButton("Small");
        rbSmall.addActionListener(this);
        
        rbMedium = new JRadioButton("Medium");
        rbMedium.addActionListener(this);
        
        rbLarge = new JRadioButton("Large");
        rbLarge.addActionListener(this);
        
        
        group = new ButtonGroup();
        group.add(rbSmall);
        group.add(rbMedium);
        group.add(rbLarge);
        
        p1 = new JPanel();
        p1.setLayout(new GridLayout(3,1));
        p1.setBorder(new TitledBorder("Sizes"));
        
        p1.add(rbSmall);
        p1.add(rbMedium);
        p1.add(rbLarge);
        
        add(p1, BorderLayout.WEST);
        
    }
    public void createMenu() {
        bar = new JMenuBar();
        
        fileM = new JMenu("File");
        editM = new JMenu("Edit");
        
        newOrderI = new JMenuItem("New Order");
        newOrderI.addActionListener(this);
        
        exitI = new JMenuItem("Exit");
        aboutI = new JMenuItem("About Us");
        
        fileM.add(newOrderI);
        fileM.addSeparator();
        fileM.add(exitI);
        
        editM.add(aboutI);
        
        bar.add(fileM);
        bar.add(editM);
        
        setJMenuBar(bar); //never forget it! it makes it appear after all. 
        
    }
}