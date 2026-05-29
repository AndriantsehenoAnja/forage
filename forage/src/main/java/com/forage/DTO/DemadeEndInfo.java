package com.forage.DTO;

import com.forage.Models.DemandeModel;
import com.forage.Models.DemandeStatusModel;
import com.forage.Models.DevisContenuModel;
import com.forage.Models.DevisModel;

public class DemadeEndInfo {
    DemandeModel demandeModel;
    DemandeStatusModel demandeStatusModel;
    DevisModel devisModel;
    DevisContenuModel devisContenuModel;
    public DemandeModel getDemandeModel() {
        return demandeModel;
    }
    public void setDemandeModel(DemandeModel demandeModel) {
        this.demandeModel = demandeModel;
    }
    public DemandeStatusModel getDemandeStatusModel() {
        return demandeStatusModel;
    }
    public void setDemandeStatusModel(DemandeStatusModel demandeStatusModel) {
        this.demandeStatusModel = demandeStatusModel;
    }
    public DevisModel getDevisModel() {
        return devisModel;
    }
    public void setDevisModel(DevisModel devisModel) {
        this.devisModel = devisModel;
    }
    public DevisContenuModel getDevisContenuModel() {
        return devisContenuModel;
    }
    public void setDevisContenuModel(DevisContenuModel devisContenuModel) {
        this.devisContenuModel = devisContenuModel;
    }
    public DemadeEndInfo() {}
    
}
