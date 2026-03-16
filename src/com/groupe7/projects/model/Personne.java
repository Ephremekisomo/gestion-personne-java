package com.groupe7.projects.model;

import java.util.List;

import com.groupe7.projects.interfaces.IPersonne;

public class Personne  {
	
	
    private int id;
    private String nom;
    private String postnom;
    private String prenom;
    private List<Telephone> telephones;
	private Sexe sexe;

    public Personne() {
    }

   
    
	

	public Personne(int id, String nom, String postnom, String prenom, String sex, List<Telephone> telephones,
			Sexe sexe) {
		
		this.id = id;
		this.nom = nom;
		this.postnom = postnom;
		this.prenom = prenom;
		this.telephones = telephones;
		this.sexe = sexe;
	 }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPostnom() {
        return postnom;
    }

    public void setPostnom(String postnom) {
        this.postnom = postnom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Sexe getSexe() {
        return sexe;
    }

    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
    }

    public List<Telephone> getTelephones() {
        return telephones;
    }

    public void setTelephones(List<Telephone> telephones) {
        this.telephones = telephones;
    }
    
    @Override
    public String toString() {

        return nom + " " + prenom;

    }

}





	









	




