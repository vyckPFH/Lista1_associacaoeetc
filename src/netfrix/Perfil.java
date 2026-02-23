package netfrix;

import java.util.LinkedList;

public class Perfil { // só existe se existir um usuario associado
    private String nome;
    private LinkedList<Filme> filmes;
    // private LinkedList<Serie> series;
    private Usuario usuario;

    public Perfil(Usuario usuario, String nome, LinkedList<Filme> filmes) {
        this.nome = nome;
        this.filmes = filmes;
        this.usuario = usuario;
    }

    public LinkedList<Filme> getFilmes() {
        return filmes;
    }

    public void setFilmes(LinkedList<Filme> filmes) {
        this.filmes = filmes;
    }

    // public LinkedList<Serie> getSeries() {
    // return series;
    // }

    // public void setSeries(LinkedList<Serie> series) {
    // this.series = series;
    // }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

}
