
package ma.smet.tarification.adaptateurs;

import ma.smet.commun.Montant;
import ma.smet.tarification.metier.TarifsCompagnie;

public class CompagnieAvecRelance implements TarifsCompagnie {

    private final TarifsCompagnie source;

    public CompagnieAvecRelance(TarifsCompagnie source) {
        this.source = source;
    }

    @Override
    public Montant tarifDeBase(String numeroVol) {

        for (int tentative = 1; tentative <= 3; tentative++) {
            try {
                return source.tarifDeBase(numeroVol);
            } catch (RuntimeException e) {
                if (tentative == 3) {
                    throw e;
                }
            }
        }

        throw new IllegalStateException("Erreur inattendue");
    }
}
