/*
 *   Copyright ©   2025. JetBrains
 *   All rights reserved
 */

package academy.devdojo.maratonajava.javacore.Hherança.dominio;

public class Pessoa {
    private String nome;
    private String Cpf;
    private Endereco endereco;


    public void imprime(){
        System.out.println(this.nome);
        System.out.println(this.Cpf);
        System.out.println(this.endereco.getRua() +" " +this.endereco.getCep());
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return Cpf;
    }

    public void setCpf(String Cpf) {
        this.Cpf = Cpf;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
}
