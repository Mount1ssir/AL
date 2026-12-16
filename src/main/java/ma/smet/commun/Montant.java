package ma.smet.commun;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Montant(BigDecimal valeur) {
    public Montant {
        if (valeur.signum() < 0) throw new IllegalArgumentException("Montant négatif");
        valeur = valeur.setScale(2, RoundingMode.HALF_UP);
    }
    public static Montant de(String v) { return new Montant(new BigDecimal(v)); }
    public Montant remise(int pourcentage) {
        return new Montant(valeur.multiply(BigDecimal.valueOf(100 - pourcentage))
                .divide(BigDecimal.valueOf(100)));
    }
    public Montant plus(Montant autre) { return new Montant(valeur.add(autre.valeur)); }
}