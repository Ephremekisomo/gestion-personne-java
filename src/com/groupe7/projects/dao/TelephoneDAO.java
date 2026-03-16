package com.groupe7.projects.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.groupe7.projects.database.Connexion;
import com.groupe7.projects.model.Telephone;

public class TelephoneDAO {
	
	
	  private Connection con;

	    public TelephoneDAO() {

	        con = Connexion.getInstance().getConnection();
	        
	    
	    }
	    
	    public boolean enregistrer(Telephone tel) {

	        try {

	            CallableStatement cs =
	            con.prepareCall("{call sp_insert_telephone(?,?,?,?)}");

	            cs.setInt(1, tel.getId());
	            cs.setInt(2, tel.getId_proprietaire());
	            cs.setString(3, tel.getInitial());
	            cs.setString(4, tel.getNumero());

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
	            con.prepareCall("{call sp_delete_telephone(?)}");

	            cs.setInt(1, id);

	            cs.execute();

	            return true;

	        } catch (Exception e) {

	            e.printStackTrace();
	            return false;

	        }

	    }
	    
	    public List<Telephone> getTelephones() {

	        List<Telephone> liste = new ArrayList<>();

	        try {

	            CallableStatement cs =
	            con.prepareCall("{call sp_select_telephones()}");

	            ResultSet rs = cs.executeQuery();

	            while(rs.next()) {

	                Telephone tel = new Telephone();

	                tel.setId(rs.getInt("id"));
	                tel.setId_proprietaire(rs.getInt("id_proprietaire"));
	                tel.setInitial(rs.getString("initial"));
	                tel.setNumero(rs.getString("numero"));

	                liste.add(tel);

	            }

	        } catch (Exception e) {

	            e.printStackTrace();

	        }

	        return liste;
	    }
	    
	    
	    
	    public List<Telephone> getTelephonesPersonne(int idPersonne) {

	        List<Telephone> liste = new ArrayList<>();

	        try {

	            CallableStatement cs =
	            con.prepareCall("{call sp_select_telephones_personne(?)}");

	            cs.setInt(1, idPersonne);

	            ResultSet rs = cs.executeQuery();

	            while(rs.next()) {

	                Telephone tel = new Telephone();

	                tel.setId(rs.getInt("id"));
	                tel.setId_proprietaire(rs.getInt("id_proprietaire"));
	                tel.setInitial(rs.getString("initial"));
	                tel.setNumero(rs.getString("numero"));

	                liste.add(tel);

	            }

	        } catch (Exception e) {

	            e.printStackTrace();

	        }

	        return liste;
	    }
	    
	    public Telephone getTelephone(int id) {

	        Telephone tel = null;

	        try {

	            CallableStatement cs =
	            con.prepareCall("{call sp_select_telephone(?)}");

	            cs.setInt(1, id);

	            ResultSet rs = cs.executeQuery();

	            if(rs.next()) {

	                tel = new Telephone();

	                tel.setId(rs.getInt("id"));
	                tel.setId_proprietaire(rs.getInt("id_proprietaire"));
	                tel.setInitial(rs.getString("initial"));
	                tel.setNumero(rs.getString("numero"));

	            }

	        } catch (Exception e) {

	            e.printStackTrace();

	        }

	        return tel;
	    }
	    
	
	
	
	

}
