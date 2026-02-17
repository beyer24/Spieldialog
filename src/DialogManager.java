import java.util.List;
import java.util.Scanner;

public class DialogManager {

    private DialogNode currentNode;
    private GameState gameState;
    private Scanner scanner = new Scanner(System.in);

    public DialogManager(DialogNode startNode, GameState gameState) {
        this.currentNode = startNode;
        this.gameState = gameState;
    }

    public void start() {
        while (currentNode != null) {
            System.out.println("\n" + currentNode.getText());

            List<DialogOption> options = currentNode.getOptions();
            int index = 1;

            for (DialogOption option : options) {
                if (option.isAvailable(gameState)) {
                    System.out.println(index + ") " + option.getText());
                }
                index++;
            }

            System.out.print("> ");
            int choice = scanner.nextInt() - 1;

            DialogOption selected = options.get(choice);

            if (!selected.isAvailable(gameState)) {
                System.out.println("Diese Option ist nicht verfügbar!");
                continue;
            }

            selected.apply();
            currentNode = selected.getNextNode();
        }

        System.out.println("\n=== Spiel beendet ===");
        System.out.println("Gold: " + gameState.getGold());
        System.out.println("Mut: " + gameState.getMut());
    }
}

