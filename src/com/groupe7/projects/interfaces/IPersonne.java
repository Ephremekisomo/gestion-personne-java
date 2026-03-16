package com.groupe7.projects.interfaces;

import java.util.List;

import com.groupe7.projects.model.Personne;
import com.groupe7.projects.model.Telephone;

public interface IPersonne {
	
	 public int nouveau();

	    public int enregistrer(Personne personne);

	    public int supprimer(int id);

	    public Personne getPersonne(int id);

	    public List<Telephone> getTelephonePersonnes(int id);

	    public String toString();

}
