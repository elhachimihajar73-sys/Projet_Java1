public class Reservation {
    private int numeroReservation;
    private int numeroVol;      // ID du vol (fourni par Personne 1)
    private int idPassager;
    private String dateReservation;
    private String statut;      // "CONFIRMEE" ou "ANNULEE"

    public Reservation(int numeroReservation, int numeroVol, int idPassager, String dateReservation) {
        this.numeroReservation = numeroReservation;
        this.numeroVol = numeroVol;
        this.idPassager = idPassager;
        this.dateReservation = dateReservation;
        this.statut = "CONFIRMEE";
    }

    public void confirmerReservation() { this.statut = "CONFIRMEE"; }
    public void annulerReservation()   { this.statut = "ANNULEE"; }

    public void modifierReservation(int nouveauNumeroVol) {
        this.numeroVol = nouveauNumeroVol;
        System.out.println("Réservation modifiée → nouveau vol : " + nouveauNumeroVol);
    }

    public void obtenirInfos() {
        System.out.println("Réservation #" + numeroReservation +
                " | Vol: " + numeroVol +
                " | Passager ID: " + idPassager +
                " | Date: " + dateReservation +
                " | Statut: " + statut);
    }

    // Getters
    public int getNumeroReservation() { return numeroReservation; }
    public int getNumeroVol() { return numeroVol; }
    public int getIdPassager() { return idPassager; }
    public String getStatut() { return statut; }
}