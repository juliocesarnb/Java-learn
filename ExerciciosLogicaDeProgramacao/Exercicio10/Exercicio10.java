/*
 *   Copyright ©   2025. JetBrains
 *   All rights reserved
 */

package academy.devdojo.maratonajava.javacore.ExerciciosLogicaDeProgramacao.Exercicio10;
import java.util.Scanner;
// 10 - Faça um algoritmo que leia três notas obtidas por um
// aluno, e imprima na tela a média das notas.
public class Exercicio10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a sua primeira nota: ");
        double nota1 = scanner.nextDouble();
        System.out.println("Digite a sua segunda nota: ");
        double nota2 = scanner.nextDouble();
        System.out.println("Digite a sua terceira nota: ");
        double nota3 = scanner.nextDouble();

        double soma = nota1+nota2+nota3;
        double media = soma/3;

        System.out.println("A sua média é: "+ media);
    }
}
