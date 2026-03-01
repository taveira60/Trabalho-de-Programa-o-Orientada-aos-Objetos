public class PlanoPremiumTop implements PlanoSubs {

    @Override
    public String getNomePlano(){
        return "PremiumTop";
    }

    @Override
    public int calcularPontosReproducao(int pontosAtuais){
        return (int)Math.round(pontosAtuais*0.025);
    }

    @Override
    public boolean permiteCriarPlaylist(){
        return true;
    }

    @Override
    public boolean permiteRetrocederMusica(){
        return true;
    }

    @Override
    public boolean permitePlaylistPersonalizadas(){
        return true;
    }

    @Override
    public int pontosBonusAdesao(){
        return 100;
    }

}
