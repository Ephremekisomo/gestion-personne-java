package com.groupe7.projects.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import com.groupe7.projects.dao.RapportDAO;
import com.groupe7.projects.model.Personne;
import com.groupe7.projects.model.Telephone;

public class RapportForm extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private RapportDAO rapportDAO;

    public RapportForm() {
        setTitle("Rapport des Personnes et Téléphones");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        rapportDAO = new RapportDAO();

        model = new DefaultTableModel();
        model.addColumn("ID Personne");
        model.addColumn("Nom Complet");
        model.addColumn("Sexe");
        model.addColumn("ID Téléphone");
        model.addColumn("Numéro Téléphone");

        table = new JTable(model);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        add(new JScrollPane(table), BorderLayout.CENTER);

        chargerDonnees();

        setVisible(true);
    }

    private void chargerDonnees() {
        List<Personne> personnes = rapportDAO.getListePersonnesAvecTelephones();

        for (Personne p : personnes) {
            List<Telephone> telephones = p.getTelephones();

            if (telephones.isEmpty()) {
                // Si pas de téléphone, on affiche quand même la personne
                model.addRow(new Object[]{
                        p.getId(),
                        p.getNom(),
                        p.getSexe(),
                        "",
                        ""
                });
            } else {
                // Affiche chaque téléphone sur une ligne
                for (Telephone t : telephones) {
                    model.addRow(new Object[]{
                            p.getId(),
                            p.getNom(),
                            p.getSexe(),
                            t.getId(),
                            t.getNumero()
                    });
                }
            }
        }
    }

    
}