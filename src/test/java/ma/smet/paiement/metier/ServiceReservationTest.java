
package ma.smet.paiement.metier;

import ma.smet.commun.Montant;
import ma.smet.reservation.metier.Reservation;
import ma.smet.reservation.metier.ServiceReservation;
import ma.smet.tarification.metier.CalculTarif;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ServiceReservationTest {

    // Faux service qui refuse toujours le paiement
    static class FauxServicePaiement implements ServicePaiement {

        @Override
        public ResultatPaiement payer(
                String moyen, Montant montant, String client) {

            return new ResultatPaiement(false, null);
        }

        @Override
        public Set<String> moyensDisponibles() {
            return Set.of("CARTE");
        }
    }
    @Test
    void reservationReussieSiPaiementAccepte() {

        CalculTarif calculTarif =
                new CalculTarif(numeroVol -> Montant.de("1800"));

        ServicePaiement fauxPaiement = new ServicePaiement() {

            @Override
            public ResultatPaiement payer(
                    String moyen, Montant montant, String client) {
                return new ResultatPaiement(true, "TEST-123");
            }

            @Override
            public Set<String> moyensDisponibles() {
                return Set.of("CARTE");
            }
        };

        ServiceReservation service =
                new ServiceReservation(calculTarif, fauxPaiement);

        Reservation reservation = service.reserver(
                "ahmed", "AT205", true, "CARTE"
        );

        assertNotNull(reservation);
        assertEquals("ahmed", reservation.client());
        assertEquals("AT205", reservation.numeroVol());
        assertEquals(Montant.de("1670"), reservation.prix());
        assertEquals("TEST-123", reservation.referencePaiement());
        assertTrue(reservation.reference().startsWith("R-"));
    }
    @Test
    void aucuneReservationSiPaiementRefuse() {

        CalculTarif calculTarif =
                new CalculTarif(numeroVol -> Montant.de("1800"));

        ServicePaiement fauxPaiement =
                new FauxServicePaiement();

        ServiceReservation service =
                new ServiceReservation(calculTarif, fauxPaiement);

        assertThrows(IllegalStateException.class, () -> {
            service.reserver(
                    "ahmed",
                    "AT205",
                    true,
                    "CARTE"
            );
        });
    }
}
