/*
 *   Copyright ©   2025. JetBrains
 *   All rights reserved
 */

package academy.devdojo.maratonajava.javacore.ExerciciosLogicaDeProgramacao.Exercicio7;
import java.util.Scanner;
import java.util.InputMismatchException;

//7 - Faça um algoritmo que leia dois valores booleanos (lógicos)
// e determine se ambos são VERDADEIRO ou FALSO
import java.util.Scanner;

public class Exercicio7 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean valor1 = false;
        boolean valor2 = false;

        System.out.println("--- Verificador de Valores Booleanos ---");
        System.out.println("Atenção: Digite 'true' ou 'false' para cada pergunta.");

        try {
            // Leitura do primeiro valor
            System.out.print("Digite o primeiro valor (true/false): ");
            valor1 = scanner.nextBoolean();

            // Leitura do segundo valor
            System.out.print("Digite o segundo valor (true/false): ");
            valor2 = scanner.nextBoolean();

        } catch (InputMismatchException e) {
            System.err.println("\nERRO: Entrada inválida. Por favor, digite apenas 'true' ou 'false'.");
            scanner.close();
            return; // Encerra o programa
        }

        scanner.close();

        // ----------------------------------------------------
        // LÓGICA DE VERIFICAÇÃO
        // ----------------------------------------------------

        // 1. Verifica se AMBOS são VERDADEIRO (true)
        if (valor1 && valor2) {
            System.out.println("\n--- Resultado ---");
            System.out.println("VERDADEIRO: Ambos os valores são 'true'.");
        }

        // 2. Verifica se AMBOS são FALSO (false)
        else if (!valor1 && !valor2) {
            // Alternativamente: (valor1 == false && valor2 == false)
            System.out.println("\n--- Resultado ---");
            System.out.println("FALSO: Ambos os valores são 'false'.");
        }

        // 3. Caso os valores sejam diferentes
        else {
            System.out.println("\n--- Resultado ---");
            System.out.println("DIFERENTE: Os valores são mistos (um é 'true' e o outro é 'false').");
        }
    }
}
