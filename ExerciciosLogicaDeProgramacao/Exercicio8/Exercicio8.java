/*
 *   Copyright ©   2025. JetBrains
 *   All rights reserved
 */

package academy.devdojo.maratonajava.javacore.ExerciciosLogicaDeProgramacao.Exercicio8;
//8 - Faça um algoritmo que leia três
// valores inteiros diferentes e imprima na tela os valores
// em ordem decrescente.
import java.util.Scanner;
public class Exercicio8  {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu 1º valor: ");
        int valor1 = scanner.nextInt();
        System.out.println("Digite seu 2º valor: ");
        int valor2 = scanner.nextInt();
        System.out.println("Digite seu 3º valor: ");
        int valor3 = scanner.nextInt();
        scanner.close();



//        Se o valor1 for maior que o valor2 e valor3

        if (valor1 > valor2 && valor1 > valor3) {
            if (valor2 > valor3) {
                System.out.println(valor1 + ", " + valor2 + ", " + valor3); // Ex: 5, 3, 1
            } else {
                System.out.println(valor1 + ", " + valor3 + ", " + valor2); // Ex: 5, 1, 3
            }
        }
        else if (valor2 > valor1 && valor2 > valor3){
            if (valor1 > valor3) {
                System.out.println(valor2 + ", " + valor1 + ", " + valor3); // Ex: 5, 3, 1
            } else {
                System.out.println(valor2 + ", " + valor3 + ", " + valor1); // Ex: 5, 1, 3
            }
        }
        else {
            if(valor1 > valor2){
                System.out.println(valor3 + ", " + valor1 + ", " + valor2); // Ex: 5, 1, 3
            } else {
                System.out.println(valor3 + ", " + valor2 + ", " + valor1); // Ex: 5, 1, 3
            }
        }
    }
}
