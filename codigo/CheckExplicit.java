import java.util.List;

public class CheckExplicit {

    private static String[] words;

    public static boolean verificaLetra(List<String> letra)
    {
        List<String> letraMusica = letra.stream()
                .map(String::toLowerCase)
                .toList();


        for (String word : words) {
            for (String line : letraMusica) {
                if (line.contains(word)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void updateWords()
    {
        words = Parser.readFile("explicit.txt").stream().map(String::toLowerCase).toArray(String[]::new);
    }
}
