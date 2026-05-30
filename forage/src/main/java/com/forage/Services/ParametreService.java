package com.forage.Services;

import com.forage.Models.HeureDeTravailModel;
import com.forage.Models.DemandeStatusModel;
import com.forage.Models.DetaileDemandeParam;
import com.forage.Models.ParametreModel;
import com.forage.Repository.HeureDeTravailRepository;
import com.forage.Repository.DemandeStatusRepository;
import com.forage.Repository.ParametreRepository;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.time.Duration;

@Service
public class ParametreService {
    private final HeureDeTravailRepository heureDeTravailRepository;
    private final DemandeStatusRepository demandeStatusRepository;
    private final ParametreRepository parametreRepository;

    public ParametreService(HeureDeTravailRepository heureDeTravailRepository, 
                            DemandeStatusRepository demandeStatusRepository, 
                            ParametreRepository parametreRepository) {
        this.heureDeTravailRepository = heureDeTravailRepository;
        this.demandeStatusRepository = demandeStatusRepository;
        this.parametreRepository = parametreRepository;
    }

    public List<List<DemandeStatusModel>> getAllDemandeStatus(List<DemandeStatusModel> demandeStatusModels) {
        List<List<DemandeStatusModel>> grandeListe = new ArrayList<>();
        if (demandeStatusModels == null || demandeStatusModels.isEmpty()) {
            return grandeListe;
        }

        int o = 0;
        while (o < demandeStatusModels.size()) {
            List<DemandeStatusModel> petiteListe = new ArrayList<>();
            petiteListe.add(demandeStatusModels.get(o));
            
            int j = o;
            while (j < demandeStatusModels.size() - 1) {
                // CORRECTION : On compare l'élément 'j' avec 'j+1' pour valider la continuité de la suite croissante
                if (demandeStatusModels.get(j).getStatus().getId() < demandeStatusModels.get(j + 1).getStatus().getId()) {
                    petiteListe.add(demandeStatusModels.get(j + 1));
                    j++;
                } else {
                    break;
                }
            }
            o = j + 1;
            grandeListe.add(petiteListe);
        }

        return grandeListe; 
    }

    public List<DetaileDemandeParam> getAllAlerteByDemandeId(Integer demandeId) {
    List<ParametreModel> parametreModels = parametreRepository.findAll();
    List<DetaileDemandeParam> detaileDemandeParams = new ArrayList<>();
    
    // Récupération de l'historique à plat
    List<DemandeStatusModel> demandeStatusModels = demandeStatusRepository.findByDemandeIdOrderByDateActionAsc(demandeId);
    
    if (demandeStatusModels == null || demandeStatusModels.size() < 2) {
        return detaileDemandeParams;
    }

    // On teste directement sur la liste globale des statuts reçus
    for (ParametreModel parametre : parametreModels) {
        Integer s1Id = parametre.getStatus1().getId();
        Integer s2Id = parametre.getStatus2().getId();

        for (int i = 0; i < demandeStatusModels.size(); i++) {
            DemandeStatusModel actuel = demandeStatusModels.get(i);

            if (actuel.getStatus().getId().equals(s1Id)) {
                for (int j = i + 1; j < demandeStatusModels.size(); j++) {
                    DemandeStatusModel suivant = demandeStatusModels.get(j);

                    if (suivant.getStatus().getId().equals(s2Id)) {
                        // Ligne de debug pour voir dans ta console IDE ce qui est envoyé
                        System.out.println("Calcul entre " + actuel.getDateAction() + " et " + suivant.getDateAction());

                        LocalTime tempsEcoule = getDiffMinutes(actuel.getDateAction(), suivant.getDateAction());
                        
                        System.out.println("Résultat obtenu : " + tempsEcoule);

                        DetaileDemandeParam detail = new DetaileDemandeParam();
                        detail.setDemandeStatusModelStart(actuel);
                        detail.setDemandeStatusModelEnd(suivant);
                        detail.setTypeAlerteModel(parametre.getTypeAlerte());
                        detail.setDiffMinutes(tempsEcoule);

                        detaileDemandeParams.add(detail);
                        break;
                    }
                }
            }
        }
    }
    return detaileDemandeParams;
}

    public LocalTime getDiffMinutes(LocalDateTime start, LocalDateTime end) {
        HeureDeTravailModel parametre = heureDeTravailRepository.findAll().stream().findFirst().orElse(null);
        
        if (parametre == null || start.isAfter(end)) {
            return LocalTime.of(0, 0);
        }

        LocalTime heureDepartTravail = parametre.getDepart();
        LocalTime heureFinTravail = parametre.getFin();

        if (start.toLocalTime().isBefore(heureDepartTravail)) {
            start = start.with(heureDepartTravail); 
        } else if (start.toLocalTime().isAfter(heureFinTravail)) {
            start = start.with(heureFinTravail); 
        }

        if (end.toLocalTime().isBefore(heureDepartTravail)) {
            end = end.with(heureDepartTravail); 
        } else if (end.toLocalTime().isAfter(heureFinTravail)) {
            end = end.with(heureFinTravail); 
        }

        if (!start.isBefore(end)) {
            return LocalTime.of(0, 0);
        }

        long totalMinutes = 0;
        LocalDate dateCourante = start.toLocalDate();
        LocalDate dateFin = end.toLocalDate();

        while (!dateCourante.isAfter(dateFin)) {
            if (dateCourante.getDayOfWeek() != DayOfWeek.SATURDAY && dateCourante.getDayOfWeek() != DayOfWeek.SUNDAY) {
                
                LocalDateTime debutTravailJour = dateCourante.atTime(heureDepartTravail);
                LocalDateTime finTravailJour = dateCourante.atTime(heureFinTravail);

                LocalDateTime effectifStart = start.isAfter(debutTravailJour) ? start : debutTravailJour;
                LocalDateTime effectifEnd = end.isBefore(finTravailJour) ? end : finTravailJour;

                if (effectifStart.isBefore(effectifEnd)) {
                    totalMinutes += Duration.between(effectifStart, effectifEnd).toMinutes();
                }
            }
            dateCourante = dateCourante.plusDays(1);
        }

        long heures = totalMinutes / 60;
        long minutes = totalMinutes % 60;

        return LocalTime.of((int) heures, (int) minutes);
    }
}