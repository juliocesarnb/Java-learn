/*
 *   Copyright ©   2025. JetBrains
 *   All rights reserved
 */

package academy.devdojo.maratonajava.javacore.ExerciciosLogicaDeProgramacao.Exercicio13;
import java.util.Scanner;
//13 - Faça algoritmo que leia o nome e a idade de uma pessoa
// e imprima na tela o nome da pessoa e se ela é maior ou menor de idade.
public class Exercicio13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        String nome = scanner.next();
        System.out.println("Digite sua idade: ");
        int idade = scanner.nextInt();

        if(idade <= 18){
            System.out.println(nome+" você é menor de idade");
        }else {
            System.out.println("você é maior de idade");
        }

    }
}
