import java.lang.String;

public class Main {
    public static void main(String[] args) {
        Controller controller = new Controller();
        boolean dataLoaded = false;


        try {
            controller = SalvarData.LoadData();
            System.out.println("Dados Carregados com sucesso.");
            dataLoaded = true;

            CheckExplicit.updateWords();
            // Update counters if data exists
            controller.getMusic().stream().filter(m -> CheckExplicit.verificaLetra(m.getLyrics()))
                    .forEach(m -> m.setIsExplicit(true));
            if (!controller.getUsersList().isEmpty()) {
                controller.updateUserCounter();
                System.out.println("Número de Utilizadores: " + controller.getUsersList().size());
            }
            if(!controller.getAlbuns().isEmpty())
            {
                System.out.println("Número de Álbuns: " + controller.getAlbuns().size());
            }
        } catch (Exception e) {
            System.err.println("Ocorreu um erro: " + e.getMessage());
            e.printStackTrace();
            System.out.println("A iniciar aplicação sem dados...");
        }

        // Run the UI
        try {

             TextUI ui = new TextUI();

             //DataGenerator.main(controller);
             controller = ui.run(controller);
        }
        catch (Exception e) {
            System.err.println("Erro a correr a aplicação: " + e.getMessage());
            e.printStackTrace();
        }

        // Save data on exit
        try {
            System.out.println("Salvar dados...");
            SalvarData.SaveData(controller);
            System.out.println("Dados salvos com sucesso!.");
        }
        catch (Exception e) {
            System.err.println("Erro a salvar os dados: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("A falecer 🙁!");
    }
}
