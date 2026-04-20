package com.tp2.tp2_Spring.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Bloc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idBloc;

    private String nomBloc;
    private Long capaciteBloc;

    @ManyToOne
    @JoinColumn(name = "foyer_id")
    private Foyer foyer;

    @OneToMany(mappedBy = "bloc")
    private List<Chambre> chambres;

    public Long getIdBloc() {
    return idBloc;
}

public void setIdBloc(Long idBloc) {
    this.idBloc = idBloc;
}

public String getNomBloc() {
    return nomBloc;
}

public void setNomBloc(String nomBloc) {
    this.nomBloc = nomBloc;
}

public Long getCapaciteBloc() {
    return capaciteBloc;
}

public void setCapaciteBloc(Long capaciteBloc) {
    this.capaciteBloc = capaciteBloc;
}

public Foyer getFoyer() {
        return foyer;
    }

    public void setFoyer(Foyer foyer) {
        this.foyer = foyer;
    }
}