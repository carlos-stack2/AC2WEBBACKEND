package com.clinica.clinica.model;

import jakarta.persistence.*;


//Exercício 2 
@Entity
@Table(name = "prontuarios")
public class Prontuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipoSanguineo;

    private String alergia;

    private String observacoes;

    // Exercício 7 - lado inverso do OneToOne (mappedBy aponta pro campo em Paciente)
    @OneToOne(mappedBy = "prontuario")
    private Paciente paciente;

    
    public Prontuario() {}

    public Prontuario(String tipoSanguineo, String alergia, String observacoes) {
        this.tipoSanguineo = tipoSanguineo;
        this.alergia = alergia;
        this.observacoes = observacoes;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTipoSanguineo() { return tipoSanguineo; }
    public void setTipoSanguineo(String tipoSanguineo) { this.tipoSanguineo = tipoSanguineo; }

    public String getAlergia() { return alergia; }
    public void setAlergia(String alergia) { this.alergia = alergia; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }
}
