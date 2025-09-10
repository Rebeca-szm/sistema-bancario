package com.senai.infoa.segundo_projeto.models;

public class Diretor extends Funcionario {
    private String areaResponsavel;
    private Double bonusPerformance;

    // Construtor default
    public Diretor() {
        super();
    }

    public Diretor(Long id, String nome, String cpf, String email, String telefone, 
        String matricula, Double salario, String cargo, 
        String areaResponsavel, Double bonusPerformance) {
        super(id, nome, cpf, email, telefone, matricula, salario, cargo);
        this.areaResponsavel = areaResponsavel;
        this.bonusPerformance = bonusPerformance;
    }

    // Get e Set
    public String getAreaResponsavel() {
        return areaResponsavel;
    }

    public void setAreaResponsavel(String areaResponsavel) {
        this.areaResponsavel = areaResponsavel;
    }

    public Double getBonusPerformance() {
        return bonusPerformance;
    }

    public void setBonusPerformance(Double bonusPerformance) {
        this.bonusPerformance = bonusPerformance;
    }
}

