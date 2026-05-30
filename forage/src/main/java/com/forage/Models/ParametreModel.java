package com.forage.Models;

import jakarta.persistence.*;
import java.time.LocalTime;

@Entity
@Table(name = "parametre")
public class ParametreModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Relation vers le premier statut
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "status1")
    private StatusModel status1;

    // Relation vers le second statut
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "status2")
    private StatusModel status2;

    // LocalTime correspond parfaitement au type TIME de SQL
    @Column(name = "duree")
    private LocalTime duree;

    // Relation vers le type d'alerte
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "type_alerte_id")
    private TypeAlerteModel typeAlerte;

    public ParametreModel() {}

    // Getters et Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public StatusModel getStatus1() { return status1; }
    public void setStatus1(StatusModel status1) { this.status1 = status1; }

    public StatusModel getStatus2() { return status2; }
    public void setStatus2(StatusModel status2) { this.status2 = status2; }

    public LocalTime getDuree() { return duree; }
    public void setDuree(LocalTime duree) { this.duree = duree; }

    public TypeAlerteModel getTypeAlerte() { return typeAlerte; }
    public void setTypeAlerte(TypeAlerteModel typeAlerte) { this.typeAlerte = typeAlerte; }
}