package br.com.enzo.app.modelos.calculos;

public class Avaliar{

    public void avalia(Classificavel classificavel){
        if(classificavel.getAvaliacao() >= 8){
            System.out.println("Está entre uma das mais tocadas no momento");
        }
        else if (classificavel.getAvaliacao() >= 5) {
            System.out.println("Também estão escutando bastante");
        }
        else {
            System.out.println("Coloque na sua lista para escutar depois");
        }
    }

}
