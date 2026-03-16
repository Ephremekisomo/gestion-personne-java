package com.groupe7.projects.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.groupe7.projects.dao.PersonneDAO;
import com.groupe7.projects.dao.TelephoneDAO;
import com.groupe7.projects.model.Personne;
import com.groupe7.projects.model.Telephone;

import java.awt.event.*;
import java.util.List;

public class TelephoneForm extends JFrame {

    JTextField txtId = new JTextField();
    JTextField txtInitial = new JTextField();
    JTextField txtNumero = new JTextField();

    JComboBox<Personne> cbPersonne = new JComboBox<>();

    JButton btnAjouter = new JButton("Ajouter");
    JButton btnSupprimer = new JButton("Supprimer");
    JButton btnCharger = new JButton("Charger");

    JTable table = new JTable();
    DefaultTableModel model;

    TelephoneDAO telDAO = new TelephoneDAO();
    PersonneDAO persDAO = new PersonneDAO();

    public TelephoneForm() {

        setTitle("Gestion des téléphones");
        setSize(700,500);
        setLayout(null);

        JLabel l1 = new JLabel("ID");
        l1.setBounds(20,20,100,25);
        add(l1);

        txtId.setBounds(120,20,150,25);
        add(txtId);

        JLabel l2 = new JLabel("Personne");
        l2.setBounds(20,60,100,25);
        add(l2);

        cbPersonne.setBounds(120,60,150,25);
        add(cbPersonne);

        JLabel l3 = new JLabel("Initial");
        l3.setBounds(20,100,100,25);
        add(l3);

        txtInitial.setBounds(120,100,150,25);
        add(txtInitial);

        JLabel l4 = new JLabel("Numero");
        l4.setBounds(20,140,100,25);
        add(l4);

        txtNumero.setBounds(120,140,150,25);
        add(txtNumero);

        btnAjouter.setBounds(300,20,120,30);
        add(btnAjouter);

        btnSupprimer.setBounds(300,70,120,30);
        add(btnSupprimer);

        btnCharger.setBounds(300,120,120,30);
        add(btnCharger);

        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Personne");
        model.addColumn("Initial");
        model.addColumn("Numero");

        table.setModel(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20,200,640,200);
        add(sp);

        chargerPersonnes();

        btnAjouter.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                Telephone tel = new Telephone();

                tel.setId(Integer.parseInt(txtId.getText()));
                tel.setInitial(txtInitial.getText());
                tel.setNumero(txtNumero.getText());

                Personne p = (Personne) cbPersonne.getSelectedItem();
                tel.setId_proprietaire(p.getId());

                telDAO.enregistrer(tel);

                chargerTable();
            }
        });

        btnSupprimer.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                int id = Integer.parseInt(txtId.getText());

                telDAO.supprimer(id);

                chargerTable();
            }
        });

        btnCharger.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                chargerTable();
            }
        });

    }

    public void chargerPersonnes() {

        List<Personne> liste = persDAO.getPersonnes();

        for(Personne p : liste)
        {
            cbPersonne.addItem(p);
        }

    }

    public void chargerTable() {

        model.setRowCount(0);

        List<Telephone> liste = telDAO.getTelephones();

        for(Telephone t : liste)
        {
            model.addRow(new Object[]{

                    t.getId(),
                    t.getId_proprietaire(),
                    t.getInitial(),
                    t.getNumero()

            });
        }
    }

}