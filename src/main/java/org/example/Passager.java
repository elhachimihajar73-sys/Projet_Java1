import java.util.List;
import java.util.ArrayList;
public class Passager extends Personne {
    private String passeport;
    private List<Integer> numerosVolsReserves; // juste les IDs des vols

    public Passager(int id, String nom, String prenom, String adresse,
                    String contact, String passeport) {
        super(id, nom, prenom, adresse, contact);
        this.passeport = passeport;
        this.numerosVolsReserves = new ArrayList<>();
    }

    public void reserverVol(int numeroVol, GestionnaireReservations gestionnaire) {
        Reservation r = gestionnaire.ajouterReservation(numeroVol, this.getId());
        numerosVolsReserves.add(numeroVol);
        System.out.println("Réservation confirmée : " + r.getNumeroReservation());
    }

    public void annulerReservation(int numeroReservation, GestionnaireReservations gestionnaire) {
        gestionnaire.annulerReservation(numeroReservation);
        System.out.println("Réservation " + numeroReservation + " annulée.");
    }

    public List<Integer> getNumerosVolsReserves() { return numerosVolsReserves; }
    public String getPasseport() { return passeport; }
}
