/*
 *   Copyright ©   2024. JetBrains
 *   All rights reserved
 */

package academy.devdojo.maratonajava.javacore.ExercicioDeAssociacao.dominio;

public class Local {
    private String endereco;

    //    CONSTRUTOR DO ENDERECO
    public Local(String endereco) {
        this.endereco = endereco;
    }

    //  METODO IMPRIME
    public void imprime(){
        System.out.println(this.endereco);
    }

    // GET AND SET DO ENDERECO

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
}
