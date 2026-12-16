package ma.smet.tarification.metier;

import ma.smet.commun.Montant;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculTarifTest {
    private final CalculTarif calcul = new CalculTarif(vol -> Montant.de("1000"));
    @Test
    void remiseAbonne() {
        assertEquals(Montant.de("950"), calcul.prixFinal("AT205", true));
    }
    @Test
    void prixPleinNonAbonne() {
        assertEquals(Montant.de("1050"), calcul.prixFinal("AT205", false));
    }
}