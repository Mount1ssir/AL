
package ma.smet.tarification.adaptateurs;

import ma.smet.commun.Montant;
import ma.smet.tarification.metier.TarifsCompagnie;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CompagnieEnCache implements TarifsCompagnie {

    private final TarifsCompagnie source;

    private final Map<String, Montant> cache =
            new ConcurrentHashMap<>();

    public CompagnieEnCache(TarifsCompagnie source) {
        this.source = source;
    }

    @Override
    public Montant tarifDeBase(String numeroVol) {
        return cache.computeIfAbsent(
                numeroVol,
                numero -> source.tarifDeBase(numero)
        );
    }
}
