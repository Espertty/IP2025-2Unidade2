import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Lê o valor em segundos
        int tempoSegundos = sc.nextInt();

        // Calcula horas, minutos e segundos
        int horas = tempoSegundos / 3600;            // 1 hora = 3600 seg
        int resto = tempoSegundos % 3600;
        int minutos = resto / 60;                   // 1 minuto = 60 seg
        int segundos = resto % 60;

        // Exibe no formato pedido
        System.out.printf("%d:%d:%d%n", horas, minutos, segundos);

        sc.close();
    }
}
