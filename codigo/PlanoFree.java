public class PlanoFree implements PlanoSubs {
    @Override
    public String getNomePlano() {
        return "Free";
    }

    @Override
    public int calcularPontosReproducao(int pontosAtuais) {
        return 5;
    }

    @Override
    public boolean permiteCriarPlaylist() {
        return false;
    }

    @Override
    public boolean permiteRetrocederMusica() {
        return false;
    }

    @Override
    public boolean permitePlaylistPersonalizadas() {
        return false;
    }

    @Override
    public int pontosBonusAdesao() {
        return 0;
    }
}