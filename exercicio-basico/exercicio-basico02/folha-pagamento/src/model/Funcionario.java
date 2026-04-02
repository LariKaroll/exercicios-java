package model;

public class Funcionario extends Pessoa{
    public Funcionario() {
    }

    public Funcionario(String nome, int codigo) {
        super(nome, codigo);
    }

    public double getSalario(double salario){
        salario = 2000;
        return salario;
    }

    public String imprimirFolhaPagmento(String mensagem){
        return mensagem;
    }
}
