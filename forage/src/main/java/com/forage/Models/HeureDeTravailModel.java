package com.forage.Models;

import jakarta.persistence.*;
import java.time.LocalTime;

@Entity
@Table(name = "heureDeTravail")
public class HeureDeTravailModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "depart", nullable = false)
    private LocalTime depart;

    @Column(name = "fin", nullable = false)
    private LocalTime fin;

    public HeureDeTravailModel() {}

    // Getters et Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public LocalTime getDepart() { return depart; }
    public void setDepart(LocalTime depart) { this.depart = depart; }

    public LocalTime getFin() { return fin; }
    public void setFin(LocalTime fin) { this.fin = fin; }
}