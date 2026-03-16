package com.groupe7.projects.model;

public class PersonneAdresse {
	
	 private int id;
	    private String avenue;
	    private int numero_avenue;
	    
	    
		public PersonneAdresse(int id, String avenue, int numero_avenue) {
		
			this.id = id;
			this.avenue = avenue;
			this.numero_avenue = numero_avenue;
		}


		public int getId() {
			return id;
		}


		public void setId(int id) {
			this.id = id;
		}


		public String getAvenue() {
			return avenue;
		}


		public void setAvenue(String avenue) {
			this.avenue = avenue;
		}


		public int getNumero_avenue() {
			return numero_avenue;
		}


		public void setNumero_avenue(int numero_avenue) {
			this.numero_avenue = numero_avenue;
		}
		
		
	    
	    

}
