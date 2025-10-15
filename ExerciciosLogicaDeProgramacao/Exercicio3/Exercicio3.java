/*
 *   Copyright ©   2025. JetBrains
 *   All rights reserved
 */

package academy.devdojo.maratonajava.javacore.ExerciciosLogicaDeProgramacao.Exercicio3;
import java.util.Scanner;
//3 - Faça um algoritmo que leia dois valores inteiros
// A e B, se os valores de A e B forem iguais, deverá somar os dois valores,
//caso contrário devera multiplicar A por B. Ao final de qualquer um dos
// cálculos deve-se atribuir o resultado a uma variável C e
//imprimir seu valor na tela.

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int A = scanner.nextInt();
        int B = scanner.nextInt();

        scanner.close();
        int soma;
        int resultado;
        if(A == B){
            soma = A + B;
            resultado = soma;
        }else {
            resultado = A*B;
        }
        System.out.println("O resultado dos valores iguais é: "+ resultado );

    }
}
