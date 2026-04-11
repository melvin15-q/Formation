public class Mur extends Bloc{
	
	private boolean porteur;
	
	public Mur(final int longueur, final int largeur, final int hauteur, boolean porteur) throws IllegalBlocException {
		super(longueur, largeur, hauteur);
		porteur = this.porteur;
		this.couleur = Couleur.GRIS;
	}
	
	public boolean estTraversable() {
		if(porteur)
			return false;
		else
			return true;
	}

	@Override
	public void afficherDescription() {
		// TODO Auto-generated method stub
		
	}
}