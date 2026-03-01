import java.time.LocalDateTime;
import java.util.*;

/**
 * Script to populate the music application with 100 users and 200 albums
 */
public class DataGenerator {

    // Lists of sample data for generating realistic content
    private static final String[] FIRST_NAMES = {
            "John", "Emma", "Michael", "Olivia", "William", "Sophia", "James", "Ava", "Alexander", "Isabella",
            "Liam", "Charlotte", "Noah", "Amelia", "Benjamin", "Mia", "Elijah", "Harper", "Lucas", "Evelyn",
            "Mason", "Abigail", "Logan", "Emily", "Ethan", "Elizabeth", "Oliver", "Sofia", "Jacob", "Avery",
            "Daniel", "Ella", "Henry", "Scarlett", "Jackson", "Grace", "Sebastian", "Chloe", "Aiden", "Victoria",
            "Matthew", "Riley", "Samuel", "Aria", "David", "Lily", "Joseph", "Aubrey", "Carter", "Zoey"
    };

    private static final String[] LAST_NAMES = {
            "Smith", "Johnson", "Williams", "Jones", "Brown", "Davis", "Miller", "Wilson", "Moore", "Taylor",
            "Anderson", "Thomas", "Jackson", "White", "Harris", "Martin", "Thompson", "Garcia", "Martinez", "Robinson",
            "Clark", "Rodriguez", "Lewis", "Lee", "Walker", "Hall", "Allen", "Young", "Hernandez", "King",
            "Wright", "Lopez", "Hill", "Scott", "Green", "Adams", "Baker", "Gonzalez", "Nelson", "Carter",
            "Mitchell", "Perez", "Roberts", "Turner", "Phillips", "Campbell", "Parker", "Evans", "Edwards", "Collins"
    };

    private static final String[] CITIES = {
            "New York", "Los Angeles", "Chicago", "Houston", "Phoenix", "Philadelphia", "San Antonio", "San Diego",
            "Dallas", "San Jose", "Austin", "Jacksonville", "Fort Worth", "Columbus", "San Francisco", "Charlotte",
            "Indianapolis", "Seattle", "Denver", "Washington", "Boston", "El Paso", "Nashville", "Detroit", "Portland"
    };

    private static final String[] EMAIL_DOMAINS = {
            "gmail.com", "yahoo.com", "hotmail.com", "outlook.com", "aol.com", "icloud.com", "protonmail.com", "mail.com"
    };

    private static final String[] MUSIC_GENRES = {
            "rock", "pop", "hip hop", "jazz", "classical", "electronic", "country", "blues", "reggae", "metal",
            "folk", "r&b", "indie", "punk", "soul", "funk", "disco", "techno", "alternative", "ambient"
    };

    private static final String[] ALBUM_PREFIXES = {
            "The Best of", "Greatest Hits", "Live at", "The Sound of", "Songs from", "Journey to", "Evolution of",
            "Echoes of", "Lost in", "Return to", "Memories of", "Visions of", "Dreams of", "Rise of", "Fall of"
    };

    private static final String[] ALBUM_SUFFIXES = {
            "Experience", "Symphony", "Collection", "Anthology", "Sessions", "Chronicles", "Reflections",
            "Expressions", "Dimensions", "Revelations", "Journeys", "Stories", "Horizons", "Melodies", "Rhythms"
    };

    private static final String[] ARTIST_PREFIXES = {
            "The", "DJ", "MC", "Lil", "Young", "Big", "King", "Queen", "Sir", "Lady", "Dr.", "Professor", "Captain"
    };

    private static final String[] ARTIST_SUFFIXES = {
            "Band", "Orchestra", "Trio", "Quartet", "Ensemble", "Collective", "Brothers", "Sisters", "Project", "Experience"
    };

    private static final String[] RECORD_LABELS = {
            "Columbia Records", "Atlantic Records", "Capitol Records", "Universal Music", "Sony Music", "Warner Records",
            "Def Jam Recordings", "Interscope Records", "Epic Records", "RCA Records", "Virgin Records", "Island Records",
            "Motown Records", "Republic Records", "Geffen Records", "Elektra Records", "Parlophone Records", "Sub Pop",
            "Merge Records", "XL Recordings", "Matador Records", "Domino Recording Company", "4AD", "Rough Trade Records"
    };

    private static final String[] MUSIC_NAME_PREFIXES = {
            "Love", "Heart", "Dream", "Soul", "Mind", "Life", "Time", "Day", "Night", "Sky", "Ocean", "River",
            "Mountain", "Journey", "Path", "Road", "Memory", "Hope", "Faith", "Spirit", "Shadow", "Light", "Fire", "Water"
    };

    private static final String[] MUSIC_NAME_SUFFIXES = {
            "Song", "Dance", "Ballad", "Blues", "Rhapsody", "Symphony", "Sonata", "Jam", "Groove", "Beat",
            "Rhythm", "Melody", "Harmony", "Tune", "Echo", "Wave", "Pulse", "Flow", "Current", "Wind"
    };

    private static final String[] EXPLICIT_WORDS = {
            "damn", "hell", "ass", "crap", "fuck", "shit", "bitch", "bastard"
    };

    private static final Random random = new Random();

    /**
     * Generates a random full name by combining a random first and last name
     */
    private static String generateRandomName() {
        return FIRST_NAMES[random.nextInt(FIRST_NAMES.length)] + " " +
                LAST_NAMES[random.nextInt(LAST_NAMES.length)];
    }

    /**
     * Generates a random email based on a name
     */
    private static String generateRandomEmail(String name) {
        String cleanName = name.toLowerCase().replace(" ", ".");
        return cleanName + "@" + EMAIL_DOMAINS[random.nextInt(EMAIL_DOMAINS.length)];
    }

    /**
     * Generates a random address
     */
    private static String generateRandomAddress() {
        return (random.nextInt(1000) + 1) + " " +
                LAST_NAMES[random.nextInt(LAST_NAMES.length)] + " St, " +
                CITIES[random.nextInt(CITIES.length)];
    }

    /**
     * Generates a random artist name
     */
    private static String generateRandomArtist() {
        if (random.nextBoolean()) {
            // Generate a band name
            if (random.nextBoolean()) {
                return ARTIST_PREFIXES[random.nextInt(ARTIST_PREFIXES.length)] + " " +
                        LAST_NAMES[random.nextInt(LAST_NAMES.length)] + " " +
                        ARTIST_SUFFIXES[random.nextInt(ARTIST_SUFFIXES.length)];
            } else {
                return generateRandomName();
            }
        } else {
            // Generate a solo artist name
            if (random.nextBoolean()) {
                return ARTIST_PREFIXES[random.nextInt(ARTIST_PREFIXES.length)] + " " +
                        FIRST_NAMES[random.nextInt(FIRST_NAMES.length)];
            } else {
                return generateRandomName();
            }
        }
    }

    /**
     * Generates a random album name
     */
    private static String generateRandomAlbumName() {
        switch (random.nextInt(3)) {
            case 0:
                return ALBUM_PREFIXES[random.nextInt(ALBUM_PREFIXES.length)] + " " +
                        MUSIC_GENRES[random.nextInt(MUSIC_GENRES.length)];
            case 1:
                return MUSIC_NAME_PREFIXES[random.nextInt(MUSIC_NAME_PREFIXES.length)] + " " +
                        ALBUM_SUFFIXES[random.nextInt(ALBUM_SUFFIXES.length)];
            default:
                return ALBUM_PREFIXES[random.nextInt(ALBUM_PREFIXES.length)] + " " +
                        MUSIC_NAME_PREFIXES[random.nextInt(MUSIC_NAME_PREFIXES.length)];
        }
    }

    /**
     * Generates a random music name
     */
    private static String generateRandomMusicName() {
        switch (random.nextInt(3)) {
            case 0:
                return MUSIC_NAME_PREFIXES[random.nextInt(MUSIC_NAME_PREFIXES.length)] + " " +
                        MUSIC_NAME_SUFFIXES[random.nextInt(MUSIC_NAME_SUFFIXES.length)];
            case 1:
                return "The " + MUSIC_NAME_PREFIXES[random.nextInt(MUSIC_NAME_PREFIXES.length)];
            default:
                return MUSIC_NAME_PREFIXES[random.nextInt(MUSIC_NAME_PREFIXES.length)] + " of " +
                        MUSIC_NAME_PREFIXES[random.nextInt(MUSIC_NAME_PREFIXES.length)];
        }
    }

    /**
     * Generates random lyrics
     */
    private static List<String> generateRandomLyrics(boolean makeExplicit) {
        List<String> lyrics = new ArrayList<>();
        int verses = random.nextInt(3) + 2; // 2-4 verses

        for (int i = 0; i < verses; i++) {
            int lines = random.nextInt(4) + 3; // 3-6 lines per verse
            for (int j = 0; j < lines; j++) {
                StringBuilder line = new StringBuilder();
                int words = random.nextInt(6) + 4; // 4-9 words per line
                for (int k = 0; k < words; k++) {
                    if (makeExplicit && random.nextInt(10) == 0) { // 10% chance of explicit word if explicit
                        line.append(EXPLICIT_WORDS[random.nextInt(EXPLICIT_WORDS.length)]).append(" ");
                    } else {
                        if (k == 0 || random.nextBoolean()) {
                            line.append(MUSIC_NAME_PREFIXES[random.nextInt(MUSIC_NAME_PREFIXES.length)].toLowerCase()).append(" ");
                        } else {
                            line.append(MUSIC_NAME_SUFFIXES[random.nextInt(MUSIC_NAME_SUFFIXES.length)].toLowerCase()).append(" ");
                        }
                    }
                }
                lyrics.add(line.toString().trim());
            }
            if (i < verses - 1) lyrics.add(""); // Empty line between verses
        }

        return lyrics;
    }

    /**
     * Main method to populate the database
     */
    public static void main(Controller controller) {
        //Controller controller = new Controller();

        System.out.println("=== Starting Data Generation ===");

        // Generate 100 users with different plans
        System.out.println("Generating 100 users...");
        for (int i = 0; i < 100; i++) {
            String name = generateRandomName();
            String email = generateRandomEmail(name);
            String address = generateRandomAddress();

            // Distribute plans: 60% Free, 25% PremiumBase, 15% PremiumTop
            int planType = random.nextInt(100);
            User user;

            if (planType < 60) {
                user = new User(name, email, address, new PlanoFree());
            } else if (planType < 85) {
                user = new User(name, email, address, new PlanoPremiumBase());
            } else {
                user = new User(name, email, address, new PlanoPremiumTop());
            }

            controller.addUser(user);
            if ((i + 1) % 10 == 0) {
                System.out.println("Created " + (i + 1) + " users");
            }
        }

        // Generate 200 albums with random music
        System.out.println("\nGenerating 200 albums with music...");
        for (int i = 0; i < 200; i++) {
            String artist = generateRandomArtist();
            String albumName = generateRandomAlbumName();
            String genre = MUSIC_GENRES[random.nextInt(MUSIC_GENRES.length)];
            String label = RECORD_LABELS[random.nextInt(RECORD_LABELS.length)];
            int year = 1970 + random.nextInt(55); // Albums from 1970 to 2024

            Album album = new Album(albumName, artist, year, genre, 0, null);
            controller.addAlbuns(album);

            // Add 5-15 songs to each album
            int numSongs = 5 + random.nextInt(11);
            for (int j = 0; j < numSongs; j++) {
                String musicName = generateRandomMusicName();

                // 20% chance of an explicit song
                boolean isExplicit = random.nextInt(5) == 0;
                List<String> lyrics = generateRandomLyrics(isExplicit);
                List<String> notes = new ArrayList<>();

                // Add 1-3 notes
                int numNotes = 1 + random.nextInt(3);
                for (int k = 0; k < numNotes; k++) {
                    notes.add("Note " + (k + 1) + ": " + MUSIC_NAME_PREFIXES[random.nextInt(MUSIC_NAME_PREFIXES.length)]);
                }

                // Song duration between 2-6 minutes (in seconds)
                int duration = 3;

                // Random number of plays between 0 and 10000
                int plays = random.nextInt(10001);

                Music music = new Music(musicName, artist, label, lyrics, notes, genre, duration, plays, isExplicit);
                controller.addMusic(music);
                album.addMusic(music);
            }

            if ((i + 1) % 20 == 0) {
                System.out.println("Created " + (i + 1) + " albums");
            }
        }

        // Generate some random listens and playlists for users
        System.out.println("\nGenerating random listening activity and playlists...");
        List<User> users = controller.getUsersList();
        List<Music> allMusic = controller.getMusic();

        // Each user listens to some songs and potentially creates playlists
        for (User user : users) {
            // 70% of users will have some listening activity
            if (random.nextInt(10) < 7) {
                int listens = random.nextInt(50) + 1; // 1-50 listens per user

                for (int i = 0; i < listens; i++) {
                    Music randomMusic = allMusic.get(random.nextInt(allMusic.size()));
                    user.reproduzirMusica(randomMusic);
                    user.addToReproducoesMusica(randomMusic);
                    user.addReproducoesPorTempo(LocalDateTime.now().minusDays(random.nextInt(30)), 1);
                }
            }

            // Premium users have a chance to create playlists
            if (!user.getPlano().getNomePlano().equals("Free") && random.nextInt(10) < 7) {
                int numPlaylists = random.nextInt(3) + 1; // 1-3 playlists per premium user

                for (int i = 0; i < numPlaylists; i++) {
                    // Create a playlist with 5-15 random songs
                    List<Music> playlistMusic = new ArrayList<>();
                    int playlistSize = 5 + random.nextInt(11);
                    int totalDuration = 0;

                    for (int j = 0; j < playlistSize; j++) {
                        Music music = allMusic.get(random.nextInt(allMusic.size()));
                        playlistMusic.add(music);
                        totalDuration += music.getSeg();
                    }

                    String playlistName = "My " + MUSIC_GENRES[random.nextInt(MUSIC_GENRES.length)] + " Mix";
                    boolean isPublic = random.nextBoolean();

                    Playlist playlist = new Playlist(
                            playlistName,
                            playlistMusic,
                            MUSIC_GENRES[random.nextInt(MUSIC_GENRES.length)],
                            false,
                            user.getName(),
                            totalDuration,
                            isPublic
                    );

                    user.addPlaylist(playlist);
                }
            }
        }

        System.out.println("\n=== Data Generation Complete ===");
        System.out.println("Generated:");
        System.out.println("- " + controller.getUsersList().size() + " users");
        System.out.println("- " + controller.getAlbuns().size() + " albums");
        System.out.println("- " + controller.getMusic().size() + " songs");

        int totalPlaylists = controller.getUsersList().stream()
                .mapToInt(user -> user.getBiblioteca().size())
                .sum();
        System.out.println("- " + totalPlaylists + " playlists");

        int publicPlaylists = controller.verificarNumeroPlaylistsPublicas();
        System.out.println("- " + publicPlaylists + " public playlists");

        System.out.println("\nTo use this data, you can:");
        System.out.println("1. Create a Main.java file that uses this script");
        System.out.println("2. Add this code to initialize your application:");
        System.out.println("\n   public static void main(String[] args) {");
        System.out.println("       Controller controller = new Controller();");
        System.out.println("       DataGenerator.main(args); // This generates the data");
        System.out.println("       TextUI ui = new TextUI();");
        System.out.println("       ui.run(controller);");
        System.out.println("   }");
    }
}