package com.groupe7.projects.dao;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JComboBox;

import com.groupe7.projects.database.Connexion;
import com.groupe7.projects.model.Personne;
import com.groupe7.projects.model.Sexe;

public class PersonneDAO {

    private Connection con;

    public PersonneDAO() {

        con = Connexion.getInstance().getConnection();

    }
    
    public boolean enregistrer(Personne p) {

        try {

            CallableStatement cs =
            con.prepareCall("{call sp_insert_personne(?,?,?,?,?)}");

            cs.setInt(1, p.getId());
            cs.setString(2, p.getNom());
            cs.setString(3, p.getPostnom());
            cs.setString(4, p.getPrenom());
            cs.setString(5, p.getSexe().name());

            cs.execute();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }
    
    public boolean supprimer(int id) {

        try {

            CallableStatement cs =
            con.prepareCall("{call sp_delete_personne(?)}");

            cs.setInt(1, id);

            cs.execute();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }
    
    public List<Personne> getPersonnes() {

        List<Personne> liste = new ArrayList<>();
        JComboBox<String> cbSexe = new JComboBox<>(new String[]{"M","F"});

        try {

            CallableStatement cs =
            con.prepareCall("{call sp_select_personnes()}");

            ResultSet rs = cs.executeQuery();

            while (rs.next()) {

                Personne p = new Personne();

                p.setId(rs.getInt("id"));
                p.setNom(rs.getString("nom"));
                p.setPostnom(rs.getString("postnom"));
                p.setPrenom(rs.getString("prenom"));
                p.setSexe(Sexe.valueOf(cbSexe.getSelectedItem().toString()));
                liste.add(p);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return liste;
    }
    
    
    public Personne getPersonne(int id) {

        Personne p = null;

        try {

            CallableStatement cs =
            con.prepareCall("{call sp_select_personne(?)}");

            cs.setInt(1, id);

            ResultSet rs = cs.executeQuery();

            if (rs.next()) {

                p = new Personne();

                p.setId(rs.getInt("id"));
                p.setNom(rs.getString("nom"));
                p.setPostnom(rs.getString("postnom"));
                p.setPrenom(rs.getString("prenom"));
                p.setSexe(Sexe.valueOf(rs.getString("sexe")));
            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return p;
    }
    
    
    
}