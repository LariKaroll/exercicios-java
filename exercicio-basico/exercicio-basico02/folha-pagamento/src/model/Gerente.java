package model;

public class Gerente extends Funcionario{
    public Gerente(){

    }
    public Gerente(String nome, int codigo) {
        super(nome, codigo);
    }

    @Override
    public double getSalario(double salario) {
        salario += salario * 0.45;
        return salario;
    }
}
