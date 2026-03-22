package models;

import java.util.Date;

public class Aluno extends Pessoa{
    private String classe;

    public Aluno(String nome, String cpf, Date dataNascimento, String celular, String classe){
        super(nome, cpf, dataNascimento, celular);
        this.classe = classe;

    }
}
