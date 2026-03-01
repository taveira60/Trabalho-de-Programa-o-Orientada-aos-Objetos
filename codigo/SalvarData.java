import java.io.*;
import java.nio.channels.FileLock;

public class SalvarData {
    public static final String FILE_PATH = "spotifum_data.ser";

    public static void SaveData(Controller c){
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))){
            oos.writeObject(c);

        }catch (IOException e){
            System.err.println("Erro ao salvar os dados: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static Controller LoadData(){
        File file = new File(FILE_PATH);
        if(!file.exists()){

            return new Controller();
        }

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))){
            Controller c =(Controller) ois.readObject();
            return c;
        }catch (IOException|ClassNotFoundException e){
            System.err.println("Erro ao carregar os dados: " + e.getMessage());
            e.printStackTrace();
            return new Controller();
        }
    }

}
