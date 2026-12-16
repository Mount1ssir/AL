package ma.smet.paiement.adaptateurs;

import org.springframework.web.bind.annotation.*;
import ma.smet.paiement.metier.ServicePaiement;

import java.util.Set;

@RestController
public class PaiementController {

    private final ServicePaiement service;

    public PaiementController(ServicePaiement service) {
        this.service = service;
    }

    @GetMapping("/paiement/moyens")
    public Set<String> moyensDisponibles() {
        return service.moyensDisponibles();
    }
}