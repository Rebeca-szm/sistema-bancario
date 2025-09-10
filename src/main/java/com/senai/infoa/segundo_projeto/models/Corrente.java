package com.senai.infoa.segundo_projeto.models;

public class Corrente extends Conta{

    private double limiteChequeEspecial;

    public Corrente(){
        super();
    }

    public Corrente(String cpf, String numConta, String tipoConta,
        Double saldo, String nome, String agencia, String senha, 
        Double limiteChequeEspecial) {
        super(cpf, numConta, tipoConta, saldo, nome, agencia, senha);
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    public Double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    public void setLimiteChequeEspecial(Double limiteChequeEspecial) {
        this.limiteChequeEspecial = limiteChequeEspecial;
    }


}
