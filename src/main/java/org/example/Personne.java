public abstract class Personne {
    private int id;
    private String nom;
    private String prenom;
    private String adresse;
    private String contact;

    public Personne(int id, String nom, String prenom, String adresse, String contact) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.contact = contact;
    }

    public void obtenirInfos() {
        System.out.println("ID: " + id + " | Nom: " + nom + " " + prenom +
                " | Adresse: " + adresse + " | Contact: " + contact);
    }

    // Getters
    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
}


