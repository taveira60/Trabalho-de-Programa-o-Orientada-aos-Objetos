import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.*;

public class Controller implements Serializable {

    private Map<Integer,User> users;

    private List<Music> musics;

    private Map<Pair<String,String>,Album> albuns ;

    public Controller()
    {
        users = new HashMap<>();
        musics = new ArrayList<>();
        albuns = new HashMap<>();
    }

    public Controller(HashMap<Integer,User> users,List<Music> musics)
    {
        this.users = new HashMap<>(users);
        this.musics = new ArrayList<>(musics);
        this.albuns=new HashMap<>();
    }

    public Controller(Controller c)
    {
        this.users = new HashMap<>(c.getUser());
        this.musics = new ArrayList<>(c.getMusic());
        this.albuns=new HashMap<>(c.albuns);
    }



    public Map<Integer,User> getUser()
    {
        return new HashMap<>(this.users);
    }

    public List<Music> getMusic()
    {
        return new ArrayList<>(this.musics);
    }

    public Map<Pair<String,String>,Album> getAlbuns()
    {
        return new HashMap<>(this.albuns);
    }

    public void setMusics(List<Music> musics)
    {
        this.musics = musics;
    }

    public  void setUsers(HashMap<Integer,User> users)
    {
        this.users = users;
    }

    public void setAlbuns(HashMap<Pair<String,String>,Album> albuns){
        this.albuns = albuns;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Controller that = (Controller) o;
        return Objects.equals(users, that.users) && Objects.equals(musics, that.musics) && Objects.equals(albuns, that.albuns);
    }

    @Override
    public int hashCode() {
        return Objects.hash(users, musics,albuns);
    }

    public User mostListeningUserPeriod(int start , int end)
    {
        LocalDateTime startDate = LocalDateTime.now().minusMinutes(end);
        LocalDateTime endDate = LocalDateTime.now().minusMinutes(start);

        int repM = 0;
        User userP = null;
        for(User user: this.getUsersList())
        {
            int rep = 0;
            for(LocalDateTime timestamp : user.getReproducoesPorTempo().keySet())
            {
                if(timestamp.isAfter(startDate) && timestamp.isBefore(endDate))
                {
                    rep+=user.getReproducoesPorTempo().get(timestamp);
                    if(rep>repM) userP = user;
                }
            }
        }
        return userP;
    }


    

    public void addUser(User user)
    {
        this.users.put(user.getUserId(), user.clone());
    }

    public void addMusic(Music music)
    {
        this.musics.add(music);
    }

    public List<User> getUsersList() {
        return new ArrayList<>(this.users.values());
    }


    public User getUserById(int userId)
    {
        return this.users.get(userId);
    }


    public int max_user_id()
    {
        return this.users.values().stream()
                .mapToInt(User::getUserId)
                .max()
                .orElse(0);
    }

    public void updateUserCounter() {
        int maxUserId = this.max_user_id();
        User.updateUserCounter(maxUserId);
    }

    public void addAlbuns(Album album)
    {
        this.albuns.put(new Pair<>(album.getName(),album.getArtist()),album);
    }

    public void addMusicToAlbuns(Album album,Music music)
    {
        album.addMusic(music.clone());
    }

    public void listAlbuns()
    {
        this.albuns.values().forEach(album -> System.out.println(album.toString()) );
    }

    public Music musicaMaisOuvida()
    {
        return this.getMusic().stream().max(Comparator.comparingInt(Music::getPlayed)).orElse(null);
    }

    public void addMusicToAlbum(String name,String artist,Music music)
    {
        Album album = this.getAlbum(name,artist);
        if(album == null)
        {
            System.out.println("O Album não existe oh nabo,...,");
            return;
        }
        album.addMusic(music);
        this.addMusicToAlbuns(album,music);
    }

    public Album getAlbum(String name, String artist) {
        if (artist == null || name == null) {
            throw new IllegalArgumentException("Artista e nome não podem ser nulos");
        }
        if(this.albuns.isEmpty())System.out.println("albuns vazio");
        Pair<String, String> key = new Pair<>(name, artist);

        return this.albuns.get(key);
    }

    public User mostListeningUser() {
        int rep = 0;
        User userP = null;
        for(User user: this.getUsersList())
        {
            int repUser = user.getReproducoesPorTempo().values().stream().mapToInt(Integer::intValue).sum();
            if(repUser>rep) userP = user;
        }
        return userP;
    }

    public String verificaGeneroMaisOuvido() {
        Map<String, Integer> generos = new HashMap<>();
        for(Music music: this.getMusic())
        {
            int valor = music.getPlayed();
            if(generos.containsKey(music.getGenre()))
            {
               valor += generos.get(music.getGenre());
            }
            generos.put(music.getGenre(),valor);
        }

        return generos.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    public String verificaMusicaMaisOuvida() {
        List<Music> musicas = this.getMusic();
        int maior = 0;
        String musicaMaisOuvida = null;
        for(Music musica:musicas)
        {
            if(musica.getPlayed() > maior)
            {
                maior = musica.getPlayed();
                musicaMaisOuvida = musica.getName();
            }

        }
        return musicaMaisOuvida;
    }

    public int verificarNumeroPlaylistsPublicas() {
        return (int) this.getUsersList().stream()
                .flatMap(user -> user.getBiblioteca().stream())
                .filter(Playlist::isPublic)
                .count();
    }

    public User userMostPlaylist() {
        return getUsersList().stream()
                .max(Comparator.comparingInt(user -> user.getBiblioteca().size()))
                .orElse(null);
    }

    public User mostPoints() {
        return getUsersList().stream()
                .max(Comparator.comparingInt(User::getPontos))
                .orElse(null);
    }

    public List<Playlist> listPublicPlaylist() {
        return getUsersList().stream()
                .flatMap(user -> user.getBiblioteca().stream())
                .filter(Playlist::isPublic)
                .toList();
    }


}
