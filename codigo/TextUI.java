import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

public class TextUI {

    private Controller controller;

    private final Scanner scanner;

    private int user_id = 0;

    public TextUI() {
        scanner = new Scanner(System.in);

    }

    //Metodo que executa o menu principal
    public Controller run(Controller controller) {
        this.controller = controller;
        Menu menu = new Menu(new String[]{
                "Registar Usuário",
                "Login Usuário",
                "Criar novo album",
                "Adicionar nova música num album",
                "Verificar Estatísticas",
        });
        menu.setPreCondition(2, () -> !controller.getUsersList().isEmpty());
        menu.setPreCondition(4, () -> !controller.getAlbuns().isEmpty());
        menu.setPreCondition(5, () -> !controller.getMusic().isEmpty() && !controller.getUsersList().isEmpty());

        menu.setHandler(1, this::createUser);
        menu.setHandler(2, this::userLogin);
        menu.setHandler(3, this::createAlbum);
        menu.setHandler(4,this::addMusicAlbum);
        menu.setHandler(5,this::checkStats);

        menu.run();
        scanner.close();
        return controller;
    }

    private void checkStats() {
        Menu menuStats = new Menu(new String[]{
                "Musica mais reproduzida",
                "Artista mais reproduzido",
                "Utilizador que mais reproduziu músicas",
                "Utilizador com mais pontos",
                "Género mais reproduzido",
                "Número de Playlist Públicas",
                "Utilizador com mais Playlists",

        });

        menuStats.setPreCondition(1, () -> !controller.getMusic().isEmpty());
        menuStats.setPreCondition(2, () -> !controller.getMusic().isEmpty());
        menuStats.setPreCondition(3, () -> !controller.getUsersList().stream().allMatch(user -> user.getReproducoesPorMusica().isEmpty()));
        menuStats.setPreCondition(4, () -> !controller.getUsersList().isEmpty());
        menuStats.setPreCondition(5, () -> !controller.getMusic().isEmpty());
        menuStats.setPreCondition(6, () -> !controller.getUsersList().isEmpty());
        menuStats.setPreCondition(7, () -> !controller.getUsersList().stream().allMatch(user -> user.getBiblioteca().isEmpty()));

        menuStats.setHandler(1,this::checkMostListenedMusic);
        menuStats.setHandler(2, this::checkMostListenArtist);
        menuStats.setHandler(3,this::checkUserMostReprodution);
        menuStats.setHandler(4,this::checkUserMostPointsUser);
        menuStats.setHandler(5,this::checkMostListenedGenre);
        menuStats.setHandler(6,this::checkNumberPublicPlaylist);
        menuStats.setHandler(7,this::checkUserMostPlaylists);
        menuStats.run();
    }

    private void checkUserMostPointsUser() {
        User u =  controller.mostPoints();
        System.out.println("O usuário que mais pontos: " + u.toString() + "\n");
    }

    private void checkUserMostPlaylists() {
        User u = controller.userMostPlaylist();
        System.out.println("Usuário com mais Playlists: " + u.toString() + "\n");
    }

    private void checkNumberPublicPlaylist() {
        int nr_playlist = controller.verificarNumeroPlaylistsPublicas();
        System.out.println("Número de Playlists Públicas: " + nr_playlist);
    }

    private void checkMostListenedMusic() {
        String music = controller.verificaMusicaMaisOuvida();
        System.out.println("Música mais ouvida: " + music);
    }

    private void checkMostListenedGenre() {
        String genre = controller.verificaGeneroMaisOuvido();
        System.out.println("O género mais ouvido : " + genre);
    }

    private void checkUserMostReprodution() {
        System.out.println("Verifica qual o usuário ouviu mais músicas:");
        System.out.println("1.Desde sempre");
        System.out.println("2.Num período de tempo");
        int escolha = scanner.nextInt();
        User u;
        if(escolha == 2)
        {
            System.out.println("Define o período de tempo inicial:");
            int inicio = scanner.nextInt();
            System.out.println("Define o período de tempo final:");
            int fim = scanner.nextInt();
            scanner.nextLine();

             u = controller.mostListeningUserPeriod(inicio,fim);
        }
        else
        {
            u = controller.mostListeningUser();
        }
        System.out.println("O usuário que mais ouviu música no período definido:" + u.toString());
    }

    private void checkMostListenArtist() {
        List<Music> musicas = controller.getMusic();
        Map<String,Integer> artistsL = new HashMap<>();
        for(Music musica : musicas)
        {
            String artist = musica.getInterpreter();
            if(artistsL.containsKey(artist))
            {
                int valor = artistsL.get(artist) + musica.getPlayed();
                artistsL.put(artist,valor);
            }
            else
            {
                artistsL.put(artist,musica.getPlayed());
            }
        }
        List<String> artistas = artistsL.keySet().stream().sorted().toList();
        System.out.println("Artista mais reproduzido: " + artistas.getFirst());
    }

    public void createUser() {
        //scanner.nextLine();
        System.out.println("Insere nome de utilizador: ");
        String name = scanner.nextLine();

        System.out.println("Insere email do utilizador: ");
        String email = scanner.nextLine();

        System.out.println("Insere morada do utilizador: ");
        String address = scanner.nextLine();

        System.out.println("Escreve o plano do Usuário:");
        System.out.print("1. Free\n2.PremiumBase\n3.PremiumTop\n");

        int escolha = scanner.nextInt();
        scanner.nextLine();
        User u = switch (escolha) {
            case 1 -> new User(name, email, address, new PlanoFree());
            case 2 -> new User(name, email, address, new PlanoPremiumBase());
            case 3 -> new User(name, email, address, new PlanoPremiumTop());
            default -> {
                System.out.println("Opção inválida. Criar usuário Free como padrão.");
                yield new User(name, email, address, new PlanoFree());
            }
        };

        System.out.println(u);
        controller.addUser(u);
        //user_id = u.getUserId();
    }
    public void addMusicAlbum()
    {
        System.out.println("Escreve o nome do Album:");
        String name_album = scanner.nextLine();

        System.out.println("Escreve o nome do artista:");
        String artist = scanner.nextLine();

        Pair<String, String> key = new Pair<>(name_album, artist);
        if (!controller.getAlbuns().containsKey(key)) {
            System.out.println("Esse album não existe, tens de o criar primeiro.");
            return;
        }

        System.out.println("Escreve o nome da produtora do Album");
        String label = scanner.nextLine();

        Album a = controller.getAlbum(name_album,artist);
        add_music(a.getArtist(),label,a.getGenre(),a);
    }

    public void userLogin() {
        System.out.println("Insere o Id do utilizador: ");
        boolean found = false;
        try{
        int id = scanner.nextInt();
        scanner.nextLine();


            if (controller.getUsersList().stream().anyMatch(user -> user.getUserId() == id)) {
                found = true;
                user_id = id;
            }
            else
            {
                System.out.println("Esse ID de Usuário não existe, tente novamente.");
            }
        } catch (InputMismatchException e) {
            System.out.println("ID inválido! Por favor, insira um número.");
            return;
        }
        if (!found) {
            return;
        }
        Menu menuUser = new Menu(new String[]{
                "Reproduzir musica",
                "Criar nova playlist",
                "Ver biblioteca",
                "Atualizar Plano",
                "Ver informações do utilizador",
                "Reproduzir Playlist",
                "Ver Playlist públicas"
        });
        menuUser.setPreCondition(1, () -> !controller.getMusic().isEmpty());
        menuUser.setPreCondition(2, () -> !controller.getUserById(user_id).getPlano().getNomePlano().equals("Free") && !controller.getMusic().isEmpty());
        menuUser.setPreCondition(3, () -> !controller.getUserById(user_id).getBiblioteca().isEmpty());
        menuUser.setPreCondition(6, () -> !controller.getUserById(user_id).getBiblioteca().isEmpty());
        menuUser.setPreCondition(7, () -> !controller.getUsersList().stream().allMatch(user -> user.getBiblioteca().stream().noneMatch(Playlist::isPublic)));

        menuUser.setHandler(1, this::playMasic);
        menuUser.setHandler(2, this::criaPlaylist);
        menuUser.setHandler(3, this::seeLibrary);
        menuUser.setHandler(4, this::updatePlano);
        menuUser.setHandler(5, this::checkUserInfo);
        menuUser.setHandler(6, this::playPlaylist);
        menuUser.setHandler(7,this::listPublicPlaylist);

        menuUser.run();
    }

    private void listPublicPlaylist() {
        List<Playlist> publicPlaylists = controller.listPublicPlaylist();
        System.out.println("Public Playlists:");
        System.out.println("Insere o dígito da playlist que pretende adicionar à sua biblioteca: ");
        for (int i = 0; i < publicPlaylists.size(); i++) {
            Playlist playlist = publicPlaylists.get(i);
            System.out.println((i + 1) + ". " + playlist.toString());
        }
        System.out.println("0. Voltar");

        System.out.print("\nEscolha o número da música: ");
        try {
            int escolha = scanner.nextInt();
            scanner.nextLine();
            if (escolha < 1 || escolha > publicPlaylists.size()) {
                return;
            }
            if (!controller.getUserById(user_id).getBiblioteca().contains(publicPlaylists.get(escolha - 1))) {
                controller.getUserById(user_id).addPlaylist(publicPlaylists.get(escolha - 1));
            }
        } catch (InputMismatchException e){
        System.out.println("Por favor, insira um dígito.");
        }
    }

    public void playMasic() {// nao esta a funcionar muito bem as musicas nao aparecem nao sei porque:(
        //NÃO ALTERAR NOME DA FUNÇÃO O TAVEIRA PRECISA DE UM CURSO DE INGLES
        List<Music> musicas = controller.getMusic();

        System.out.println("\n=== Músicas Disponíveis ===");
        for (int i = 0; i < musicas.size(); i++) {
            Music musica = musicas.get(i);
            System.out.println((i + 1) + ". " + musica.getName() + " - " + musica.getInterpreter());
        }
        System.out.println("0. Voltar");
        int flag = 1;
        while (flag != 0) {
            System.out.print("\nEscolha o número da música: ");
            try {
                int escolha = scanner.nextInt();
                scanner.nextLine();

                if (escolha < 1 || escolha > musicas.size()) {
                    flag = 0;
                }
                else {
                    Music musicaEscolhida = musicas.get(escolha - 1);

                    musicaEscolhida.play();

                    //Não respeita o encapsulamento mas fodasse e o q e
                    User currentUser = controller.getUserById(user_id);

                    // btw nao sei se isto; dos pontos ta a funcionar, NAO ESTA:((( afinal esta apenas nao esta para os premium top

                    currentUser.reproduzirMusica(musicaEscolhida);
                    currentUser.addToReproducoesMusica(musicaEscolhida);
                    currentUser.addReproducoesPorTempo(LocalDateTime.now(), 1);
                    System.out.println("\nNúmero de reproduções: " + musicaEscolhida.getPlayed());
                    System.out.println("Seus pontos: " + currentUser.getPontos());
                }
            } catch (InputMismatchException e) {
                System.out.println("Por favor, insira um número.");
            }
        }
    }

    public void createAlbum() {

        System.out.println("Escreve o nome do Album:");
        String name = scanner.nextLine();

        System.out.println("Escreve o nome do cantor do Album");
        String singer = scanner.nextLine();

        Pair<String, String> key = new Pair<>(name, singer);
        if (controller.getAlbuns().containsKey(key)) {
            System.out.println("O Album já existe");
            System.out.println("Este é o album existente\n"
                    + controller.getAlbum(name, singer).toString());
            return;
        }

        System.out.println("Escreve o nome da produtora do Album");
        String label = scanner.nextLine();

        System.out.println("Escreve o género do Album");
        String genre = scanner.nextLine();
        String genero = genre.toLowerCase();

        System.out.println("Escreve o ano do Album");
        int ano = scanner.nextInt();

        int nr_musica;
        try {
            System.out.println("Escreve o numero de musicas do Album");
            nr_musica = scanner.nextInt();
            scanner.nextLine();
        }catch (InputMismatchException e)
        {
            System.out.println("Por favor,insira um número.");
            scanner.nextLine();
            return;
        }
        //List<Music> musicas = new ArrayList<Music>();

        Album a = new Album(name, singer, ano, genero, 0, null);
        controller.addAlbuns(a);
        int i = 0;
        while (i < nr_musica) {
            add_music(name, label, genero, a);
            i++;
        }
        //controller.addAlbuns(a);

    }

    public void add_music(String interprete, String prod, String genre, Album album) throws InputMismatchException {

        try {
            System.out.println("Escreve o nome da Musica:");
            String name = scanner.nextLine();

            if (controller.getMusic().stream().anyMatch(music -> music.getName().equals(name) && music.getInterpreter().equals(interprete))) {
                System.out.println("A música que tentaste inserir já existe.");
                return;
            }

            System.out.println("Escreve a letra da Musica (digite 'FIM' numa linha sozinha para terminar):");
            List<String> letra = new ArrayList<>();
            String line;
            while (!(line = scanner.nextLine()).equals("FIM")) {
                letra.add(line);
            }


            boolean isExplicit = CheckExplicit.verificaLetra(letra);

            System.out.println("A música é explicita? (True/False): " + isExplicit);
            System.out.println("Escreve as notas da Música (digite 'FIM' numa linha sozinha para terminar):");
            List<String> notas = new ArrayList<>();
            while (!(line = scanner.nextLine()).equals("FIM")) {
                notas.add(line);
            }

            System.out.println("Escreve a duração da Música em segundos");
            int seg = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Escreve o número de reproduções da Música");
            int played = scanner.nextInt();
            scanner.nextLine();

            Music m = new Music(name, interprete, prod, letra, notas, genre, seg, played, isExplicit);
            controller.addMusic(m);
            album.addMusic(m);
        }catch (InputMismatchException e)
        {
            scanner.nextLine();
            System.out.println("Erro a cria a música" );
        }

    }

    public void criaPlaylist() {
        Menu menuPlaylist = new Menu(new String[]{
                "Criar playlist com base num Album",
                "Criar playlist com base no género",
                "Criar playlist com base nos favoritos",
                "Criar playlist com musica explicita",
                "Criar playlist personalizada",
                "Criar playlist random",
                "Criar playlist com tempo máximo"
        });

        menuPlaylist.setPreCondition(1, () -> !controller.getAlbuns().isEmpty());
        menuPlaylist.setPreCondition(2, () -> !controller.getMusic().isEmpty());
        menuPlaylist.setPreCondition(3, () -> !controller.getUserById(user_id).getReproducoesPorMusica().isEmpty());
        menuPlaylist.setPreCondition(4,() -> controller.getMusic().stream().noneMatch(Music::getIsExplicit));
        menuPlaylist.setPreCondition(5, () -> !controller.getMusic().isEmpty());
        menuPlaylist.setPreCondition(6, () -> !controller.getMusic().isEmpty());
        menuPlaylist.setPreCondition(7, () -> !controller.getUserById(user_id).getBiblioteca().isEmpty());


        menuPlaylist.setHandler(1, this::createAlbumPlaylist);
        menuPlaylist.setHandler(2,this::CreatePlaylistGenre);
        menuPlaylist.setHandler(3, this::createPlaylistFavourite);
        menuPlaylist.setHandler(4, this::createExplicitPlaylist);
        menuPlaylist.setHandler(5, this::createUnhingedPlaylist);
        menuPlaylist.setHandler(6,this::createRandomPlaylist);
        menuPlaylist.setHandler(7,this::criaPlaylistMaxTime);

        menuPlaylist.run();
    }

    private void criaPlaylistMaxTime() {
        System.out.println("Insere o nome da Playlist: ");
        String name_playlist = scanner.nextLine();

        System.out.println("Insere o tamanho da Playlist em minutos: ");
        int size_playlist = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Definir Playlist: ");
        System.out.println("0.Pública: ");
        System.out.println("1. Privada: ");
        int apt = scanner.nextInt();
        boolean isPublic = apt == 0;

        User currentUser = controller.getUserById(user_id);
        Playlist playlist = CriaPlaylists.criaPlaylistTime(controller,currentUser,name_playlist,size_playlist,isPublic);
        currentUser.addPlaylist(playlist);
    }

    public void createAlbumPlaylist() {
        System.out.println("Escreve o nome do Album:");
        String name_album = scanner.nextLine();
        System.out.println("Escreve o nome do cantor do Album");
        String singer_album = scanner.nextLine();
        boolean isPublic;
        try{
            System.out.println("Definir Playlist: ");
            System.out.println("1.Pública: ");
            System.out.println("2. Privada: ");
            int apt = scanner.nextInt();
            isPublic = apt == 0;
            scanner.nextLine();
        }catch (InputMismatchException e)
        {
            System.out.println("A playlist foi defenida como privada");
            isPublic = false;
            scanner.nextLine();
        }

        User currentUser = controller.getUserById(user_id);
        controller.getAlbuns().values().forEach(album -> System.out.println(album.toString()));


        Album album = controller.getAlbum(name_album, singer_album);
        if (album == null) {
            System.out.println("Esse album não existe.");
            return;
        }
        Playlist playlist = CriaPlaylists.criaPlaylistAlbum(album,controller,isPublic);
        currentUser.addPlaylist(playlist);
    }

    public void CreatePlaylistGenre() {

        System.out.println("Insere o nome da Playlist: ");
        String name_playlist = scanner.nextLine();

        System.out.println("Insere o tipo da Playlist: ");
        String tipo_playlist = scanner.nextLine();
        tipo_playlist = tipo_playlist.toLowerCase();
        int apt;
        int size_playlist;

        try {
            System.out.println("Insere o tamanho da Playlist: ");
            size_playlist = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Definir Playlist: ");
            System.out.println("0.Pública: ");
            System.out.println("1. Privada: ");
            apt = scanner.nextInt();
            scanner.nextLine();
        }
        catch (InputMismatchException e)
        {
            System.out.println("Erro a criar a playlist" );
            scanner.nextLine();
            return;
        }
        boolean isPublic = apt == 0;

        User currentUser = controller.getUserById(user_id);

        Playlist playlist = CriaPlaylists.criaPlaylistGenero(tipo_playlist,controller,size_playlist
                            ,currentUser,isPublic,name_playlist);
        currentUser.addPlaylist(playlist);

    }

    public void createPlaylistFavourite() {

        System.out.println("Insere o nome da Playlist: ");
        String name_playlist = scanner.nextLine();


        int apt;
        int size_playlist;
        try {
            System.out.println("Insere o tamanho da Playlist: ");
            size_playlist = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Definir Playlist: ");
            System.out.println("0.Pública: ");
            System.out.println("1. Privada: ");
            apt = scanner.nextInt();
            scanner.nextLine();
        }
        catch (InputMismatchException e)
        {
            System.out.println("Erro a criar a playlist" );
            scanner.nextLine();
            return;
        }
        boolean isPublic = apt == 0;

        User currentUser = controller.getUserById(user_id);
        Playlist playlist = CriaPlaylists.createPlaylistFavoristos(currentUser,controller,
                             name_playlist,size_playlist,isPublic);
        currentUser.addPlaylist(playlist);
    }

    public void createExplicitPlaylist()
    {

        System.out.println("Insere o nome da Playlist: ");
        String name_playlist = scanner.nextLine();

        int apt;
        int size_playlist;
        try {
            System.out.println("Insere o tamanho da Playlist: ");
            size_playlist = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Definir Playlist: ");
            System.out.println("0.Pública: ");
            System.out.println("1. Privada: ");
            apt = scanner.nextInt();
            scanner.nextLine();
        }
        catch (InputMismatchException e)
        {
            System.out.println("Erro a criar a playlist" );
            scanner.nextLine();
            return;
        }
        boolean isPublic = apt == 0;

        User currentUser = controller.getUserById(user_id);
        Playlist playlist = CriaPlaylists.createPlaylistExplicit(currentUser,controller,
                name_playlist,size_playlist,isPublic);
        currentUser.addPlaylist(playlist);
    }

    public void createUnhingedPlaylist() {
        boolean playlistPersonalizada = true;
        scanner.nextLine();

        System.out.println("Nome do Playlist: ");
        String name_playlist = scanner.nextLine();

        System.out.println("Tipo da Playlist: ");
        String tipo_playlist = scanner.nextLine();

        int apt;
        try {
            System.out.println("Definir Playlist: ");
            System.out.println("0.Pública: ");
            System.out.println("1. Privada: ");
            apt = scanner.nextInt();
            scanner.nextLine();
        }
        catch (InputMismatchException e)
        {
            System.out.println("Erro a criar a playlist" );
            scanner.nextLine();
            return;
        }
        boolean isPublic = apt == 0;

        List<Music> musics = new ArrayList<>();
        int duracao = 0;
        User currentUser = controller.getUserById(user_id);

        Playlist playlist = new Playlist(name_playlist,
                musics, tipo_playlist, false, currentUser.getName(), duracao,
                isPublic);


        while (playlistPersonalizada) {
            try {
                System.out.println("\n=== Menu Criação Playlist ===");
                System.out.println("1. Adicionar musica");
                //System.out.println("2. Adicionar album");
                System.out.println("2. Exit");
                System.out.print("Escolha uma opção: ");
                int playlistwork = scanner.nextInt();
                scanner.nextLine();
                List<Music> musicas = controller.getMusic();
                switch (playlistwork) {
                    case 1:
                        System.out.println("\n=== Músicas Disponiveis ===");
                        for (int i = 0; i < musicas.size(); i++) {
                            Music musica = musicas.get(i);
                            System.out.println((i + 1) + ". " + musica.getName() + " - " + musica.getInterpreter());
                        }
                        System.out.print("\nEscolha o número da música: ");
                        int escolha = scanner.nextInt();
                        scanner.nextLine();
                        // se nao nao vai funcionar
                        Music musicaEscolhida = musicas.get(escolha - 1);

                        playlist.addMusic(musicaEscolhida);
                        playlist.updateDuration();
                        System.out.println(playlist);
                        break;

                    case 2:
                        playlistPersonalizada = false;
                        System.out.println("Nome da Playlist: " + playlist.getName());
                        System.out.println("Número de Músicas: " + playlist.getMusics().size());
                        System.out.println("Duração total da Playlist: " + playlist.getTotalDuration());

                        currentUser.addPlaylist(playlist);
                        System.out.println(playlist);
                        break;
                    default:
                        System.out.println("Digita 1 ou 2");
                        break;
                }
            } catch (InputMismatchException e) {
                    scanner.nextLine();
                    System.out.println("Erro a adicionar a música" );
                    return;
                }
        }
    }

    //Espaço para o resto das playlist fucking fucking
    public void createRandomPlaylist()
    {
        scanner.nextLine();
        System.out.println("Insere o nome da Playlist: ");
        String name_playlist = scanner.nextLine();


        System.out.println("Insere o tamanho da Playlist: ");
        int size_playlist = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Definir Playlist: ");
        System.out.println("0.Pública: ");
        System.out.println("1. Privada: ");
        int apt = scanner.nextInt();
        boolean isPublic = apt == 0;
        scanner.nextLine();

        User currentUser = controller.getUserById(user_id);
        Playlist playlist = CriaPlaylists.criaPlaylistRandom(currentUser,controller,name_playlist,size_playlist,isPublic);
        currentUser.addPlaylist(playlist);
    }

    public void seeLibrary() {
        System.out.println("\n=== Lista Playlist ===");
        int loggedInUserId = user_id;
        User currentUser = controller.getUserById(loggedInUserId);
        //System.out.println(currentUser.toString());
        controller.getAlbuns().values().forEach((album) ->
                System.out.println(album.getMusics().toString()));
        if (currentUser.getBiblioteca() == null || currentUser.getBiblioteca().isEmpty()) {
            System.out.println("Não tens Playlists criadas.");
        } else {
            currentUser.getBiblioteca().forEach((biblioteca) -> System.out.println(biblioteca.toString()));

        }
    }

    public void updatePlano() {
        Menu menuPlano = new Menu(new String[]{
                "Plano Free",
                "Plano PremiumBase",
                "Plano PremiumTop"
        });
        menuPlano.setPreCondition(1, () -> !controller.getUserById(user_id).getPlano().getNomePlano().equals("Free"));
        menuPlano.setPreCondition(2, () -> !controller.getUserById(user_id).getPlano().getNomePlano().equals("PremiumBase"));
        menuPlano.setPreCondition(3, () -> !controller.getUserById(user_id).getPlano().getNomePlano().equals("PremiumTop"));

        menuPlano.setHandler(1, () -> controller.getUserById(user_id).setPlano(new PlanoFree()));
        menuPlano.setHandler(2, () -> controller.getUserById(user_id).setPlano(new PlanoPremiumBase()));
        menuPlano.setHandler(3, () -> controller.getUserById(user_id).setPlano(new PlanoPremiumTop()));

        menuPlano.run();
    }

    public void checkUserInfo() {
        User currentUser = controller.getUserById(user_id);
        System.out.println(currentUser.toString());
    }

    public void playPlaylist() {
        //Função adpatada da Grande Função PlayMasic
        List<Playlist> playlists = controller.getUserById(user_id).getBiblioteca();

        System.out.println("\n=== Lista Playlist ===");
        for (int i = 0; i < playlists.size(); i++) {
            Playlist playlist = playlists.get(i);
            System.out.println((i + 1) + ". " + playlist.getName()
                    + " by " + playlist.getOwner());
        }
        int escolha;

        try {
            System.out.println("\nEscolha a Playlist a reproduzir: ");
            escolha = scanner.nextInt();
            scanner.nextLine();
        }catch (InputMismatchException e){
            System.out.println("Erro a escolher a playlist" );
            scanner.nextLine();
            return;
        }
        Playlist playlistEscolhida = playlists.get(escolha - 1);

        //playlistEscolhida.setCurrentIndex(0);
        Menu tipodeReproducao = new Menu(new String[]{
                "Random",
                "Sequencial"
        });

        boolean isPremium = !controller.getUserById(user_id).getPlano().getNomePlano().equals("Free");

        tipodeReproducao.setPreCondition(2, () -> isPremium);

        tipodeReproducao.setHandler(1, () -> playTypeRep(playlistEscolhida,true));
        tipodeReproducao.setHandler(2, () -> playTypeRep(playlistEscolhida,false));

        tipodeReproducao.run();
    }

    private void playTypeRep(Playlist playlistEscolhida, boolean b) {
        if (b) {
            playlistEscolhida.setRandomPlay(true);
        }
        int indice = 1;
        boolean reproduzir = true;
        while (reproduzir) {
            controller.getUserById(user_id).tocarPlayslist(playlistEscolhida, indice-1);
            indice++;
            boolean isPremium = !controller.getUserById(user_id).getPlano().getNomePlano().equals("Free");
            System.out.println("Próxima música em 3 segundos... (Digite '0' para parar)");
            if (isPremium) {
                //Apenas funciona para reproduções sequenciais
                System.out.println("Digita o índice da música que desejas reproduzir em 3 segundos:");
            }

            long startTime = System.currentTimeMillis();
            boolean hasInput = false;
            String inputValue = "";

            while ((System.currentTimeMillis() - startTime) < 3000) {
                try {
                    if (System.in.available() > 0) {
                        inputValue = scanner.nextLine().trim();
                        hasInput = true;
                        break;
                    }
                } catch (IOException e) {
                    break;
                }
            }
            if (hasInput && !inputValue.isEmpty()) {
                try {
                    int escolhaPlay = Integer.parseInt(inputValue);
                    if (escolhaPlay == 0) {
                        reproduzir = false;
                    }
                    indice = escolhaPlay;
                } catch (NumberFormatException e) {
                    System.out.println("Por favor, digite um número válido.");
                }
            }
            else if (b)
                {
                    indice = 0;
                }
        }
    }

   /* public void playRandom(Playlist playlistEscolhida) {
        playlistEscolhida.setRandomPlay(true);
        boolean reproduzir = true;
        boolean isPremium = !controller.getUserById(user_id).getPlano().getNomePlano().equals("Free");


        int escolhaPlay = 0;
        while (reproduzir) {
            controller.getUserById(user_id).tocarPlayslist(playlistEscolhida, escolhaPlay - 1);
            escolhaPlay = 0;

            System.out.println("Próxima música em 3 segundos... (Digite '0' para parar)");
            if (isPremium) {
                //Apenas funciona para reproduções sequenciais
                System.out.println("Digita o índice da música que desejas reproduzir em 3 segundos:");
            }

            long startTime = System.currentTimeMillis();
            boolean hasInput = false;
            String inputValue = "";

            while ((System.currentTimeMillis() - startTime) < 3000) {
                try {
                    if (System.in.available() > 0) {
                        inputValue = scanner.nextLine().trim();
                        hasInput = true;
                        break;
                    }
                } catch (IOException e) {
                    break;
                }
            }
            if (hasInput && !inputValue.isEmpty()) {
                try {
                    escolhaPlay = Integer.parseInt(inputValue);
                    if (escolhaPlay == 0) {
                        reproduzir = false;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Por favor, digite um número válido.");
                }
            }
        }
    }

    public void playSequencial(Playlist playlistEscolhida) {
        playlistEscolhida.setRandomPlay(false);
        boolean reproduzir = true;
        boolean isPremium = !controller.getUserById(user_id).getPlano().getNomePlano().equals("Free");


        int escolhaPlay = 0;
        while (reproduzir) {
            controller.getUserById(user_id).tocarPlayslist(playlistEscolhida, escolhaPlay - 1);
            escolhaPlay = 0;

            System.out.println("Próxima música em 3 segundos... (Digite '0' para parar)");
            if (isPremium) {
                //Apenas funciona para reproduções sequenciais
                System.out.println("Digita o índice da música que desejas reproduzir em 3 segundos:");
            }

            long startTime = System.currentTimeMillis();
            boolean hasInput = false;
            String inputValue = "";

            // DÁ 3 SEGUNDOS PARA DAR SKIP PARA A PRÓXIMA MUSICA OU PARAR DE OUVIR
            while ((System.currentTimeMillis() - startTime) < 3000) {
                try {
                    if (System.in.available() > 0) {
                        inputValue = scanner.nextLine().trim();
                        hasInput = true;
                        break;
                    }
                } catch (IOException e) {
                    break;
                }
            }

            if (hasInput && !inputValue.isEmpty()) {
                try {
                    escolhaPlay = Integer.parseInt(inputValue);
                    if (escolhaPlay == 0) {
                        reproduzir = false;
                    }
                    else if (!isPremium) {
                        escolhaPlay = 0;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Por favor, digite um número válido.");
                }
            }
        }
    }*/
}
