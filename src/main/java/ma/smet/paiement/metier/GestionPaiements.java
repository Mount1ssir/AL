package ma.smet.paiement.metier;

import ma.smet.commun.Montant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class GestionPaiements implements ServicePaiement {
    private final Map<String, Prestataire> prestataires = new HashMap<>();
    public GestionPaiements(List<Prestataire> liste) {
        for (Prestataire p : liste) prestataires.put(p.moyen(), p);
    }
    public ResultatPaiement payer(String moyen, Montant montant, String client) {
        Prestataire p = prestataires.get(moyen);
        if (p == null) throw new IllegalArgumentException("Moyen indisponible : " + moyen);
        return p.debiter(montant, client);
    }
    public Set<String> moyensDisponibles() { return Set.copyOf(prestataires.keySet()); }
}