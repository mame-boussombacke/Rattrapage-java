package presentation;

import service.EmployeService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        EmployeService service = new EmployeService();
        Scanner sc = new Scanner(System.in);

        int choix;

        do {
            System.out.println("\n===== GESTION DES EMPLOYÉS =====");
            System.out.println("1. Ajouter un employé");
            System.out.println("2. Afficher tous les employés");
            System.out.println("3. Rechercher un employé");
            System.out.println("4. Afficher les statistiques");
            System.out.println("5. Quitter");
            System.out.print("Votre choix : ");

            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    System.out.println("=== Ajout ===");
                    System.out.print("Matricule : ");
                    String mat = sc.nextLine();

                    System.out.print("Nom : ");
                    String nom = sc.nextLine();

                    System.out.print("Prénom : ");
                    String prenom = sc.nextLine();

                    System.out.print("Département : ");
                    String dep = sc.nextLine();

                    System.out.print("Salaire brut : ");
                    double sb = sc.nextDouble();

                    service.inscrireEmploye(mat, nom, prenom, dep, sb);
                    break;

                case 2:
                    service.afficherTousLesEmployes();
                    break;

                case 3:
                    System.out.print("Matricule : ");
                    String m = sc.nextLine();
                    service.rechercherEtAfficher(m);
                    break;

                case 4:
                    service.afficherStatistiques();
                    break;

                case 5:
                    System.out.println("Fin du programme...");
                    break;

                default:
                    System.out.println("❌ Choix invalide");
            }

        } while (choix != 5);
    }
}