import java.util.Scanner;

public class Exercicio20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();     
        int k = n / 2;                
        int quadrados = (k + 1) * (k + 1);

        System.out.println(quadrados);

        sc.close();
    }
}
