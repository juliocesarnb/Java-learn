/*
 *   Copyright ©   2025. JetBrains
 *   All rights reserved
 */

package academy.devdojo.maratonajava.javacore.ExerciciosLogicaDeProgramacao.Exercicio5;
//5 - Faça um algoritmo que leia o valor do salário mínimo e o valor do salário de um
//    usuário, calcule quantos salários mínimos esse
//    usuário ganha e imprima na tela o resultado. (Base para o Salário mínimo R$ 1.293,20).

import java.util.Scanner;
public class Exercicio5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("digite seu salário: ");
        double salario = scanner.nextDouble();
        scanner.close();

        double salarioMinimo = 1.920;
        double quantidadeDeSalariosMinimos  = salario/salarioMinimo;

        System.out.println("\n--- Resultado ---");
        System.out.printf("O usuário ganha R$ %.2f.\n", salario);

        // Usamos printf com '%.2f' para formatar o resultado com duas casas decimais,
        // mas exibimos o valor completo da divisão para maior precisão:
        System.out.printf("Isso equivale a %.2f salários mínimos**.\n", quantidadeDeSalariosMinimos);

        // Exemplo de como imprimir com mais casas para precisão:
        System.out.println("\n(Valor exato: " + quantidadeDeSalariosMinimos + ")");

    }
}
