import java.util.ArrayList;
import java.util.List;

public class GestionnaireReservations {
    private List<Passager> passagers;
    private List<Employe> employes;
    private List<Reservation> reservations;
    private int compteurReservation = 1;

    public GestionnaireReservations() {
        this.passagers = new ArrayList<>();
        this.employes = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    // --- CRUD Passagers ---
    public void ajouterPassager(Passager p) { passagers.add(p); }

    public Passager chercherPassager(int id) {
        for (Passager p : passagers)
            if (p.getId() == id) return p;
        return null;
    }

    public void supprimerPassager(int id) {
        passagers.removeIf(p -> p.getId() == id);
    }

    // --- CRUD Réservations ---
    public Reservation ajouterReservation(int numeroVol, int idPassager) {
        String date = java.time.LocalDate.now().toString();
        Reservation r = new Reservation(compteurReservation++, numeroVol, idPassager, date);
        reservations.add(r);
        return r;
    }

    public void annulerReservation(int numeroReservation) {
        for (Reservation r : reservations)
            if (r.getNumeroReservation() == numeroReservation)
                r.annulerReservation();
    }

    public void obtenirReservations(int idPassager) {
        System.out.println("=== Réservations du passager " + idPassager + " ===");
        for (Reservation r : reservations)
            if (r.getIdPassager() == idPassager)
                r.obtenirInfos();
    }
}



