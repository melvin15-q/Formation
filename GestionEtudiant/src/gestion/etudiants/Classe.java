package gestion.etudiants;

public class Classe {
	
	private Etudiant[] gererEcole;
	
	public Classe(Etudiant[] ecole) {
		this.gererEcole = ecole;
	}

	//calcul de la meilleur note 
	public void meilleureNote() {
		double max = gererEcole[0].getNote();
		
		for(int i = 0; i < gererEcole.length; i++) {
			if(gererEcole[i].getNote() > max)
				max = gererEcole[i].getNote();
		}
		System.out.print("\n\n **La meilleure note est : " +  max + "**");
		
	}
	
	//calcul de la pire note
	public void pireNote() {
		double min = gererEcole[0].getNote();
		for(int i = 0; i < gererEcole.length; i++) {
			if(gererEcole[i].getNote() < min)
				min = gererEcole[i].getNote();
		}
		
		System.out.print("\n **La pire note est : " +  min + "**");
		
	}
	
	//clacul de la moyenne de la classe
	public void moyenneClasse() {
		double moyenne = 0;
		double somme = 0;
		
		for(int i = 0; i < gererEcole.length; i++) {
			somme +=  gererEcole[i].getNote();
		}
		
		moyenne = somme / gererEcole.length;
		System.out.print("\n **La moyenne des  note est : " +  moyenne + "**");
		
	}
	
	//calcul et afichage des etudiants admis
	public void etudiantAdmis() {
		System.out.print("\n\n=====LES ETUDIANTS ADMIS=====\n\n");
		for(int i = 0; i < gererEcole.length; i++) {
			if(gererEcole[i].getNote() >= 10)
				System.out.println("[ " + gererEcole[i].getNom() + " ]  [ " + gererEcole[i].getPrenom() + " ]   [ " + gererEcole[i].getNote() + " ] [ " + gererEcole[i].gestionMention() + "  ]" );
		}
	}
}

