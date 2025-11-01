
public class Card {
    private int value;
    private String name;

    public Card(int value) {
        this.value = value;
        this.name = String.valueOf(value);
    }

    public int getValue() {
        return value;
    }

    public String getName() {
        return name;
    }
}
