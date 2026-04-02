import model.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pessoa pessoa = new Pessoa();
        Funcionario funcionario = new Funcionario();
        Gerente ge = new Gerente();
        Vendedor ve = new Vendedor();
        Telefonista te = new Telefonista();

        System.out.println("------------------------------");
        System.out.println("Digite o seu nome: ");
        pessoa.setNome(sc.next());

        System.out.println("------------------------------");
        System.out.println("Digite o codigo do seu cargo: ");
        System.out.println("1 - Gerente\n2 - Telefonista\n3 - Vendedor");
        int codigoCargo = sc.nextInt();
        pessoa.setCodigo(codigoCargo);
        System.out.println("------------------------------");

        if(pessoa.getCodigo() == 1){
            System.out.println("Codigo: " + pessoa.getCodigo() +
                    "\nNome: " + pessoa.getNome() + "\nSalario: R$" + ge.getSalario(2000));
        }else if(pessoa.getCodigo() == 2){
            System.out.println("Codigo: " + pessoa.getCodigo() +
                    "\nNome: " + pessoa.getNome() + "\nSalario: R$" + ve.getSalario(2000));
        }else if(pessoa.getCodigo() == 3){
            System.out.println("Codigo: " + pessoa.getCodigo() +
                    "\nNome: " + pessoa.getNome() + "\nSalario: R$" + te.getSalario(2000));
        }else{
            System.out.println("Codigo Invalido!");
        }
    }
}