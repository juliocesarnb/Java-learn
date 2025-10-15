/*
 *   Copyright ©   2025. JetBrains
 *   All rights reserved
 */

package academy.devdojo.maratonajava.javacore.ExerciciosLogicaDeProgramacao.Exercicio14;
import java.util.Scanner;
//14 - Faça um algoritmo que receba um valor A e B,
// e troque o valor de A por B e o valor de B por A e imprima na tela os valores.
public class Exercicio14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite A: ");
        int A = scanner.nextInt();
        System.out.println("Digite B: ");
        int B = scanner.nextInt();
        int aux = 0;
        if(A != B){
            aux = A;
            A = B;
            B = aux;
            System.out.println("A= "+A);
            System.out.println("B= "+B);
        }else System.out.println("Imprima valores diferentes.");
    }
}
