package br.com.enzo.app.modelos.audio;

public class Audio {
    protected int duracaoEmSegundos;
    protected String nome;
    protected String autor;
    protected int curtidas;
    protected double avaliacao;


    public int getDuracaoEmSegundos() {
        return duracaoEmSegundos;
    }

    public void setDuracaoEmSegundos(int duracaoEmSegundos) {
        this.duracaoEmSegundos = duracaoEmSegundos;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getCurtidas() {
        return curtidas;
    }

    public void setCurtidas(int curtidas) {
        this.curtidas = curtidas;
    }

    public double getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(double avaliacao) {
        this.avaliacao = avaliacao;
    }

    public void reproduzir(){
        System.out.printf("%s está sendo reproduzido agora", nome);
    }

    public void curtir(){
        System.out.printf("%s foi curtida", nome);
        curtidas++;
    }

    @Override
    public String toString() {
        return "Música:" + this.nome + " (Número de curtidas:" + this.curtidas + ")"  ;
    }
}
