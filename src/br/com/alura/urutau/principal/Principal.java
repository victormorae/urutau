package br.com.alura.urutau.principal;
import br.com.alura.urutau.modelos.MinhasPreferidas;
import br.com.alura.urutau.modelos.Musicas;
import br.com.alura.urutau.modelos.Podcasts;

public class Principal {
    public static void main(String[] args) {
        Musicas minhaMusica = new Musicas();
        minhaMusica.setTitulo("The Little Things Give You Away");
        minhaMusica.setArtista("Linkin Park");
        minhaMusica.setAlbum("Minutes to Midnight");

        for (int i = 0; i < 1000; i++) {
            minhaMusica.reproduz();

        }

        for (int i = 0; i < 50; i++) {
            minhaMusica.curte();

        }

        Podcasts meuPodcast = new Podcasts();
        meuPodcast.setTitulo("Balela");
        meuPodcast.setHost("Calango e Zero");

        for (int i = 0; i < 5000; i++) {
            meuPodcast.reproduz();

        }

        for (int i = 0; i < 1000; i++) {
            meuPodcast.curte();

        }

        MinhasPreferidas preferidas = new MinhasPreferidas();
        preferidas.inclui(meuPodcast);
        preferidas.inclui(minhaMusica);

    }
}
