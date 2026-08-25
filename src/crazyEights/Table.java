//A.M. : 4215

package crazyEights;

public class Table {

    private Card topCard;

    public Table(Pile pile) {
        topCard = pile.drawCard();

        while (topCard != null && topCard.getNumber() == 8) {
            topCard = pile.drawCard();
        }
    }

    public Card getTopCard() {
        return topCard;
    }

    public void playCard(Card card) {
        if (card != null) {
            topCard = card;
        }
    }

    public void printTopCard() {
        System.out.println("\nTop card: " + topCard);
    }
}
