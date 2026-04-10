package com.clinica.clinica.model;

import jakarta.persistence.*;


//Exercício 5
@Entity
@Table(name = "receitas")
public class Receita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String medicamento;

    private String dosagem;

    private int duracaoDias;

    // Exercício 11 
    // A receita é o lado dono, pois ela guarda a chave estrangeira da consulta.
    @OneToOne
    @JoinColumn(name = "consulta_id", referencedColumnName = "id")
    private Consulta consulta;

    
    public Receita() {}

    public Receita(String medicamento, String dosagem, int duracaoDias) {
        this.medicamento = medicamento;
        this.dosagem = dosagem;
        this.duracaoDias = duracaoDias;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMedicamento() { return medicamento; }
    public void setMedicamento(String medicamento) { this.medicamento = medicamento; }

    public String getDosagem() { return dosagem; }
    public void setDosagem(String dosagem) { this.dosagem = dosagem; }

    public int getDuracaoDias() { return duracaoDias; }
    public void setDuracaoDias(int duracaoDias) { this.duracaoDias = duracaoDias; }

    public Consulta getConsulta() { return consulta; }
    public void setConsulta(Consulta consulta) { this.consulta = consulta; }
}