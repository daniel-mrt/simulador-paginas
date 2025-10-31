import controller.MainController;
import view.MainGUI;

/**
 * Classe principal: Cria View e Controller.
 */
public class App {
    public static void main(String[] args) {
        MainGUI view = new MainGUI();
        new MainController(view);  // Conecta Controller à View
    }
}
