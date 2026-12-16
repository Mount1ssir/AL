
package ma.smet.paiement.adaptateurs;

import ma.smet.commun.Montant;
import ma.smet.paiement.metier.Prestataire;
import ma.smet.paiement.metier.ResultatPaiement;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class AdaptateurPortefeuille implements Prestataire {

    @Override
    public String moyen() {
        return "PORTEFEUILLE";
    }

    @Override
    public ResultatPaiement debiter(Montant montant, String client) {

        String reference = "PF-" + UUID.randomUUID();

        return new ResultatPaiement(true, reference);
    }
}
