package ma.smet.tarification.adaptateurs;

import org.springframework.stereotype.Component;
import ma.smet.commun.Montant;
import ma.smet.tarification.metier.TarifsCompagnie;

@Component
public class CompagnieSimulee implements TarifsCompagnie {

    @Override
    public Montant tarifDeBase(String numeroVol) {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return switch (numeroVol) {
            case "AT205" -> Montant.de("1800");
            case "AT410" -> Montant.de("2400");
            default -> throw new IllegalArgumentException(
                    "Vol inconnu : " + numeroVol
            );
        };
    }
}