public class Main{
	public static void main(String[] arg) {
/*		
		 //Exercice1: afficher helloworld
		 String texte = "Hello world";
		System.out.println(texte);
		
		//Exercice2: fonction poour affchier le message Bonjour Marry
		Main.affichage("Marty");
		
		//Exercice 3: parcourir un tableau a la recherche du nombre fois que 0 apparait
		int[] tab = {1,4,0,5,45,0,6};
		int cpt = 0;
		
		for(int i = 0; i < tab.length; i++ ) {
			if (tab[i] == 0)
				cpt++;
		}
		System.out.println("le nombre de est : " + cpt);*/
		
		
		//Kit kitDemarage = new Kit();
		//kitDemarage.affichageKit();
		
		try {
			Porte p = new Porte(1, 2, 3, true);
			p.verouiller();
		}
		catch(PorteVerrouilleException exception){
			System.out.println("La porte est deja verouiller !");
		}
		catch (IllegalBlocException e) {
			System.out.println("Impossible de construire le bloc.");
		}

			
		
	}

		
		
		
		
	
	/*public static void affichage(final String text) {
		System.out.println("Bonjour " + text);
	}*/
	
}