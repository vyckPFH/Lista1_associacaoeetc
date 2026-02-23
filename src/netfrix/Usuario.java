package netfrix;

import java.util.LinkedList;

public class Usuario {//exist.
    private String nome;
    private LinkedList<Perfil> perfis;



    public Usuario(String nome, LinkedList<Perfil> perfis) {
        this.nome = nome;
        this.perfis = perfis;
    }

    

    public LinkedList<Perfil> getPerfis() {
        return perfis;
    }

    public void setPerfis(LinkedList<Perfil> perfis) {
        this.perfis = perfis;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

}
