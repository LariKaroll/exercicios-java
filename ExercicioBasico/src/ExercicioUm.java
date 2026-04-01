import java.util.Scanner;

public class ExercicioUm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o seu salario base: ");
        double salary = sc.nextDouble();

        double salarioComImposto = salary * 0.07;
        double salarioComGratificacao = salary * 0.05;
        double salarioLiquido = salary - (salarioComImposto + salarioComGratificacao);
        System.out.println("Salario Bruto: R$" + salary);
        System.out.println("Imposto R$" + salarioComImposto);
        System.out.println("Gratificacao R$" + salarioComGratificacao);
        System.out.println("Salario liquido: R$" + salarioLiquido);
    }
}