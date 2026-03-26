public class Porte extends Bloc{
	
	private boolean verouille;

	public Porte(int longueur, int largeur, int hauteur, boolean verouille) throws IllegalBlocException{
		
		super(longueur, largeur, hauteur);
		this.verouille = verouille;
		this.couleur = Couleur.BLEU;
		
	}
	
	public boolean estVerouiller() {
		if(verouille)
			return true;
		else
			return false;
	}
	
	public void verouiller() throws PorteVerrouilleException {
		if(!verouille)
			verouille = true;
		else 
			throw new PorteVerrouilleException();
		
	}


	@Override
	public void afficherDescription() {
		// TODO Auto-generated method stub
		
	}
}