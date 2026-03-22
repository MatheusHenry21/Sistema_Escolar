package models;

import java.util.Date;

public class Professor extends Funcionario{
    private String classe;
    private String materias;

    public Professor(String nome, String cpf, Date dataNascimento, String celular, String setor, Double salario, String classe, String materias){
        super(nome, cpf, dataNascimento, celular, setor, salario);
        this.classe = classe;
        this.materias = materias;
    }
}
