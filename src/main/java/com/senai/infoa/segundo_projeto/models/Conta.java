package com.senai.infoa.segundo_projeto.models;

public class Conta {

    //lista de atributos
    private int id;
    private String cpf;
    private String numConta;
    private String tipoConta;
    private Double saldo;
    private String nome;
    private String agencia;
    private String senha;

    /*construtor default */
    public Conta() {} 

    public Conta (String cpf, String numConta, String tipoConta,
        double saldo, String nome, String agencia, String senha) {
            this.cpf = cpf;
            this.numConta = numConta;
            this.tipoConta = tipoConta;
            this.saldo = saldo;
            this.nome = nome;
            this.agencia = agencia;
            this.senha = senha;

        }

    //get set
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    
    public String getnumConta() {
        return numConta;
    }

    public void setnumConta(String numConta) {
        this.numConta = numConta;
    }
    
    public String gettipoConta() {
        return tipoConta;
    }

    public void settipoConta(String tipo_conta) {
        this.tipoConta = tipo_conta;
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getSenha() {
        return senha;
    }

}