import java.util.ArrayList;
import java.util.List;

public class DialogNode {

    private String text;
    private List<DialogOption> options = new ArrayList<>();

    public DialogNode(String text) {
        this.text = text;
    }

    public void addOption(DialogOption option) {
        options.add(option);
    }

    public String getText() {
        return text;
    }

    public List<DialogOption> getOptions() {
        return options;
    }
}

