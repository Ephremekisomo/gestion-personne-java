package com.groupe7.projects.interfaces;

import java.util.List;

import com.groupe7.projects.model.Telephone;

public interface ITelephone {
	
	public int nouveau();

    public int enregistrer(Telephone telephone);

    public int supprimer(int id);

    public Telephone getTelephone(int id);

    public List<Telephone> getTelephones();

    public String toString();
}


