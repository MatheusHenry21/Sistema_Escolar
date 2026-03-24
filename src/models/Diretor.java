package models;

import java.util.Date;

public class Diretor extends Funcionario{
    public Diretor(String nome, String cpf, Date dataNascimento, String celular, double salario){
        super(nome, cpf, dataNascimento, celular, salario);
        setAcessos();
    }
}
