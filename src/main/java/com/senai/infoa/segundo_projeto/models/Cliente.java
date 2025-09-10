package com.senai.infoa.segundo_projeto.models;

public class Cliente extends Pessoa{
    
    private String numeroConta;
    private String tipoConta;
    private Double limiteCredito;

    // Construtor default
    public Cliente() {}

    // Construtor parametrizado
    public Cliente(Long id, String nome, String cpf, String email, String telefone, 
        String numeroConta, String tipoConta, Double limiteCredito) {
        super(id, nome, cpf, email, telefone);
        this.numeroConta = numeroConta;
        this.tipoConta = tipoConta;
        this.limiteCredito = limiteCredito;
    }

    // Getters e Setters
    public String getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }

    public String getTipoConta() {
        return tipoConta;
    }

    public void setTipoConta(String tipoConta) {
        this.tipoConta = tipoConta;
    }

    public Double getLimiteCredito() {
        return limiteCredito;
    }

    public void setLimiteCredito(Double limiteCredito) {
        this.limiteCredito = limiteCredito;
    }

}
