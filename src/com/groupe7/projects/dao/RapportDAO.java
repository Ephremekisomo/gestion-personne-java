package com.groupe7.projects.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.groupe7.projects.database.Connexion;
import com.groupe7.projects.interfaces.IRapport;
import com.groupe7.projects.model.Personne;
import com.groupe7.projects.model.Telephone;

public class RapportDAO implements IRapport {

    private Connection con;

    public RapportDAO() {
        con = Connexion.getInstance().getConnection();
    }

    @Override
    public List<Personne> getListePersonnesAvecTelephones() {
        List<Personne> liste = new ArrayList<>();
        try {
            CallableStatement cs = con.prepareCall("{call sp_liste_personnes()}");
            ResultSet rs = cs.executeQuery();
            while(rs.next()) {
                Personne p = new Personne();
                p.setId(rs.getInt("id"));
                p.setNom(rs.getString("nom"));
                p.setSexe(rs.getString("sexe").equals("M") ? com.groupe7.projects.model.Sexe.M : com.groupe7.projects.model.Sexe.F);

                // Créer le téléphone associé
                Telephone tel = new Telephone();
                tel.setId(rs.getInt("idtel"));
                tel.setNumero(rs.getString("numero"));

                // Ajouter le téléphone à la personne
                List<Telephone> telephones = new ArrayList<>();
                if(tel.getId() != 0) telephones.add(tel);
                p.setTelephones(telephones);

                liste.add(p);
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return liste;
    }
}