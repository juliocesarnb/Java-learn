package academy.devdojo.maratonajava.javacore.ExercicioDeAssociacao.dominio;

public class Aluno {
    private String nome;
    private int idade;
    private Seminario seminario;

    // CONSTRUTOR
    public Aluno(String nome, int idade) {  // Seminário não é passado no construtor inicialmente
        this.nome = nome;
        this.idade = idade;
    }

    // METODO PARA ASSOCIAR UM SEMINÁRIO (somente se o aluno ainda não estiver em outro)
    public void setSeminario(Seminario seminario) {
        if (this.seminario != null) {
            System.out.println(this.nome + " já está associado ao seminário " + this.seminario.getTitulo());
        } else {
            this.seminario = seminario;
            seminario.adicionarAluno(this); // Adiciona o aluno à lista do seminário
        }
    }



    // METODO PARA REMOVER UM ALUNO
    public void removeAluno(Seminario seminario){
        if (this.seminario != null && this.nome != null){
            seminario.removerAluno(this); // remove o aluno à lista do seminário
            this.seminario = null;
        }else System.out.println("o Aluno ainda estã na lista");
    }


    // METODO IMPRIME
    public void imprime(){
        if (this.seminario == null) {
            System.out.println("O aluno(a) "+ this.nome + " não está associado a nenhum seminário ou foi removido.");
        } else {
            System.out.println("Nome: " + this.nome);
            System.out.println("Idade: " + this.idade);

            System.out.println("Título do Seminário: " + seminario.getTitulo());
            if (seminario.getLocal() != null) {
                seminario.getLocal().imprime();  // Chama o metodo imprime() do Local
            } else {
                System.out.println("Nenhum local associado ao seminário.");
            }
        }
    }


    // GETTERS E SETTERS
    public Seminario getSeminario() {
        return seminario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}
