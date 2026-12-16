package ma.smet.paiement.metier;

import ma.smet.commun.Montant;

public interface Prestataire { // interface requise
    String moyen(); // "CARTE", "OPERATEUR"…
    ResultatPaiement debiter(Montant montant, String client);
}