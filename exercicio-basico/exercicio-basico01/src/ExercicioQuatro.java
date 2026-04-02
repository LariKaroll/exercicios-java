import java.util.Scanner;

public class ExercicioQuatro {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] numero = {1,2,3,4,5,6,7,8,9,10,11,12};
        String[] meses = {"Janeiro", "Fevereiro", "Marco", "Abril", "Maio", "Junho", "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};


        System.out.println("Digite o numero do mes que deseja: ");
        int numeroMes = sc.nextInt();

        if(numeroMes >= 1 && numeroMes <= 12){
            int numberToMes = numeroMes - 1;
            System.out.println("Número: "+ numero[numberToMes]+"\nMes: "+meses[numberToMes]);
        }else{
            System.out.println("Não existe mês com esse número.");
        }
    }
}
