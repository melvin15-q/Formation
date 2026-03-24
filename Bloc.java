//  PREMIER EXERCICE SUR LES CLASSES

public class Bloc{
	private int longueur;
	private int largeur;
	private int hauteur;
	
	//constructeur 
	public Bloc(int longueur, int largeur, int hauteur) {
		longueur = this.longueur;
		largeur = this.largeur;
		hauteur = this.hauteur;
	}
	
	// definition des acceseurs 
	public int getlongueur() {
		return longueur;
	}
	
	public int getlargeur() {
		return largeur;
	}
	
	public int gethauteur(){
		return hauteur;
	}
	
}