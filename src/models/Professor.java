package models;

import java.util.Date;

public class Professor extends Funcionario{
    private String classe;
    private String materias;

    public Professor(String nome, String cpf, Date dataNascimento, String celular, Double salario, String classe, String materias){
        super(nome, cpf, dataNascimento, celular, salario);
        this.classe = classe;
        this.materias = materias;
    }
}
