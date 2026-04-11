package gestion.etudiants;

public class Etudiant {
	
	private String nom;
	private String prenom;
	private double note;
	
	public Etudiant(String nom, String prenom, double note) {
		this.nom = nom;
		this.prenom = prenom;
		this.note = note;
	}
	
	//getter et setter
	public String getNom() {
		return nom;
	}
	
	public String getPrenom() {
		return prenom;
		
	}	
	
	public double getNote() {
		return note;
	}
	
	public void setNom(String nom) {
		this.nom = nom;
	}
	
	public void setPrenom(String prenom) {
		this.nom = prenom;
	}
	
	public void setNote(double note) {
		this.note = note;
	}
	
	//Mension 
	public String gestionMention() {
		if(note < 10)
			return "Insuffisant";
		else if(note < 10)
			return "Passable";
		else if(note < 14)
			return "Assez-bien";
		else if(note < 16)
			return "Bien";
		else if(note >= 16)
			return "Exellent";
		else
			return null;
	}
	
	
	//afficher un etudiant
	public void afficherEtudiant() {
		System.out.println("[ " + nom + " ]  [ " + prenom + " ]   [ " + note + " ] [ " + gestionMention() + "  ]" );
	}
	
	
}
