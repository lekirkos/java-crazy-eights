//A.M. : 4215

package crazyEights;

public class Card {

    private final int number;
    private final String color;

    public Card(int number, String color) {
        this.number = number;
        this.color = color;
    }

    public int getNumber() {
        return number;
    }

    public String getColor() {
        return color;
    }

    @Override
    public String toString() {
        return number + " of " + color;
    }
}
