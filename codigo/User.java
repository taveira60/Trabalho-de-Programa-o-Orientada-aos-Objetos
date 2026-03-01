import java.time.LocalDateTime;
import java.util.ArrayList;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.List;


public class User implements Serializable,Cloneable{
    private static int  user_counter = 0;

    private String name;
    private String email;
    private String address;
    private int user_id;
    private PlanoSubs plano;
    private int pontos;
    private final List<Playlist> biblioteca ;
    private final Map<Music,Integer> reproducoesPorMusica;
    private Map<LocalDateTime,Integer> reproducoesPorTempo;

    //extras

    public Map<LocalDateTime,Integer> getReproducoesPorTempo(){
        return this.reproducoesPorTempo;
    }

    public void addReproducoesPorTempo(LocalDateTime hora,int numReproducoes)
        {
            if(this.reproducoesPorTempo == null)
            {
                this.reproducoesPorTempo = new HashMap<>();
            }
            int valor = this.reproducoesPorTempo.getOrDefault(hora,0);
            this.reproducoesPorTempo.put(hora, valor + numReproducoes);
        }

    public void addToReproducoesMusica(Music m)
    {
        if (!reproducoesPorMusica.containsKey(m))
            this.reproducoesPorMusica.put(m,0);
        this.reproducoesPorMusica.put(m,this.reproducoesPorMusica.get(m)+1);
    }

    public Playlist getPlaylist(String name,String owner)
    {
        return this.biblioteca.stream().
                filter(playlist -> playlist.getName().equals(name)
                && playlist.getOwner().equals(owner)).findFirst().orElse(null);
    }


    public void tocarPlayslist(Playlist playlist,int next_music)
    {
        if(playlist.getMusics().isEmpty())
        {
            System.out.println("A Playlist não tem músicas!");
            return;
        }

        if(next_music >= playlist.getMusics().size())
        {
            next_music = 0;
        }
        boolean isFree = this.getPlano().getNomePlano().equals("Free");
        if(isFree|| playlist.isRandomPlay())
        {
            if(isFree || next_music == -1)
            {
                next_music = (int) (Math.random() * playlist.getMusics().size());
                System.out.println("AQUI PODE SER FUNCIONE");
            }
        }
            System.out.println(next_music);
            playlist.getCurrentMusic(next_music).play();
            reproduzirMusica(playlist.getCurrentMusic(next_music));
            addToReproducoesMusica(playlist.getCurrentMusic(next_music));
            addReproducoesPorTempo(LocalDateTime.now(),1);
            System.out.println("\nNúmero de Reproduções:"
                    + playlist.getCurrentMusic(next_music).getPlayed() + "\n");
            System.out.println("Seus pontos: " + this.getPontos());
            //playlist.nextMusic(next_music+1);
    }

    


    public void reproduzirMusica(Music m) {
        int reproducoes = reproducoesPorMusica.getOrDefault(m, 0);
        reproducoesPorMusica.put(m, reproducoes + 1);
        if (plano.getNomePlano().equals("Free"))
        {
            pontos += 5;
        }
        else pontos += plano.calcularPontosReproducao(pontos);
    }

    //basicos

    //para plano free
    public User(String name, String email, String address)
    {
        this.name = name;
        this.email = email;
        this.address = address;
        this.plano = new PlanoFree();
        this.pontos = 0;
        this.biblioteca = new ArrayList<>();
        this.reproducoesPorMusica = new HashMap<>();
        this.reproducoesPorTempo = new HashMap<>();
        //id++;
        this.user_id = user_counter;        
        user_counter++;
    }
    //para users premium
    public User(String name, String email, String address, PlanoSubs plano){
        this.name = name;
        this.email = email;
        this.address = address;
        this.plano = plano;
        this.pontos += plano.pontosBonusAdesao();
        this.biblioteca = new ArrayList<>();
        this.reproducoesPorMusica = new HashMap<>();
        this.reproducoesPorTempo = new HashMap<>();
        this.user_id = user_counter;
        user_counter++;
    }

    public boolean isPremium(){
        return !(this.plano.getNomePlano().equals("Free"));
    }



    public User(User u){
        this.name = u.getName();
        this.email = u.getEmail();
        this.address = u.getAddress();
        this.plano = u.getPlano();
        this.pontos = u.getPontos();
        this.user_id = u.getUserId();
        this.biblioteca = u.getBiblioteca();
        this.reproducoesPorMusica = u.getReproducoesPorMusica();
        this.reproducoesPorTempo = u.getReproducoesPorTempo();
    }

    public String getName() 
    {
        return this.name;
    }
    public String getEmail() 
    {
        return this.email;
    }
    public String getAddress()
    {
        return this.address;
    }
    public PlanoSubs getPlano()
    {
        return this.plano;
    }
    public int getPontos() 
    {
        return this.pontos;
    }

    public int getUserId()
    {
        return this.user_id;
    }

    public List<Playlist> getBiblioteca(){
        return new ArrayList<>(this.biblioteca);
    }

    public Map<Music,Integer> getReproducoesPorMusica(){
        Map<Music,Integer> copia = new HashMap<>();
        for(Music music: reproducoesPorMusica.keySet()){
            copia.put(music,reproducoesPorMusica.get(music));
        }
        return copia;
    }

    public void setName(String name) 
    {
        this.name = name;
    }
    public void setEmail(String email) 
    {
        this.email = email;
    }
    public void setMorada(String address)
    {
        this.address = address;
    }
    public void setPlano(PlanoSubs plano)
    {
        this.plano = plano;
        if(plano != null){
            this.pontos += plano.pontosBonusAdesao();
        }
    }
    public void setPontos(int pontos) 
    {
        this.pontos = pontos;
    }

    public void setUserId(int id)
    {
        this.user_id = id;
    }

    public String toString() 
    {
    return ("Nome: " + this.name + 
            "\nEmail: " + this.email + 
            "\nMorada: " + this.address +
            "\nPlano: " + this.plano.getNomePlano() + 
            "\nUser ID: " + this.user_id + 
            "\nPontos: " + this.pontos);
}

    public boolean equals(Object o) {
        if(o == this)
            return true;
        if(( o== null) || o.getClass() != this.getClass())
            return false;
        User m = (User) o;
        return(this.name.equals(m.name) && this.email.equals(m.email) && this.address.equals(m.address)
                && this.plano.equals(m.plano) && this.pontos==(m.pontos));

    }

    public User clone() {
        try {
            User user = (User) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
        return new User(this);
    }

    public void addPlaylist(Playlist playlist) {
        this.biblioteca.add(playlist);
    }

    public static void updateUserCounter(int newCounter)
    {
        user_counter = newCounter + 1;
    }
}

