public class Main {

    public static void main(String[] args) {

        GameState state = new GameState();

        // Dialogknoten
        DialogNode start = new DialogNode(
                "Du triffst einen Wanderer an einer Kreuzung.");

        DialogNode wald = new DialogNode(
                "Im Wald findest du eine alte Truhe.");

        DialogNode dorf = new DialogNode(
                "Im Dorf triffst du einen Händler.");

        DialogNode geheim = new DialogNode(
                "Du nutzt den Geheimweg und entkommst unbemerkt.");

        DialogNode ende = new DialogNode(
                "Dein Abenteuer endet hier.");

        // Optionen Start
        start.addOption(new DialogOption(
                "Gehe nach links (Wald)",
                wald,
                () -> state.addMut(5),
                null
        ));

        start.addOption(new DialogOption(
                "Gehe nach rechts (Dorf)",
                dorf,
                () -> state.addGold(10),
                null
        ));

        // Waldoptionen
        wald.addOption(new DialogOption(
                "Öffne die Truhe",
                geheim,
                () -> {
                    state.setGeheimweg(true);
                    state.addGold(20);
                },
                null
        ));

        wald.addOption(new DialogOption(
                "Verlasse den Wald",
                ende,
                null,
                null
        ));

        // Dorfoptionen
        dorf.addOption(new DialogOption(
                "Kaufe eine Karte (5 Gold)",
                geheim,
                () -> state.addGold(-5),
                s -> s.getGold() >= 5
        ));

        dorf.addOption(new DialogOption(
                "Verlasse das Dorf",
                ende,
                null,
                null
        ));

        // Geheimweg
        geheim.addOption(new DialogOption(
                "Weitergehen",
                ende,
                () -> state.addMut(10),
                null
        ));

        // Spiel starten
        DialogManager manager = new DialogManager(start, state);
        manager.start();
    }
}
