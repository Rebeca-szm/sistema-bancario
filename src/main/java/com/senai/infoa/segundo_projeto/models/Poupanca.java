package com.senai.infoa.segundo_projeto.models;

public class Poupanca extends Conta {

    private Double taxaRendimento;
    
    public Poupanca() {
        super();
    }

    public Poupanca(String cpf, String numConta, String tipoConta,
    Double saldo, String nome, String agencia, String senha, 
    Double taxaRendimento) {
    super(cpf, numConta, tipoConta, saldo, nome, agencia, senha);
    this.taxaRendimento = taxaRendimento;
    }

    public Double getTaxaRendimento() {
        return taxaRendimento;
    }

    public void setTaxaRendimento(Double taxaRendimento) {
        this.taxaRendimento = taxaRendimento;
    }

}
