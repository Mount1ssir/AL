package ma.smet.paiement.metier;

import ma.smet.commun.Montant;

import java.util.Set;

public interface ServicePaiement { // interface offerte
    ResultatPaiement payer(String moyen, Montant montant, String client);
    Set<String> moyensDisponibles();
}