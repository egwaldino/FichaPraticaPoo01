package Ex02;

public class Edificio {
    private String nome;
    private String rua;
    private String cidade;
    private String corFachada;
    private int andares;
    private boolean garagem;


    public Edificio(String nome, String rua, String cidade, String corFachada, int andares, boolean garagem) {
        this.nome = nome;
        this.rua = rua;
        this.cidade = cidade;
        this.corFachada = corFachada;
        this.andares = andares;
        this.garagem = garagem;
    }

    public String getNome() {
        return nome;
    }

    public String getRua() {
        return rua;
    }

    public String getCidade() {
        return cidade;
    }

    public String getCorFachada() {
        return corFachada;
    }

    public int getAndares() {
        return andares;
    }

    public boolean isGaragem() {
        return garagem;
    }

    public void setCorFachada(String corFachada) {
        this.corFachada = corFachada;
    }
}
