package ma.smet.reservation.metier;

import ma.smet.commun.Montant;

public record Reservation(String reference, String client, String numeroVol,
                          Montant prix, String referencePaiement) { }
