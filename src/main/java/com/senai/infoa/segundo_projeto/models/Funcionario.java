package com.senai.infoa.segundo_projeto.models;

public class Funcionario extends Pessoa {
    private String matricula;
    private Double salario;
    private String cargo;

    // Construtor default
    public Funcionario() {
        super();
    }

    // Construtor parametrizado
    public Funcionario(Long id, String nome, String cpf, String email, 
        String telefone, String matricula, Double salario, String cargo) {
        super(id, nome, cpf, email, telefone);
        this.matricula = matricula;
        this.salario = salario;
        this.cargo = cargo;
    }

    // Getters e Setters
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
}

