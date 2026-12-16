package ma.smet.config;

import ma.smet.tarification.adaptateurs.CompagnieEnCache;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

import ma.smet.paiement.metier.*;
import ma.smet.tarification.metier.*;
import ma.smet.reservation.metier.ServiceReservation;

@Configuration
public class ConfigMetier {

    @Bean
    ServicePaiement servicePaiement(List<Prestataire> prestataires) {
        return new GestionPaiements(prestataires);
    }

    @Bean
    public CalculTarif calculTarif(TarifsCompagnie tarifs) {
        return new CalculTarif(new CompagnieEnCache(tarifs));
    }
    @Bean
    ServiceReservation serviceReservation(
            CalculTarif calculTarif,
            ServicePaiement paiement) {
        return new ServiceReservation(calculTarif, paiement);
    }
}