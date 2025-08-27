import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Lê os três valores
        double A = sc.nextDouble();
        double B = sc.nextDouble();
        double C = sc.nextDouble();

        // Constante de pi
        double pi = 3.14159;

        // a) Área do triângulo retângulo (A * C / 2)
        double triangulo = (A * C) / 2.0;

        // b) Área do círculo (π * C²)
        double circulo = pi * C * C;

        // c) Área do trapézio ((A + B) * C / 2)
        double trapezio = ((A + B) * C) / 2.0;

        // d) Área do quadrado (B²)
        double quadrado = B * B;

        // e) Área do retângulo (A * B)
        double retangulo = A * B;

        // Saída formatada com 3 casas decimais
        System.out.printf("TRIANGULO: %.3f%n", triangulo);
        System.out.printf("CIRCULO: %.3f%n", circulo);
        System.out.printf("TRAPEZIO: %.3f%n", trapezio);
        System.out.printf("QUADRADO: %.3f%n", quadrado);
        System.out.printf("RETANGULO: %.3f%n", retangulo);

        sc.close();
    }
}
