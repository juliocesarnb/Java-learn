/*
 *   Copyright ©   2025. JetBrains
 *   All rights reserved
 */

package academy.devdojo.maratonajava.javacore.ExerciciosLogicaDeProgramacao.Exercicio6;
import java.util.Scanner;
public class Exercicio6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu valor: ");
        double valor = scanner.nextDouble();
        double ajuste = valor * 0.05;
        double valorReajustado = valor - ajuste;
        System.out.println("O valor de:" +valor+ " sofreu reajuste de: "+ajuste+" % e agora vale: "+ valorReajustado);
    }
}
