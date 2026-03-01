public class PlanoPremiumBase implements PlanoSubs {

    @Override
    public String getNomePlano() {
        return "PremiumBase";
    }

    @Override
    public int calcularPontosReproducao(int pontosAtuais) {
        return 10;
    }

    @Override
    public boolean permiteCriarPlaylist() {
        return true;
    }

    @Override
    public boolean permiteRetrocederMusica() {
        return true;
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
