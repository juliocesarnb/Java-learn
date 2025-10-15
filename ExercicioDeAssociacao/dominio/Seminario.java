package academy.devdojo.maratonajava.javacore.ExercicioDeAssociacao.dominio;

import java.util.ArrayList;

public class Seminario {
    private String titulo;
    private Local local;
    private Professor professor;
    private ArrayList<Aluno> alunos = new ArrayList<>();


    //INICIALIZANDO A LISTA DE ALUNOS.
    // Não é necessário a verificação se a lista de alunos (this.alunos == null)
    // antes de adicionar o aluno,
    // já que você já inicializa a lista ao criar o objeto:


    // CONSTRUTOR
    public Seminario(String titulo, Local local) {
        this.titulo = titulo;
        this.local = local;
    }

    // METODO ADICIONAR PROFESSOR
    public void adicionarProfessor(Professor professor) {
        if (this.professor != null) {
            System.out.println(this.professor.getNome() + " já está associado ao seminário " + this.titulo);
        } else {
            this.professor = professor;
            professor.addSeminario(this); // Adiciona o professor à lista do seminário
        }
    }


    // METODO IMPRIME
    public void imprime(){
        System.out.println("Título: " + this.titulo);

        if (this.professor == null){
            System.out.println("Ainda não existe professor inscrito nesse seminário");
        } else {
            System.out.println("Professor inscrito: " + this.professor.getNome());
            System.out.println("Especialista em: " + this.professor.getEspecialidade());
        }
        if (!this.alunos.isEmpty()) {
            System.out.println("Alunos inscritos:");
            for (Aluno aluno : alunos) {
                System.out.println(aluno.getNome());
            }
        } else {
            System.out.println("Nenhum aluno inscrito.");
        }
    }



    // METODO ADICIONAR ALUNO
    public void adicionarAluno(Aluno aluno) {
        this.alunos.add(aluno); // Adiciona o aluno à lista
    }

    // METODO REMOVER ALUNO
    public void removerAluno(Aluno aluno) {
        this.alunos.remove(aluno); // Remove o aluno da lista
    }

    // GET AND SET DO TITULO DO SEMINARIO
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    // GET and SET DO LOCAL
    public Local getLocal() {
        return local;
    }

    public void setLocal(Local local) {
        this.local = local;
    }
}
