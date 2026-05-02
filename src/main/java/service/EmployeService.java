package service;
import model.Employe;
import repository.EmployeRepository;

public class EmployeService {

    private EmployeRepository repo = new EmployeRepository();

    public void inscrireEmploye(String matricule, String nom, String prenom,
                                String departement, double salaireBrut) {

        if (matricule == null || matricule.isEmpty()) {
            System.out.println("❌ Matricule invalide");
            return;
        }

        if (repo.rechercherParMatricule(matricule) != null) {
            System.out.println("❌ Matricule déjà existant");
            return;
        }

        if (nom.isEmpty() || prenom.isEmpty()) {
            System.out.println("❌ Nom ou prénom vide");
            return;
        }

        if (salaireBrut <= 0) {
            System.out.println("❌ Salaire invalide");
            return;
        }

        Employe e = new Employe(matricule, nom, prenom, departement, salaireBrut);
        repo.ajouter(e);

        System.out.println("✔ Employé enregistré avec succès.");
    }

    public void afficherTousLesEmployes() {
        for (Employe e : repo.getAll()) {
            e.afficher();
        }
    }

    public void rechercherEtAfficher(String matricule) {
        Employe e = repo.rechercherParMatricule(matricule);
        if (e != null) {
            e.afficher();
        } else {
            System.out.println("❌ Employé introuvable");
        }
    }

    public void afficherStatistiques() {
        int total = repo.compter();
        double sommeBrut = 0;
        double sommeNet = 0;

        for (Employe e : repo.getAll()) {
            sommeBrut += e.getSalaireBrut();
            sommeNet += e.calculerSalaireNet();
        }

        System.out.println("===== STATISTIQUES =====");
        System.out.println("Nombre employés : " + total);
        System.out.println("Salaire brut moyen : " + (total == 0 ? 0 : sommeBrut / total));
        System.out.println("Salaire net moyen  : " + (total == 0 ? 0 : sommeNet / total));
    }
}