package model;

public class Telefonista extends Funcionario{

    public Telefonista(){

    }
    public Telefonista(String nome, int codigo) {
        super(nome, codigo);
    }

    @Override
    public double getSalario(double salario) {
        salario += salario * 0.1;
        return salario;
    }
}
