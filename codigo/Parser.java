import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;


public class Parser {

    public static List<String> readFile(String fileName) {
        List<String> lines;
        try {
            lines = Files.readAllLines(Paths.get(fileName), StandardCharsets.UTF_8);
        } catch (IOException exc) {
            System.out.println("Erro ao ler o ficheiro: " + exc);
            lines = new ArrayList<>();
        }
        return lines;
    }

}
