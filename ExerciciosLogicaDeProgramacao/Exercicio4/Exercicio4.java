/*
 *   Copyright ©   2025. JetBrains
 *   All rights reserved
 */

package academy.devdojo.maratonajava.javacore.ExerciciosLogicaDeProgramacao.Exercicio4;
//4 - Faça um algoritmo que receba um número inteiro e imprima
// na tela o seu antecessor e o seu sucessor.

import java.util.Scanner;
public class Exercicio4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("digite seu número: ");
        int A = scanner.nextInt();

        scanner.close();

        int sucessor = A+1;
        int antecessor = A-1;

        System.out.println("O número: "+A+" com Sucessor: "+sucessor+" e Antecessor: "+antecessor);


    }
}
