package com.forage.Models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "demandestatus")
public class DemandeStatusModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "demande_id")
    private DemandeModel demande;

    @ManyToOne
    @JoinColumn(name = "status_id")
    private StatusModel status;

    @Column(name = "date_action", nullable = false)
    private LocalDateTime dateAction = LocalDateTime.now();

    @Column(name = "observations")
    private String observations;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserModel user;

    public DemandeStatusModel() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public DemandeModel getDemande() {
        return demande;
    }

    public void setDemande(DemandeModel demande) {
        this.demande = demande;
    }

    public StatusModel getStatus() {
        return status;
    }

    public void setStatus(StatusModel status) {
        this.status = status;
    }

    public LocalDateTime getDateAction() {
        return dateAction;
    }

    public void setDateAction(LocalDateTime dateAction) {
        this.dateAction = dateAction;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }

    public UserModel getUser() {
        return user;
    }

    public void setUser(UserModel user) {
        this.user = user;
    }
}
