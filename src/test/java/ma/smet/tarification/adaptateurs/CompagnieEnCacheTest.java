
package ma.smet.tarification.adaptateurs;

import ma.smet.commun.Montant;
import ma.smet.tarification.metier.TarifsCompagnie;

import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class CompagnieEnCacheTest {

    // Fausse compagnie qui compte le nombre d'appels
    static class FausseCompagnie implements TarifsCompagnie {

        private final AtomicInteger compteur = new AtomicInteger();

        @Override
        public Montant tarifDeBase(String numeroVol) {
            compteur.incrementAndGet();

            return switch (numeroVol) {
                case "AT205" -> Montant.de("1800");
                case "AT410" -> Montant.de("2400");
                default -> throw new IllegalArgumentException("Vol inconnu");
            };
        }

        public int nombreAppels() {
            return compteur.get();
        }
    }

    @Test
    void deuxDemandesMemeVolUnSeulAppel() {

        FausseCompagnie source = new FausseCompagnie();
        CompagnieEnCache cache = new CompagnieEnCache(source);

        Montant premier = cache.tarifDeBase("AT205");
        Montant deuxieme = cache.tarifDeBase("AT205");

        assertEquals(premier, deuxieme);
        assertEquals(1, source.nombreAppels());
    }

    @Test
    void deuxVolsDifferentsDeuxAppels() {

        FausseCompagnie source = new FausseCompagnie();
        CompagnieEnCache cache = new CompagnieEnCache(source);

        cache.tarifDeBase("AT205");
        cache.tarifDeBase("AT410");

        assertEquals(2, source.nombreAppels());
    }
}
