
package ma.smet.tarification.adaptateurs;

import ma.smet.commun.Montant;
import ma.smet.tarification.metier.TarifsCompagnie;

import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class CompagnieAvecRelanceTest {

    static class FausseCompagnie implements TarifsCompagnie {

        private final AtomicInteger compteur = new AtomicInteger();

        @Override
        public Montant tarifDeBase(String numeroVol) {

            int appel = compteur.incrementAndGet();

            if (appel <= 2) {
                throw new RuntimeException("Erreur réseau");
            }

            return Montant.de("1800");
        }

        public int nombreAppels() {
            return compteur.get();
        }
    }

    @Test
    void reessaieApresDeuxEchecsPuisReussit() {

        FausseCompagnie source = new FausseCompagnie();

        CompagnieAvecRelance compagnie =
                new CompagnieAvecRelance(source);

        Montant resultat = compagnie.tarifDeBase("AT205");

        assertEquals(Montant.de("1800"), resultat);
        assertEquals(3, source.nombreAppels());
    }
}
