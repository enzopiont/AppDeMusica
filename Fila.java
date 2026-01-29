package br.com.enzo.app.modelos.calculos;


import br.com.enzo.app.modelos.audio.Audio;

import java.util.ArrayList;
import java.util.Iterator;

public class Fila {
    private int tempoTotal = 0;
    ArrayList<Audio>filaDeMusicas =  new ArrayList<>();

    public void adicionar(Audio audio){
        filaDeMusicas.add(audio);
    }

    public void inclui(){
        Iterator<Audio> it = filaDeMusicas.iterator();
        while (it.hasNext()){
            Audio audio1 = it.next();
            this.tempoTotal += audio1.getDuracaoEmSegundos();
        }
        System.out.println("Duração em minutos:" + tempoTotal);
    }
}
