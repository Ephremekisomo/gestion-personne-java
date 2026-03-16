package com.groupe7.projects.gui;

import javax.swing.*;
import java.awt.event.*;

public class mainform extends JFrame {

    JMenuBar menuBar = new JMenuBar();

    JMenu menuPersonne = new JMenu("Personne");
    JMenu menuTelephone = new JMenu("Telephone");
    JMenu menuRapport = new JMenu("Rapport");

    JMenuItem itemPersonne = new JMenuItem("Gestion Personne");
    JMenuItem itemTelephone = new JMenuItem("Gestion Telephone");
    JMenuItem itemRapport = new JMenuItem("Rapport des personnes");

    public mainform() {

        setTitle("Gestion des personnes");
        setSize(800,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setJMenuBar(menuBar);

        menuBar.add(menuPersonne);
        menuBar.add(menuTelephone);
        menuBar.add(menuRapport);

        menuPersonne.add(itemPersonne);
        menuTelephone.add(itemTelephone);
        menuRapport.add(itemRapport);

        itemPersonne.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                PersonneForm f = new PersonneForm();
                f.setVisible(true);

            }

        });

        itemTelephone.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                TelephoneForm f = new TelephoneForm();
                f.setVisible(true);

            }

        });

        itemRapport.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                SwingUtilities.invokeLater(() -> new RapportForm());

            }

        });

    }

}