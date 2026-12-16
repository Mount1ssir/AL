package ma.smet.reservation.adaptateurs;

import org.springframework.web.bind.annotation.*;

import ma.smet.reservation.metier.ServiceReservation;
import ma.smet.reservation.metier.Reservation;

@RestController
public class ReservationController {

    public record Demande(String client, String numeroVol,
                          boolean abonne, String moyen) {}

    private final ServiceReservation service;

    public ReservationController(ServiceReservation service) {
        this.service = service;
    }

    @PostMapping("/reservations")
    public Reservation reserver(@RequestBody Demande d) {
        return service.reserver(
                d.client(),
                d.numeroVol(),
                d.abonne(),
                d.moyen()
        );
    }
}