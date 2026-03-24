package models;

import java.util.Date;

public abstract class Funcionario extends Pessoa{
    private String setor;
    private Double salario;
    private Boolean acessos;

    public Funcionario(String nome, String cpf, Date dataNascimento, String celular, double salario) {
        super(nome, cpf, dataNascimento, celular);
        this.setor = setor;
        this.salario = salario;
        this.acessos = false;
    }

    public void setAcessos(){
        this.acessos = !acessos;
    }
}
