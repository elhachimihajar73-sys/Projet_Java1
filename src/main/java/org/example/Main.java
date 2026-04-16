public class Main {
    public static void main(String[] args) {

        GestionnaireReservations gestionnaire = new GestionnaireReservations();

        // Créer un passager
        Passager p = new Passager(1, "Dupont", "Alice", "Paris", "0600000000", "AB123456");
        gestionnaire.ajouterPassager(p);

        // Réserver un vol (utilise juste un numeroVol fictif pour l'instant)
        p.reserverVol(101, gestionnaire);

        // Voir les réservations
        gestionnaire.obtenirReservations(1);

        // Annuler
        p.annulerReservation(1, gestionnaire);
        gestionnaire.obtenirReservations(1);
    }
}


