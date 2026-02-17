import java.util.function.Predicate;

public class DialogOption {

    private String text;
    private DialogNode nextNode;
    private Runnable consequence;
    private Predicate<GameState> condition;

    public DialogOption(String text, DialogNode nextNode,
                        Runnable consequence,
                        Predicate<GameState> condition) {
        this.text = text;
        this.nextNode = nextNode;
        this.consequence = consequence;
        this.condition = condition;
    }

    public boolean isAvailable(GameState state) {
        return condition == null || condition.test(state);
    }

    public void apply() {
        if (consequence != null) {
            consequence.run();
        }
    }

    public String getText() {
        return text;
    }

    public DialogNode getNextNode() {
        return nextNode;
    }
}
