package gestion.etudiants;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		int choix;
		Scanner sc = new Scanner(System.in);
		do {
			
			System.out.println("-------------------------BIENVENU DANS L'APPLICATION DE GESTION DES NOTES-------------------------\n\n");
			
			System.out.print("Combien d'etudiant souhetez vous enregistrer ?(au moins 1) : ");
			int nb = sc.nextInt();//recuperation du nombre d'etudiant
			sc.nextLine();
				
			
			//Creation du tableau contenant les etudiants
			Etudiant[] ecole = new Etudiant[nb];
			
			//Remplissage du tableau
			for(int i = 0; i < nb; i++) {
				
				System.out.print("Etudiant " + (i+1) + " \n");
				System.out.print("Nom : ");
				String newName = sc.nextLine();
				System.out.print("Prenom : ");
				String newPrenom = sc.nextLine();
				
				//Verification de la note
				double newNote;
				do {
					System.out.print("Note(entre 0 et 20) : ");
					
					newNote = sc.nextDouble();
					sc.nextLine();
					
					if(newNote < 0 || newNote > 20 )
						System.out.print("Note invalide  ");
						
					}while(newNote < 0 || newNote > 20);
				sc.nextLine();
			
				
				
				ecole[i] = new  Etudiant(newName, newPrenom, newNote);
			}
			
			//Affichag des etudiants avec leur notes
			System.out.println("\n\n==========LISTE DES ETUDIANTS==========");
			for(int i = 0; i < nb; i++) {
				ecole[i].afficherEtudiant();
			}
			
			Classe gestion = new Classe(ecole);
			gestion.etudiantAdmis();//liste des etudiants admis
			gestion.meilleureNote();//a meilleure note 
			gestion.pireNote();//la pire nonte
			gestion.moyenneClasse();//la moyenne de la classe 
			
			System.out.print("\n\nVoulez vous recommencer (si oui tapez 1 sinon taper 0) ? ");
			choix = sc.nextInt();
		}while(choix == 1 );
		System.out.print("========Au revoir !!========");
		
		sc.close();
		
	}

}
