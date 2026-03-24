public class Mur extends Bloc{
	
	private boolean porteur;
	
	public Mur(final int longueur, final int largeur, final int hauteur, boolean porteur) {
		super(longueur, largeur, hauteur);
		porteur = this.porteur;
	}
	
	public boolean estTraversable() {
		if(porteur)
			return false;
		else
			return true;
	}
}