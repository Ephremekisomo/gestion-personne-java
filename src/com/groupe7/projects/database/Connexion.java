package com.groupe7.projects.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;




public  class Connexion {
	

	

	    private static Connexion instance;
	    private Connection connection;

	    private String url = "jdbc:mysql://localhost:3306/gestion_personnes";
	    private String user = "root";
	    private String password = "";

	    private Connexion() {
	        try {

	            connection = DriverManager.getConnection(url, user, password);
	            System.out.println("Connexion réussie");

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    public static Connexion getInstance() {

	        if(instance == null) {
	            instance = new Connexion();
	        }

	        return instance;
	    }

	    public Connection getConnection() {
	        return connection;
	    }

	}  
	



		
		
	
	
	
	


