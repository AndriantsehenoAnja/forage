package com.forage.Models;

import jakarta.persistence.*;

@Entity
@Table(name = "commune")
public class CommuneModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @ManyToOne
    @JoinColumn(name = "district_id")
    private DistrictModel district;

    public CommuneModel() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public DistrictModel getDistrict() { return district; }
    public void setDistrict(DistrictModel district) { this.district = district; }
}
