/*
 *   Copyright ©   2025. JetBrains
 *   All rights reserved
 */

package academy.devdojo.maratonajava.javacore.ExerciciosLogicaDeProgramacao.Exercicio2;

import java.util.Scanner;

public class Exercicio2 {

    // O CÓDIGO EXECUTÁVEL DEVE SEMPRE FICAR DENTRO DE UM MÉTODO, COMO O main.
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Verificador de Paridade e Sinal ---");
        System.out.print("Digite um número inteiro qualquer: ");

        // 2. Leitura da variável
        int Valor = scanner.nextInt();

        // 3. Fechar o Scanner
        scanner.close();

        String ValorReal;

        if(Valor % 2 == 0 && Valor >= 0){
            ValorReal = "par e positivo";
        }
        else if(Valor % 2 == 0 && Valor < 0) {
            ValorReal = "par e negativo";
        }
        else if(Valor % 2 == 1 && Valor > 0) {
            ValorReal = "impar e positivo";
        }
        else {
            ValorReal = "impar e negativo";
        }


        // 4. Imprimir o resultado final
        System.out.println("\n--- Resultado ---");
        System.out.println("O número " + Valor + " é " + ValorReal);
    }
}