package br.com.alura.urutau.modelos;

public class MinhasPreferidas {

    public void inclui(Audio audio) {
        if (audio.getClassificacao() > 8 ) {
            System.out.println(audio.getTitulo() + " é um sucesso!! Preferido por todos.");

        } else {
            System.out.println(audio.getTitulo() + " é uma excelente opção pra daqui a pouco!");
        }

    }

}
