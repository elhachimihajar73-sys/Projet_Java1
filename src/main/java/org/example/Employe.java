public class Employe extends Personne {
    private int numeroEmploye;
    private String dateEmbauche;
    private String role; // "Pilote" ou "PersonnelCabine"

    public Employe(int id, String nom, String prenom, String adresse,
                   String contact, int numeroEmploye, String dateEmbauche, String role) {
        super(id, nom, prenom, adresse, contact);
        this.numeroEmploye = numeroEmploye;
        this.dateEmbauche = dateEmbauche;
        this.role = role;
    }

    public String obtenirRole() {
        return "Employé " + getNom() + " | Rôle : " + role;
    }

    public String getRole() { return role; }
    public int getNumeroEmploye() { return numeroEmploye; }
}

