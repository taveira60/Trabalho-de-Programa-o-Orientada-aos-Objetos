import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class CriaPlaylists {
    public static Playlist criaPlaylistAlbum(Album album, Controller controller,boolean isPublic) {
        List<Music> musicasAtualizadas = new ArrayList<>();

        for (Music musicaAlbum : album.getMusics()) {
            for (Music musicaController : controller.getMusic()) {
                if (musicaAlbum.getName().equals(musicaController.getName()) &&
                        musicaAlbum.getInterpreter().equals(musicaController.getInterpreter())) {
                    musicasAtualizadas.add(musicaController);
                    break;
                }
            }
        }


        return new Playlist(album.getName(), album.getGenre(), album.getArtist(), musicasAtualizadas,isPublic);
    }

    public static Playlist criaPlaylistGenero(String genero, Controller controller,int tamanho,User user, boolean isPublic,String name) {
        List<Music> musicasAtualizadas = new ArrayList<>();
        //final AtomicInteger[] contador = {new AtomicInteger()};
        int contador = 0;

       List<Map.Entry<Music, Integer>> repUsuario = new ArrayList<>(user.getReproducoesPorMusica().entrySet());
       repUsuario.sort((e2,e1)->e1.getValue()-e2.getValue());

       for (Map.Entry<Music, Integer> e : repUsuario){
           if(contador >=tamanho) break;
           if(e.getKey().getGenre().equals(genero))
           {
               musicasAtualizadas.add(e.getKey());
               contador++;

           }
       };

       boolean continuaProcura = true;

       while(contador < tamanho && continuaProcura)
       {
           continuaProcura = false;
           for(Music music : controller.getMusic())
               if(music.getGenre().equals(genero) && !musicasAtualizadas.contains(music))
               {
                   musicasAtualizadas.add(music);
                   contador++;
                   continuaProcura = true;
                   break;
               }
       }

       return new Playlist(name,musicasAtualizadas,genero,true,
               user.getName(),musicasAtualizadas.stream().mapToInt(Music::getSeg).sum(),isPublic);

    }

    public static Playlist createPlaylistFavoristos(User user,Controller controller,String name, int tamanho,boolean isPublic)
    {
        List<Music> musicasAtualizadas = new ArrayList<>();
        int contador = 0;

        List<Map.Entry<Music, Integer>> repUsuario = new ArrayList<>(user.getReproducoesPorMusica().entrySet());
        repUsuario.sort((e2,e1)->e1.getValue()-e2.getValue());

        for(Map.Entry<Music,Integer> e:repUsuario)
        {
            if(contador>=tamanho) break;
            musicasAtualizadas.add(e.getKey());
            contador++;
        }

        return new Playlist(name,musicasAtualizadas,"Favoritos",true,user.getName(),musicasAtualizadas.stream().mapToInt(Music::getSeg).sum(),isPublic);

    }

    public static Playlist criaPlaylistRandom(User user,Controller controller,String name,int tamanho,boolean isPublic)
    {
        List<Music> musicasAtualizadas = new ArrayList<>();
        int contador = 0;

        if(controller.getMusic().size()<= tamanho)
        {
            musicasAtualizadas.addAll(controller.getMusic());
        }
        else
        {
            while(contador < tamanho)
            {
                int indice = (int) (Math.random() * controller.getMusic().size());
                if(!musicasAtualizadas.contains(controller.getMusic().get(indice)))
                {
                    musicasAtualizadas.add(controller.getMusic().get(indice));
                    contador++;
                }
            }
        }
        return new Playlist(name,musicasAtualizadas,"random",true,user.getName(),musicasAtualizadas.stream().mapToInt(Music::getSeg).sum(),isPublic);
    }

    public static Playlist createPlaylistExplicit(User user, Controller controller, String namePlaylist, int tamanho, boolean isPublic) {
        List<Music> musicasAtualizadas = new ArrayList<>();
        //final AtomicInteger[] contador = {new AtomicInteger()};
        int contador = 0;

        List<Map.Entry<Music, Integer>> repUsuario = new ArrayList<>(user.getReproducoesPorMusica().entrySet());
        repUsuario.sort((e2,e1)->e1.getValue()-e2.getValue());

        for (Map.Entry<Music, Integer> e : repUsuario){
            if(contador >=tamanho) break;
            if(e.getKey().getIsExplicit())
            {
                musicasAtualizadas.add(e.getKey());
                contador++;

            }
        };

        boolean continuaProcura = true;

        while(contador < tamanho && continuaProcura)
        {
            continuaProcura = false;
            for(Music music : controller.getMusic())
                if(music.getIsExplicit() && !musicasAtualizadas.contains(music))
                {
                    musicasAtualizadas.add(music);
                    contador++;
                    continuaProcura = true;
                    break;
                }
        }

        return new Playlist(namePlaylist,musicasAtualizadas,"explicit",true,
                user.getName(),musicasAtualizadas.stream().mapToInt(Music::getSeg).sum(),isPublic);
    }

    public static Playlist criaPlaylistTime(Controller controller, User user, String namePlaylist, int sizePlaylist, boolean isPublic) {
        List<Music> musicasAtualizadas = new ArrayList<>();

        List<Map.Entry<Music, Integer>> repUsuario = new ArrayList<>(user.getReproducoesPorMusica().entrySet());
        repUsuario.sort((e2,e1)->e1.getValue()-e2.getValue());
        int time = 0;

        for(Map.Entry<Music, Integer> e : repUsuario)
        {
            if(e.getKey().getSeg() + time <= sizePlaylist)
            {
                musicasAtualizadas.add(e.getKey());
                time += e.getKey().getSeg();
            }
        }
        return new Playlist(namePlaylist,musicasAtualizadas,"timed",true,
                user.getName(),time,isPublic);
    }
}
