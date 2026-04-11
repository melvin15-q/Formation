//  PREMIER EXERCICE SUR LES CLASSES

public abstract class Bloc implements IBloc {
	
	
	protected int longueur;
	protected int largeur;
	protected int hauteur;
	protected Couleur couleur;
	
	//constructeur 
	public Bloc(int longueur, int largeur, int hauteur)  throws IllegalBlocException{
		
		if (longueur < MIN_LONGUEUR || largeur < MIN_LARGEUR || hauteur < MIN_HAUTEUR) {
			
			throw new IllegalBlocException();
		}
		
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
	
	public void setCouleur(Couleur couleur) {
		this.couleur = couleur;
	}
	
}