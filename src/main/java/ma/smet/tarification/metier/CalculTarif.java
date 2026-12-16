package ma.smet.tarification.metier;

import ma.smet.commun.Montant;

public class CalculTarif {
    static final Montant FRAIS_DE_SERVICE = Montant.de("50");
    private final TarifsCompagnie tarifs;
    public CalculTarif(TarifsCompagnie tarifs) { this.tarifs = tarifs; }
    public Montant prixFinal(String numeroVol, boolean abonne) {
        Montant base = tarifs.tarifDeBase(numeroVol);
        return (abonne ? base.remise(10) : base).plus(FRAIS_DE_SERVICE);
    }
}