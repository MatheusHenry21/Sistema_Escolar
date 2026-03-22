package models;

import java.util.Date;

public abstract class Funcionario extends Pessoa{
    private String setor;
    private Double salario;

    public Funcionario(String nome, String cpf, Date dataNascimento, String celular, String setor, double salario) {
        super(nome, cpf, dataNascimento, celular);
        this.setor = setor;
        this.salario = salario;
    }
}
