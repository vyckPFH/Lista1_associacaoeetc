package netfrix;

import java.util.LinkedList;

public class Filme { // existe com ou sem um usuario
    private String nome;
    private String diretor;
    private LinkedList<String> elenco;

  

    public Filme(String nome, String diretor, LinkedList<String> elenco) {
        this.nome = nome;
        this.diretor = diretor;
        this.elenco = elenco;
    }

    public LinkedList<String> getElenco() {
        return elenco;
    }

    public void setElenco(LinkedList<String> elenco) {
        this.elenco = elenco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

}
