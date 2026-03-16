package com.groupe7.projects.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.List;

import com.groupe7.projects.dao.PersonneDAO;
import com.groupe7.projects.model.Personne;
import com.groupe7.projects.model.Sexe;

public class PersonneForm  extends JFrame {
	
	
	  JTextField txtId = new JTextField();
	    JTextField txtNom = new JTextField();
	    JTextField txtPostnom = new JTextField();
	    JTextField txtPrenom = new JTextField();
	   // JTextField txtSexe = new JTextField();
	    JComboBox<String> cbSexe = new JComboBox<>(new String[]{"M","F"});

	    JButton btnEnregistrer = new JButton("Enregistrer");
	    JButton btnSupprimer = new JButton("Supprimer");
	    JButton btnCharger = new JButton("Charger");

	    JTable table = new JTable();
	    DefaultTableModel model;

	    PersonneDAO dao = new PersonneDAO();

	    public PersonneForm() {

	        setTitle("Gestion des personnes");
	        setSize(700,500);
	        setLayout(null);

	        JLabel l1 = new JLabel("ID");
	        l1.setBounds(20,20,100,25);
	        add(l1);

	        txtId.setBounds(120,20,150,25);
	        add(txtId);

	        JLabel l2 = new JLabel("Nom");
	        l2.setBounds(20,60,100,25);
	        add(l2);

	        txtNom.setBounds(120,60,150,25);
	        add(txtNom);

	        JLabel l3 = new JLabel("Postnom");
	        l3.setBounds(20,100,100,25);
	        add(l3);

	        txtPostnom.setBounds(120,100,150,25);
	        add(txtPostnom);

	        JLabel l4 = new JLabel("Prenom");
	        l4.setBounds(20,140,100,25);
	        add(l4);

	        txtPrenom.setBounds(120,140,150,25);
	        add(txtPrenom);

	        JLabel l5 = new JLabel("Sexe");
	        l5.setBounds(20,180,100,25);
	        add(l5);

	        cbSexe.setBounds(120,180,150,25);
	        add(cbSexe);

	        btnEnregistrer.setBounds(300,20,120,30);
	        add(btnEnregistrer);

	        btnSupprimer.setBounds(300,70,120,30);
	        add(btnSupprimer);

	        btnCharger.setBounds(300,120,120,30);
	        add(btnCharger);

	        model = new DefaultTableModel();
	        model.addColumn("ID");
	        model.addColumn("Nom");
	        model.addColumn("Postnom");
	        model.addColumn("Prenom");
	        model.addColumn("Sexe");

	        table.setModel(model);

	        JScrollPane sp = new JScrollPane(table);
	        sp.setBounds(20,230,640,200);
	        add(sp);
	        
	       

	        btnEnregistrer.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {

	                Personne p = new Personne();
	                p.setId(Integer.parseInt(txtId.getText()));
	                p.setNom(txtNom.getText());
	                p.setPostnom(txtPostnom.getText());
	                p.setPrenom(txtPrenom.getText());
	                p.setSexe(Sexe.valueOf(cbSexe.getSelectedItem().toString()));
	               
	                dao.enregistrer(p);

	                chargerTable();

	            }
	        });

	        btnSupprimer.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {

	                int id = Integer.parseInt(txtId.getText());

	                dao.supprimer(id);

	                chargerTable();

	            }
	        });

	        btnCharger.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {

	                chargerTable();

	            }
	        });

	    }

	    public void chargerTable() {

	        model.setRowCount(0);

	        List<Personne> liste = dao.getPersonnes();

	        for(Personne p : liste) {

	            model.addRow(new Object[]{
	                p.getId(),
	                p.getNom(),
	                p.getPostnom(),
	                p.getPrenom(),
	                p.getSexe()
	            });

	        }

	    }


}
