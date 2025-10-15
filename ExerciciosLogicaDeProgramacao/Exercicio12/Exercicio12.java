/*
 *   Copyright ©   2025. JetBrains
 *   All rights reserved
 */

package academy.devdojo.maratonajava.javacore.ExerciciosLogicaDeProgramacao.Exercicio12;
import java.util.Scanner;
// 12 - Faça um algoritmo que leia
// o valor de um produto e determine o valor que deve ser pago,
// conforme a escolha da forma de pagamento
//pelo comprador e imprima na tela o valor final do produto a ser pago.
// Utilize os códigos da tabela de condições de pagamento para efetuar o cálculo adequado.
//
//
//
//        Tabela de Código de Condições de Pagamento
//
//
//
// 1 - À Vista em Dinheiro ou Pix, recebe 15% de desconto
//
// 2 - À Vista no cartão de crédito, recebe 10% de desconto
//
// 3 - Parcelado no cartão em duas vezes, preço normal do produto sem juros
//
// 4 - Parcelado no cartão em três vezes ou mais, preço normal do produto mais juros de 10%
public class Exercicio12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o valor do produto: ");

        double valorDoProduto = scanner.nextDouble();

        double DinheiroOuPix = valorDoProduto - (0.15 * valorDoProduto);
        double aVistaCredito = valorDoProduto - (0.10 * valorDoProduto);
        double ParceladoMaisDe3Vezes = valorDoProduto + (0.10 * valorDoProduto);
        System.out.println("Escolha a sua opção de pagamento: /n"+
                "Opção 1 - Dinheiro ou pix /n"+
                "Opção 2 - Dinheiro ou pix /n"+
                "Opção 3 - Dinheiro ou pix");

        int opcao =  scanner.nextInt(); ;

        if(opcao == 1){
            System.out.println("Com o seu desconto no dinheiro ou pix fica: " + DinheiroOuPix);
        }
        else if(opcao == 2){
            System.out.println("Com o seu desconto a vista no credito fica: " + aVistaCredito);
        }
        else if(opcao == 3){
            System.out.println("Parcelado mais de 3 vezes fica: " + ParceladoMaisDe3Vezes);
        }

    }
}
