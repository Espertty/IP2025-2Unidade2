import java.util.Scanner;

public class Exercicio19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        int B = sc.nextInt();
        int C = sc.nextInt();
        int D = sc.nextInt();

        
        if (C == D) {
            int A = B; 
            System.out.println("O valor de A é: " + A);
        } else {
            System.out.println("Valores inválidos: C deve ser igual a D.");
        }

        sc.close();
    }
}
