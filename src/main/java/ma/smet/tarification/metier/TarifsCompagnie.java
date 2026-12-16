package ma.smet.tarification.metier;

import ma.smet.commun.Montant;

public interface TarifsCompagnie {
    Montant tarifDeBase(String numeroVol);
}