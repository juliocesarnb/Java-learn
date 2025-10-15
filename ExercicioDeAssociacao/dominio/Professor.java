/*
 *   Copyright ©   2024. JetBrains
 *   All rights reserved
 */

package academy.devdojo.maratonajava.javacore.ExercicioDeAssociacao.dominio;

import java.util.ArrayList;

public class Professor {
    private String nome;
    private String especialidade;
    private ArrayList<Seminario> seminarios = new ArrayList<>();




    // CONSTRUTOR DO PROFESSOR
    public Professor(String nome, String especialidade) {
        this.nome = nome;
        this.especialidade = especialidade;
    }




//   METODO IMPRIME DO PROFESSOR
    public void imprime(){
            if (this.nome == null && this.especialidade == null){
                this.nome = nome;
                this.especialidade = especialidade;
                System.out.println(this.nome);
                System.out.println(this.especialidade);
                System.out.println("Seminarios inscritos:");
                for (Seminario seminario : seminarios){
                    System.out.println(seminario.getTitulo());
                }
            } else {
                System.out.println("Professor: "+ this.nome + " Especialista em: " + this.especialidade);

            }
    }
    // METODO ADICIONAR SEMINARIO
    public void addSeminario(Seminario seminario) {
        this.seminarios.add(seminario); // Adiciona o aluno à lista
    }

    // METODO REMOVER SEMINARIO
    public void removerSeminario(Seminario seminario) {
        this.seminarios.remove(seminario); // Remove o aluno da lista
    }

    // GET AND SET DO PROFESSOR
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    // GET AND SET DA ESPECIALIDADE
    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

}
