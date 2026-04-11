import java.util.LinkedHashSet;
import java.util.Set;


public class Kit {
	private Set<IBloc> blocs = new LinkedHashSet<IBloc>();
	private Set<String> motCles = new LinkedHashSet<String>();
	
	public Kit() throws IllegalBlocException {
		blocs.add(new Mur(3, 2, 2, true));
		blocs.add(new Mur(3, 2, 2, true));
		blocs.add(new Mur(2, 1, 2, false));
		blocs.add(new Mur(2, 1, 2, false));
		blocs.add(new Porte(1, 2, 2, true));
		
		motCles.add("Cabane");
		motCles.add("Muraille");
	}
	
	public void affichageKit() {
		System.out.println("Le nombre de blocs dans kit est : " + blocs.size());
		System.out.println("La liste des mots cles : ");
		for(String motCles : motCles) {
			System.out.println(motCles + " ");
		}
	}

}
