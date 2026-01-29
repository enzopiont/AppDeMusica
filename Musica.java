package br.com.enzo.app.modelos.audio;

import br.com.enzo.app.modelos.calculos.Classificavel;

public class Musica extends Audio implements Classificavel {
    private int anoDeLancamento;
    private String letra;

    public int getAnoDeLancamento() {
        return anoDeLancamento;
    }

    public void setAnoDeLancamento(int anoDeLancamento) {
        this.anoDeLancamento = anoDeLancamento;
    }

    public String getLetra() {
        return letra;
    }

    public void setLetra(String letra) {
        this.letra = letra;
    }

    @Override
    public double getAvaliacao() {
        return (double) curtidas / 2;
    }
}
