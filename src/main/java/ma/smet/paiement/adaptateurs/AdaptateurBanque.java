package ma.smet.paiement.adaptateurs;

import org.springframework.stereotype.Component;
import ma.smet.commun.Montant;
import ma.smet.paiement.metier.Prestataire;
import ma.smet.paiement.metier.ResultatPaiement;
import java.util.UUID;

@Component
public class AdaptateurBanque implements Prestataire {

    @Override
    public String moyen() {
        return "CARTE";
    }

    @Override
    public ResultatPaiement debiter(Montant montant, String client) {
        return new ResultatPaiement(
                true,
                "BNK-" + UUID.randomUUID()
        );
    }
}