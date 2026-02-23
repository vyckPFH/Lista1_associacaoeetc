package netfrix;

public class Serie { //existe independentemente
    private String nome;
    //só isso pq o engenheiro de software(exercicio) não especificou, entõu vou facilitar minha vida :D
    
    public Serie(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
