import java.io.Serializable;

public interface PlanoSubs extends Serializable {
    String getNomePlano();

    int calcularPontosReproducao(int pontosAtuais);

    boolean permiteCriarPlaylist();

    boolean permiteRetrocederMusica();

    boolean permitePlaylistPersonalizadas();

    int pontosBonusAdesao();
}
