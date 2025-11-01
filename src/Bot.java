
public class Bot extends Player {
    public Bot(String name) {
        super(name);
    }

    public boolean shouldDraw() {
        return getScore() < 17;
    }
}
