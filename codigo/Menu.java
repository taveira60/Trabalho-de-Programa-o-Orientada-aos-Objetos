import java.io.IOException;
import java.util.*;

public class Menu {

    public interface Handler
    {
        public void execute();
    }

    public interface PreCondition
    {
        public boolean validate();
    }

    private List<String> opcoes;
    private List<PreCondition> disponivel;
    private List<Handler> handlers;

    public Menu(String[] opcoes)
    {
        this.opcoes = Arrays.asList(opcoes);
        this.disponivel = new ArrayList<>();
        this.handlers = new ArrayList<>();
        this.opcoes.forEach(op ->{
                this.disponivel.add(() -> true);
                this.handlers.add(() ->
                {System.out.println("E QUÊ?");
                });
        });
    }

    public void run() {
        int op = 0;
        do {
            show();
            op = readOption();
            if (op > 0 && !this.disponivel.get(op - 1).validate()) {
                System.out.println("Essa opção não existe");
            } else if (op > 0) {
                this.handlers.get(op - 1).execute();
            }
        } while (op != 0);
    }

    public void setPreCondition(int i, PreCondition b) {
        this.disponivel.set(i-1,b);
    }

    public void setHandler(int i, Handler h) {
        this.handlers.set(i-1, h);
    }

    private void show() {
        System.out.println("\n *** SpotifUM *** ");
        for (int i=0; i<this.opcoes.size(); i++) {
            System.out.print(i+1);
            System.out.print(" - ");
            System.out.println(this.disponivel.get(i).validate()?this.opcoes.get(i):"---");
        }
        System.out.println("0 - Sair");
    }

    private int readOption() {
        int op;
        Scanner is = new Scanner(System.in);

        System.out.print("Opção: ");
        try {
            String line = is.nextLine();
            op = Integer.parseInt(line);

        }
        catch (NumberFormatException e) { // NÃ£o foi escrito um int
            op = -1;
        }
        if (op<0 || op>this.opcoes.size()) {
            System.out.println("Opção Inválida!!!");
            op = -1;
        }
        return op;
    }

    /*
    private static int loggedUserId = -1;
    private static final Scanner input = new Scanner(System.in);
    private static Controller controller ;
    private static int user_id = 0;

    public static void initMenu(Controller c) {
        controller = c;
    }


    public static void menu(String[] args) throws IOException {
        //int max_userid = controller.max_user_id();

        if(!controller.getUsers().isEmpty()) {
            controller.updateUserCounter();
        }
        boolean menuLogin = false;
        boolean running = true;
        while (running) {

            System.out.println("\n=== Menu Principal ===");
            System.out.println("1. Registar");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Escolha uma opção: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    add_user();
                    break;
                case 2:
                    if (checkUser()) {
                        menuLogin = true;
                    }
                    while (menuLogin) {
                        System.out.println("\n=== Menu User ===");
                        System.out.println("1. Reproduzir musica");
                        System.out.println("2. Criar novo album");
                        System.out.println("3. Criar nova playlist");
                        System.out.println("4. Ver biblioteca");
                        System.out.println("5. Atualizar plano de usuário");
                        System.out.println("6. Ver informações de usuário");
                        System.out.println("7. Logout");
                        System.out.print("Escolha uma opção: ");

                        int loginChoice = input.nextInt();
                        input.nextLine();

                        switch (loginChoice) {
                            case 1:
                                playMasic();
                                break;
                            case 2:
                                //add_music();
                                criarAlbum();
                                break;
                            case 3:
                                User currentUser = controller.getUserById(loggedUserId);
                                if(currentUser.getPlano().getNomePlano().equals("Free")){
                                    System.out.println("Users Free nao podem criar playlists.Atualize o seu plano para criar playlists.");
                                }else {
                                    addPlaylist();
                                }
                                break;
                            case 4:
                                listPlaylist();
                                controller.listAlbuns();
                                break;

                            case 5:
                                System.out.println("=== Escolha o novo plano ===");
                                System.out.println("1. Free");
                                System.out.println("2.PremiumBase");
                                System.out.println("3.PremiumTop");
                                int escolhaPlano = input.nextInt();
                                input.nextLine();
                                switch (escolhaPlano) {
                                    case 1:
                                        if (controller.getUsers().stream()
                                                .filter(user -> user.getUserId() == loggedUserId)
                                                .anyMatch(user -> user.getPlano().getNomePlano().equals("Free"))){
                                            System.out.println("Já possui plano Free.");
                                        }else {
                                            controller.getUsers().stream().filter(user -> user.getUserId() == loggedUserId).forEach(user -> user.setPlano(new PlanoFree()));
                                        }
                                        break;
                                    case 2:
                                        if(controller.getUsers().stream().filter(user -> user.getUserId() == loggedUserId).anyMatch(user -> user.getPlano().getNomePlano().equals("PremiumBase"))){
                                            System.out.println("Já possui plano PremiumBase.");
                                        }else {
                                            controller.getUsers().stream().filter(user -> user.getUserId() == loggedUserId).forEach(user -> user.setPlano(new PlanoPremiumBase()));
                                        }
                                        break;
                                    case 3:
                                        if(controller.getUsers().stream().filter(user -> user.getUserId() == loggedUserId).anyMatch(user -> user.getPlano().getNomePlano().equals("PremiumTop"))){
                                            System.out.println("Já possui plano PremiumTop.");
                                        }else{
                                            controller.getUsers().stream().filter(user -> user.getUserId() == loggedUserId).forEach(user -> user.setPlano(new PlanoPremiumTop()));
                                        }
                                        break;
                                }
                                break;
                            case 6:
                                info_user();
                                break;
                            case 7:
                                menuLogin = false;
                                break;
                            default:
                                break;
                        }
                    }
                    break;
                case 3:
                    running = false;
                    System.out.println("A falecer 🙁");
                    break;
                default:
                    break;
            }
        }
        input.close();
    }

    private static void add_user() {
        System.out.println("Escreve o nome do Usuário:");
        String name = input.nextLine();

        System.out.println("Escreve o email do Usuário");
        String email = input.nextLine();

        System.out.println("Escreve a morada do Usuário");
        String morada = input.nextLine();

        System.out.println("Escreve o plano do Usuário:");
        System.out.print("1. Free\n2.PremiumBase\n3.PremiumTop\n");

        int escolha = input.nextInt();
        input.nextLine();
        User u;

        switch (escolha) {
            case 1:
                u = new User(name, email, morada, new PlanoFree());
                break;
            case 2:
                u = new User(name, email, morada, new PlanoPremiumBase());
                break;
            case 3:
                u = new User(name, email, morada, new PlanoPremiumTop());
                break;
            default:
                System.out.println("Opção inválida. Criar usuário Free como padrão.");
                u = new User(name, email, morada, new PlanoFree());
                break;
        }
        System.out.println(u);
        controller.addUser(u);
        user_id = u.getUserId();
    }

    public static void criarAlbum()
    {
        System.out.println("Escreve o nome do Album:");
        String name = input.nextLine();

        System.out.println("Escreve o nome do cantor do Album");
        String singer = input.nextLine();

        Pair <String,String> key = new Pair<>(singer,name);
        if(controller.getAlbuns().containsKey(key))
        {
            System.out.println("O Album já existe");
            System.out.println("Este é o album existente\n"
                    + controller.getAlbum(singer,name).toString());
            return;
        }

        System.out.println("Escreve o nome da produtora do Album");
        String label = input.nextLine();

        System.out.println("Escreve o género do Album");
        String genre = input.nextLine();

        System.out.println("Escreve o ano do Album");
        int ano = input.nextInt();

        System.out.println("Escreve o numero de musicas do Album");
        int nr_musica = input.nextInt();
        input.nextLine();

        //List<Music> musicas = new ArrayList<Music>();

        Album a = new Album(name,singer,ano,genre,0,null);
        int i = 0;
        while (i < nr_musica)
        {
            add_music(name,label,genre,a);
            i++;
        }
        controller.addAlbuns(a);
    }


    public static void add_music(String interprete,String prod,String genre,Album album) {

        System.out.println("Escreve o nome da Musica:");
        String name = input.nextLine();

        /*System.out.println("Escreve o intérprete do Musica");
        String interprete = input.nextLine();

        System.out.println("Escreve o produtor do Musica");
        String prod = input.nextLine();

        System.out.println("Escreve a letra da Musica (digite 'FIM' numa linha sozinha para terminar):");
        List<String> letra = new ArrayList<String>();
        String line;
        while (!(line = input.nextLine()).equals("FIM")) {
            letra.add(line);
        }

        System.out.println("Escreve as notas da Música (digite 'FIM' numa linha sozinha para terminar):");
        List<String> notas = new ArrayList<String>();
        while (!(line = input.nextLine()).equals("FIM")) {
            notas.add(line);
        }

        System.out.println("Escreve a duração da Música em segundos");
        int seg = input.nextInt();
        input.nextLine();

        System.out.println("Escreve o número de reproduções da Música");
        int played = input.nextInt();
        input.nextLine();


        Music m = new Music(name, interprete, prod, letra, notas, genre, seg, played);
        controller.addMusic(m);
        album.addMusic(m);

    }

    private static void info_user() {
        controller.getUsers().stream()
                .filter(user -> user.getUserId() == loggedUserId)
                .forEach(System.out::println);
    }


    private static void addPlaylist() {
        boolean menuPlaylist = true;
        while (menuPlaylist) {
            System.out.println("\n=== Menu Playlist ===");
            System.out.println("1. Criar playlist com base num Album");
            System.out.println("2. Criar playlist com base no genero");
            System.out.println("3. Criar playlist dos favoritos");
            System.out.println("4. Criar playlist explicita");
            System.out.println("5. Criar playlist personalizada");
            System.out.println("6. Exit");
            System.out.print("Escolha uma opção: ");

            int playlistChoice = input.nextInt();
            input.nextLine();
            switch (playlistChoice) {
                case 1:
                    System.out.println("Escreve o nome do Album:");
                    String name_album = input.nextLine();
                    System.out.println("Escreve o nome do cantor do Album");
                    String singer_album = input.nextLine();
                    User currentUser = controller.getUserById(user_id);
                    controller.getAlbuns().values().forEach(album -> {System.out.println(album.toString());});;
                    Album album = controller.getAlbum(name_album,singer_album);
                    if(album == null)
                    {
                        System.out.println("TAS NA MERDA");
                        break;
                    }
                    Playlist playlist = CriaPlaylists.criaPlaylistAlbum(album);
                    currentUser.addPlaylist(playlist);
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    boolean playlistPersonalizada = true;

                    System.out.println("Nome do Playlist: ");
                    String name_playlist = input.nextLine();

                    System.out.println("Tipo da Playlist: ");
                    String tipo_playlist = input.nextLine();

                    System.out.println("Defenir Playlist: ");
                    System.out.println("0.Pública: ");
                    System.out.println("1. Privada: ");
                    int apt = input.nextInt();
                    boolean isPublic = false;
                    if (apt == 0) {
                        isPublic = true;
                    }

                    List<Music> musics = new ArrayList<>();
                    int duracao = 0;
                    currentUser = controller.getUserById(user_id);

                    playlist = new Playlist(name_playlist,
                                    musics, tipo_playlist, false, currentUser.getName(), 0, duracao,
                                    isPublic);

                    //User currentUser = controller.getUserById(user_id);
                    //currentUser.addPlaylist(playlist);

                    while (playlistPersonalizada) {
                        System.out.println("\n=== Menu Criação Playlist ===");
                        System.out.println("1. Adicionar musica");
                        //System.out.println("2. Adicionar album");
                        System.out.println("2. Exit");
                        System.out.print("Escolha uma opção: ");
                        int playlistwork = input.nextInt();
                        input.nextLine();
                        switch (playlistwork) {
                            case 1:
                                List<Music> musicas = controller.getMusic();
                                if (musicas.isEmpty()) {
                                    System.out.println("Não há músicas para reproduzir. ");
                                    return;
                                }
                                System.out.println("\n=== Músicas Disponiveis ===");
                                for (int i = 0; i < musicas.size(); i++) {
                                    Music musica = musicas.get(i);
                                    System.out.println((i + 1) + ". " + musica.getName() + " - " + musica.getInterpreter());
                                }
                                System.out.print("\nEscolha o número da música: ");
                                int escolha = input.nextInt();
                                input.nextLine();
                                // se nao nao vai funcionar
                                Music musicaEscolhida = musicas.get(escolha - 1);

                                playlist.addMusic(musicaEscolhida);
                                playlist.updateDuration();
                                System.out.println(playlist.toString());
                                break;
                            case 2:
                                playlistPersonalizada = false;
                                System.out.println("Playlist before adding: " + playlist.getName());
                                System.out.println("Number of songs: " + playlist.getMusics().size());
                                System.out.println("Total duration: " + playlist.getTotalDuration());


                                currentUser.addPlaylist(playlist);
                                System.out.println(playlist.toString());
                                listPlaylist();
                                break;
                            default:
                                break;
                        }
                    }
                    break;
                case 6:
                    menuPlaylist = false;
                    break;
            }
        }
    }


    private static boolean checkUser() {
        System.out.println("Introduza o ID do usuário:");
        String inputId = input.nextLine();
        boolean encontrado = false;

        try {
            int id = Integer.parseInt(inputId);
            for (User user : controller.getUsers()) {
                if (user.getUserId() == id) {
                    encontrado = true;
                    loggedUserId = id;
                    break;
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("ID inválido! Por favor, insira um número.");
            return false;
        }

        if (encontrado) {
            System.out.println("Login efetuado com sucesso!");
            return true;
        } else {
            System.out.println("ID incorreto, tente novamente ou crie usuário caso não esteja cadastrado!");
            return false;
        }
    }

    private static void playMasic() {// nao esta a funcionar muito bem as musicas nao aparecem nao sei porque:(
        //NÃO ALTERAR NOME DA FUNÇÃO O TAVEIRA PRECISA DE UM CURSO DE INGLES
        List<Music> musicas = controller.getMusic();
        if (musicas.isEmpty()) {
            System.out.println("Não há músicas para reproduzir. ");
            return;
        }
        System.out.println("\n=== Músicas Disponiveis ===");
        for (int i = 0; i < musicas.size(); i++) {
            Music musica = musicas.get(i);
            System.out.println((i + 1) + ". " + musica.getName() + " - " + musica.getInterpreter());
        }
        System.out.print("\nEscolha o número da música: ");
        int escolha = input.nextInt();
        input.nextLine();
        // se nao nao vai funcionar
        Music musicaEscolhida = musicas.get(escolha - 1);

        musicaEscolhida.play();

        //User currentUser = controller.getUsers().stream().filter(user -> user.getUserId() == user_id).findFirst().orElse(null);

        //Não respeita o encapsulamento mas fodasse e o q e
        User currentUser = controller.getUserById(user_id);
        if (currentUser != null)
        {
            System.out.println(currentUser.toString());
        }
        else
        {
            System.out.println("MERDA");
            return;
        }
        // btw nao sei se isto; dos pontos ta a funcionar, NAO ESTA:((( afinal esta apenas nao esta para os premium top

        currentUser.repoduzirMusica(musicaEscolhida);
        currentUser.addToReproducoesMusica(musicaEscolhida);
        //System.out.println(currentUser.getReproducoesPorMusica().keySet().toString());
        System.out.println("\nNúmero de reproduções: " + musicaEscolhida.getPlayed());
        System.out.println("Seus pontos: " + currentUser.getPontos());


    }

    public static void listPlaylist() {
        System.out.println("\n=== Lista Playlist ===");
        User currentUser = controller.getUserById(loggedUserId);
        //System.out.println(currentUser.toString());
        if (currentUser.getBiblioteca() == null || currentUser.getBiblioteca().isEmpty()) {
            System.out.println("Não tens Playlists criadas.");
        } else {
            currentUser.getBiblioteca().forEach((biblioteca) -> {
                System.out.println(biblioteca.toString());
            });

        }

    }*/


}
