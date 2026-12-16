package ma.smet.reservation.metier;

import ma.smet.commun.Montant;
import ma.smet.paiement.adaptateurs.AdaptateurBanque;
import ma.smet.paiement.metier.ResultatPaiement;
import ma.smet.paiement.metier.ServicePaiement;
import ma.smet.tarification.metier.CalculTarif;

import java.util.UUID;

public class ServiceReservation {
    private final CalculTarif calculTarif;
    private final ServicePaiement paiement;
    //private AdaptateurBanque adaptateurBanque;
    public ServiceReservation(CalculTarif calculTarif, ServicePaiement paiement) {
        this.calculTarif = calculTarif;
        this.paiement = paiement;
    }
    public Reservation reserver(
            String client,
            String numeroVol,
            boolean abonne,
            String moyen) {

        Montant prix = calculTarif.prixFinal(numeroVol, abonne);

        ResultatPaiement resultat = paiement.payer( moyen, prix,client);

        if (!resultat.accepte()) {
            throw new IllegalStateException("Paiement refusé");
        }

        return new Reservation(
                "R-" + java.util.UUID.randomUUID(),
                client,
                numeroVol,
                prix,
                resultat.reference()
        );
    }
}