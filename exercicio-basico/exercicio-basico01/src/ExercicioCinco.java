import java.util.Scanner;

public class ExercicioCinco {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o primeiro número: ");
        double numeroUm = sc.nextDouble();
        System.out.println("Digite o segundo número: ");
        double numeroDois = sc.nextDouble();

        System.out.println("Escolha uma operacao: ");
        System.out.println("1 - Somar\n2 - Subtrair\n3 - Multiplicar\n4 - Dividir");
        int escolhaOperacao = sc.nextInt();
        double totalOperacao = 0;

        if(escolhaOperacao == 1){
            totalOperacao = numeroUm + numeroDois;
        } else if (escolhaOperacao == 2) {
            totalOperacao = numeroUm + numeroDois;
        } else if (escolhaOperacao == 3) {
            totalOperacao = numeroUm + numeroDois;
        } else if (escolhaOperacao == 4) {
            totalOperacao = numeroUm + numeroDois;
        } else{
            System.out.println("Operador invalido!");
        }

        System.out.println("Total: " +totalOperacao);
    }
}
