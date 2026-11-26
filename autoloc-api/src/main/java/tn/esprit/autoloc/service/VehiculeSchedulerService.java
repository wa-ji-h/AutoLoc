package tn.esprit.autoloc.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.repository.IReservationRepository;

@Service
public class VehiculeSchedulerService {

    private final IReservationRepository reservationRepository;

    public VehiculeSchedulerService(IReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @Transactional
    @Scheduled(cron = "0 0 1 * * *")
    public void libererVehicules() {

        LocalDate aujourdHui = LocalDate.now();

        List<Reservation> reservations = reservationRepository.findAll();

        for (Reservation reservation : reservations) {

            if (reservation.getDateFin() != null &&
                    reservation.getDateFin().isBefore(aujourdHui) &&
                    reservation.getStatut() != StatutReservation.TERMINEE) {

                reservation.setStatut(StatutReservation.TERMINEE);

                if (reservation.getVehicule() != null) {
                    reservation.getVehicule().setStatut(StatutVehicule.DISPONIBLE);
                }

                reservationRepository.save(reservation);
            }
        }
    }
}