/*
 *   Copyright ©   2025. JetBrains
 *   All rights reserved
 */

package academy.devdojo.maratonajava.javacore.ExerciciosLogicaDeProgramacao.Exercicio11;
import java.util.Scanner;
public class Exercicio11 {
    // 11 - Faça um algoritmo que leia quatro notas obtidas por um aluno,
    // calcule a média das nota obtidas, imprima na tela o nome do aluno e
    // se o aluno foi aprovado ou reprovado.
    // Para o aluno ser considerado aprovado sua média final deve ser maior ou igual a 7.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a sua primeira nota: ");
        double nota1 = scanner.nextDouble();

        System.out.println("Digite a sua segunda nota: ");
        double nota2 = scanner.nextDouble();

        System.out.println("Digite a sua terceira nota: ");
        double nota3 = scanner.nextDouble();

        System.out.println("Digite a sua quarta nota: ");
        double nota4 = scanner.nextDouble();

        System.out.println("Digite o seu nome: ");
        String nome = scanner.next();

        double soma = nota1+nota2+nota3+nota4;
        double media = soma/4;
        String aprovacao;
                if(media >= 7){
                    aprovacao = "aprovado";
                }
                else {
                    aprovacao = "reprovado";
                }

        System.out.println(nome+" a sua média é: "+ media+ " e você está " + aprovacao);
    }
}

