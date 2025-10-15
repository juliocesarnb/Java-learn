/*
 *   Copyright ©   2025. JetBrains
 *   All rights reserved
 */

package academy.devdojo.maratonajava.javacore.academy.devdojo.maratonajava.javacore.ExerciciosDIO.Exercicios;
import java.util.Scanner;
public class Exercicio1 {
    //1 - Faça um algoritmo que leia os valores de A, B, C e em
    // seguida imprima na tela a soma entre A e B é mostre se a soma é menor que C.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o valor de A: ");
        double a = scanner.nextDouble();

        System.out.print("Digite o valor de B: ");
        double b = scanner.nextDouble();

        System.out.print("Digite o valor de C: ");
        double c = scanner.nextDouble();

        // 4. Cálculo da Soma
        double somaAB = a + b;

        // 5. Impressão da Soma
        System.out.println("\nA soma de A (" + a + ") e B (" + b + ") é: " + somaAB);

        if (somaAB < c) {
            System.out.println("A soma (" + somaAB + ") é MENOR que C (" + c + ").");
        } else {
            System.out.println("A soma (" + somaAB + ") NÃO é menor que C (" + c + ").");
        }


    }

}
