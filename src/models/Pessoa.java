package models;

import java.util.Date;

public class Pessoa {
    private String nome;
    private String cpf;
    private Date dataNascimento;
    private String celular;

    public Pessoa(String nome, String cpf, String funcao, Date dataNascimento, String celular){
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.celular = celular;
    }

    public String getNome(){
        return this.nome;
    }
}