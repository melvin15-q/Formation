public class Porte extends Bloc{
	
	private boolean verouiller;

	public Porte(int longueur, int largeur, int hauteur, boolean verouiller) {
		super(longueur, largeur, hauteur);
		verouiller = this.verouiller;
		
	}
	
	public boolean estVerouiller() {
		if(verouiller)
			return true;
		else
			return false;
	}
}