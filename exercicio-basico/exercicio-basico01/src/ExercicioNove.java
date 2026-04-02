import java.util.Scanner;

public class ExercicioNove {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        do {
            System.out.println("------------------");
            System.out.println("Digite um número: ");
            numero = sc.nextInt();
            if(numero > 0){
                System.out.println("Número positivo: " + numero);
            }else {
                System.out.println("Numero " + numero + " negativo.");
                break;
            }
        } while (true);
    }
}
