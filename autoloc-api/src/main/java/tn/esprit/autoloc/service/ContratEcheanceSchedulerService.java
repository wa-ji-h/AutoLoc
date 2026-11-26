package tn.esprit.autoloc.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.repository.IContratRepository;

@Service
public class ContratEcheanceSchedulerService {

    private final IContratRepository contratRepository;

    public ContratEcheanceSchedulerService(IContratRepository contratRepository) {
        this.contratRepository = contratRepository;
    }

    @Scheduled(cron = "0 0 7 * * *")
    public void verifierContrats() {

        LocalDate aujourdHui = LocalDate.now();
        LocalDate limite = aujourdHui.plusDays(2);

        List<Contrat> contrats = contratRepository.findAll();

        for (Contrat contrat : contrats) {

            if (contrat.getReservation() != null) {

                LocalDate dateFin = contrat.getReservation().getDateFin();

                if (dateFin != null &&
                        !dateFin.isBefore(aujourdHui) &&
                        !dateFin.isAfter(limite)) {

                    System.out.println("Contrat proche de l'échéance : "
                            + contrat.getIdContrat());
                }
            }
        }
    }
}