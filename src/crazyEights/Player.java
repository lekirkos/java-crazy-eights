//A.M. : 4215

package crazyEights;

import java.util.Random;
import java.util.Scanner;

public class Player {

    private final String name;
    private final Hand hand;
    private final boolean computer;

    private static final Scanner input = new Scanner(System.in);
    private static final Random random = new Random();

    public Player(String name, boolean computer) {
        this.name = name;
        this.computer = computer;
        this.hand = new Hand();
    }

    public String getName() {
        return name;
    }

    public Hand getHand() {
        return hand;
    }

    public void drawCard(Pile pile) {
        Card card = pile.drawCard();

        if (card != null) {
            hand.addCard(card);
        }
    }

    public void drawCards(Pile pile, int amount) {
        for (int i = 0; i < amount; i++) {
            drawCard(pile);
        }
    }

    public boolean isDone() {
        return hand.isEmpty();
    }

    public Card selectCard(Card topCard) {
        if (computer) {
            return computerSelectCard(topCard);
        }

        return humanSelectCard(topCard);
    }

    private Card humanSelectCard(Card topCard) {

        while (true) {
            hand.printHand();

            System.out.println("\nTop card: " + topCard);
            System.out.print(
                    name + ", select a card number or enter 0 to draw: "
            );

            if (!input.hasNextInt()) {
                input.next();
                System.out.println("Invalid card number.");
                continue;
            }

            int choice = input.nextInt();

            if (choice == 0) {
                return null;
            }

            int index = choice - 1;
            Card card = hand.getCard(index);

            if (card == null) {
                System.out.println("Invalid card number.");
                continue;
            }

            if (!hand.canPlay(card, topCard)) {
                System.out.println("You cannot play that card.");
                continue;
            }

            return hand.removeCard(index);
        }
    }

    private Card computerSelectCard(Card topCard) {

        for (int i = 0; i < hand.size(); i++) {

            Card card = hand.getCard(i);

            if (hand.canPlay(card, topCard)) {
                Card selectedCard = hand.removeCard(i);

                System.out.println(
                        name + " played " + selectedCard
                );

                return selectedCard;
            }
        }

        return null;
    }

    @Override
    public String toString() {
        return name;
    }
}
