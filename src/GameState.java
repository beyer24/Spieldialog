public class GameState {

    private int gold = 0;
    private int mut = 0;
    private boolean geheimweg = false;

    public void addGold(int amount) {
        gold += amount;
    }

    public void addMut(int amount) {
        mut += amount;
    }

    public int getGold() {
        return gold;
    }

    public int getMut() {
        return mut;
    }

    public boolean hasGeheimweg() {
        return geheimweg;
    }

    public void setGeheimweg(boolean geheimweg) {
        this.geheimweg = geheimweg;
    }
}

