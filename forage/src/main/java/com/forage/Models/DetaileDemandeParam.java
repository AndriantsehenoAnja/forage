package com.forage.Models;

import java.time.LocalTime;

public class DetaileDemandeParam {
    private DemandeStatusModel demandeStatusModelStart;
    private DemandeStatusModel demandeStatusModelEnd;
    private TypeAlerteModel typeAlerteModel;
    private LocalTime diffMinutes;
    
    public DetaileDemandeParam() {
    }
    public DemandeStatusModel getDemandeStatusModelStart() {
        return demandeStatusModelStart;
    }
    public void setDemandeStatusModelStart(DemandeStatusModel demandeStatusModelStart) {
        this.demandeStatusModelStart = demandeStatusModelStart;
    }
    public DemandeStatusModel getDemandeStatusModelEnd() {
        return demandeStatusModelEnd;
    }
    public void setDemandeStatusModelEnd(DemandeStatusModel demandeStatusModelEnd) {
        this.demandeStatusModelEnd = demandeStatusModelEnd;
    }
    public TypeAlerteModel getTypeAlerteModel() {
        return typeAlerteModel;
    }
    public void setTypeAlerteModel(TypeAlerteModel typeAlerteModel) {
        this.typeAlerteModel = typeAlerteModel;
    }
    public LocalTime getDiffMinutes() {
        return diffMinutes;
    }
    public void setDiffMinutes(LocalTime diffMinutes) {
        this.diffMinutes = diffMinutes;
    }
    
}
