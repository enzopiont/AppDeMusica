package br.com.enzo.app.modelos;

import br.com.enzo.app.modelos.audio.Audio;
import br.com.enzo.app.modelos.audio.Musica;
import br.com.enzo.app.modelos.calculos.Avaliar;
import br.com.enzo.app.modelos.calculos.Fila;

import java.util.ArrayList;

public class Main {
    static void main() {

        Avaliar avalia = new Avaliar();
        Fila fila = new Fila();
        Musica m1 = new Musica();
        m1.setNome("No Piscar dos olhos");
        m1.setAutor("PumaPJL");
        m1.setAnoDeLancamento(2023);
        m1.setDuracaoEmSegundos(120);
        m1.setCurtidas(20);

        Audio a1 = new Audio();
        a1.setNome("Aleatorio");
        a1.setAutor("Aleatorios");
        a1.setDuracaoEmSegundos(200);
        ArrayList<Audio> musicasCurtidas = new ArrayList<>();

        avalia.avalia(m1);

        musicasCurtidas.add(m1);
        musicasCurtidas.add(a1);
        System.out.println(musicasCurtidas.toString());
        fila.adicionar(m1);
        fila.adicionar(a1);
        fila.inclui();


    }
}
