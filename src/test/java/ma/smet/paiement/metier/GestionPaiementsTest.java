
package ma.smet.paiement.metier;

import ma.smet.commun.Montant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class GestionPaiementsTest {

    // Faux prestataire utilisé uniquement pour les tests
    record FauxPrestataire(String moyen) implements Prestataire {
        @Override
        public ResultatPaiement debiter(Montant montant, String client) {
            return new ResultatPaiement(true, moyen + "-1");
        }
    }

    private GestionPaiements gestion;

    @BeforeEach
    void setUp() {
        gestion = new GestionPaiements(List.of(
                new FauxPrestataire("CARTE"),
                new FauxPrestataire("OPERATEUR")
        ));
    }

    @Test
    void paiementParCarte() {
        ResultatPaiement resultat =
                gestion.payer("CARTE", Montant.de("100"), "ahmed");

        assertTrue(resultat.accepte());
        assertEquals("CARTE-1", resultat.reference());
    }

    @Test
    void paiementParOperateur() {
        ResultatPaiement resultat =
                gestion.payer("OPERATEUR", Montant.de("200"), "sara");

        assertTrue(resultat.accepte());
        assertEquals("OPERATEUR-1", resultat.reference());
    }

    @Test
    void moyenInconnu() {
        assertThrows(IllegalArgumentException.class, () ->
                gestion.payer("CHEQUE", Montant.de("100"), "ali")
        );
    }

    @Test
    void listeDesMoyensDisponibles() {
        assertEquals(
                Set.of("OPERATEUR", "CARTE"),
                gestion.moyensDisponibles()
        );
    }
}
