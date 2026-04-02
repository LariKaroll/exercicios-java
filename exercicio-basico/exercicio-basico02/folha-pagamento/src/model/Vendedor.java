package model;

public class Vendedor extends Funcionario{

    public Vendedor(){

    }
    public Vendedor(String nome, int codigo) {
        super(nome, codigo);
    }

    @Override
    public double getSalario(double salario) {
        salario += salario * 0.25;
        return salario;
    }
}
