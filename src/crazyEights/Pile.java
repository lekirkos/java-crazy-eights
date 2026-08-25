//A.M. : 4215

package crazyEights;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pile {

    private final List<Card> deck;

    public Pile() {
        deck = new ArrayList<>();
        fill();
        shuffle();
    }

    private void fill() {
        String[] colors = {"Hearts", "Diamonds", "Clubs", "Spades"};

        for (String color : colors) {
            for (int number = 1; number <= 13; number++) {
                deck.add(new Card(number, color));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(deck);
    }

    public Card drawCard() {
        if (deck.isEmpty()) {
            return null;
        }

        return deck.remove(deck.size() - 1);
    }

    public int size() {
        return deck.size();
    }

    public boolean isEmpty() {
        return deck.isEmpty();
    }
}
