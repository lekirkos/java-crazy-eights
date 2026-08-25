//A.M. : 4215

package crazyEights;

import java.util.ArrayList;
import java.util.List;

public class Hand {

    private final List<Card> cards;

    public Hand() {
        cards = new ArrayList<>();
    }

    public void addCard(Card card) {
        if (card != null) {
            cards.add(card);
        }
    }

    public Card getCard(int index) {
        if (index < 0 || index >= cards.size()) {
            return null;
        }

        return cards.get(index);
    }

    public Card removeCard(int index) {
        if (index < 0 || index >= cards.size()) {
            return null;
        }

        return cards.remove(index);
    }

    public int size() {
        return cards.size();
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }

    public boolean hasPlayableCard(Card topCard) {
        for (Card card : cards) {
            if (canPlay(card, topCard)) {
                return true;
            }
        }

        return false;
    }

    public boolean canPlay(Card card, Card topCard) {
        if (card == null || topCard == null) {
            return false;
        }

        return card.getNumber() == 8
                || card.getNumber() == topCard.getNumber()
                || card.getColor().equals(topCard.getColor());
    }

    public void printHand() {
        System.out.println("\nYour hand:");

        for (int i = 0; i < cards.size(); i++) {
            System.out.println((i + 1) + ". " + cards.get(i));
        }
    }
}
