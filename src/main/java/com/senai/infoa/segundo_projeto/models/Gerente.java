package com.senai.infoa.segundo_projeto.models;

public class Gerente extends Funcionario{
    
    private String departamento;
    private Integer numeroSubordinados;

    public Gerente() {
        super();
    }

    public Gerente(Long id, String nome, String cpf, String email, String telefone, 
        String matricula, Double salario, String cargo, 
        String departamento, Integer numeroSubordinados) {
        super(id, nome, cpf, email, telefone, matricula, salario, cargo);
        this.departamento = departamento;
        this.numeroSubordinados = numeroSubordinados;
        }

    public String getDepartamento() {
        return departamento;
    }

    public Integer getNumeroSubordinados() {
        return numeroSubordinados;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public void setNumeroSubordinados(Integer numeroSubordinados) {
        this.numeroSubordinados = numeroSubordinados;
    }

}
