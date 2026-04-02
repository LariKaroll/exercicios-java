import java.util.Scanner;

public class ExercicioTres {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        float [] notas = new float[3];
        float [] pesos = new float[3];

        float somaNotasPonderadas = 0;
        float somaPesos = 0;

        for (int i = 0; i < notas.length; i++){
            System.out.println("Digite sua nota: " + (i+1));
            notas[i] = sc.nextFloat();

            System.out.println("Digite o peso: " + (i+1));
            pesos[i] = sc.nextFloat();

            somaNotasPonderadas += notas[i] * pesos[i];
            somaPesos += pesos[i];
        }

        float mediaPonderada = somaNotasPonderadas/somaPesos;

        if(mediaPonderada < 7){
            System.out.println("Você precisa estudar mais");
        }else if(mediaPonderada == 7){
            System.out.println("Você foi aprovado");
        }else if (mediaPonderada >= 7.1 && mediaPonderada < 7.99){
            System.out.println("Parabéns, suas notas ficaram acima da média");
        }else if(mediaPonderada >= 8 && mediaPonderada < 9){
            System.out.println("Parabéns,sua média ficou próxima da nota máxima");
        }else{
            System.out.println("Parabéns, você é um excelente aluno");
        }
    }
}
