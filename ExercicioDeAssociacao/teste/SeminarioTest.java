package academy.devdojo.maratonajava.javacore.ExercicioDeAssociacao.teste;

import academy.devdojo.maratonajava.javacore.ExercicioDeAssociacao.dominio.Aluno;
import academy.devdojo.maratonajava.javacore.ExercicioDeAssociacao.dominio.Local;
import academy.devdojo.maratonajava.javacore.ExercicioDeAssociacao.dominio.Professor;
import academy.devdojo.maratonajava.javacore.ExercicioDeAssociacao.dominio.Seminario;

public class SeminarioTest {
    public static void main(String[] args) {
        Local local = new Local("Rua dos Programadores, 123");
        Professor professor = new Professor("João Vilney","Dados");
        Seminario seminario = new Seminario("Introdução à Programação", local);
        Seminario seminario2 = new Seminario("FBD", local);

        Aluno aluno = new Aluno("Julio", 25);
        Aluno aluno2 = new Aluno("Maria", 25);

        seminario.adicionarProfessor(professor);
        seminario2.adicionarProfessor(professor);

        System.out.println("==== Professor.imprime abaixo =====");
        professor.imprime();


        // Associa o aluno ao primeiro seminário
        aluno.setSeminario(seminario); // Funciona


//        aluno2.setSeminario(seminario); // Funciona
        aluno2.setSeminario(seminario2);
        aluno2.setSeminario(seminario2);

        // Tenta associar ao segundo seminário
        aluno.setSeminario(seminario2); // Não deve permitir, pois já está associado a outro

        System.out.println("----Aluno tentando se associar a outro seminario acima---");

        aluno.removeAluno(seminario);

//        System.out.println("--------professor.imprime abaixo---------");
//        professor.imprime();

        System.out.println("----Seminario.imprime abaixo---");
        seminario.imprime();
        System.out.println("----Seminario2.imprime abaixo---");
        seminario2.imprime();

        System.out.println("----Aluno.imprime abaixo---");
        aluno.imprime(); // Exibe as informações

        System.out.println("---Aluno2.imprime abaixo----");
        aluno2.imprime(); // Exibe as informações
    }
}
