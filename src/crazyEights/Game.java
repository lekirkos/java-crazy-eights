//A.M. : 4215

package crazyEights;

public class Game {

    private final Pile pile;
    private final Table table;
    private final Player human;
    private final Player computer;

    public Game() {
        pile = new Pile();
        table = new Table(pile);

        human = new Player("Player", false);
        computer = new Player("Computer", true);

        human.drawCards(pile, 7);
        computer.drawCards(pile, 7);
    }

    public void start() {

        System.out.println("=== CRAZY EIGHTS ===");
        System.out.println("Match the top card by number or suit.");
        System.out.println("An 8 can be played on any card.");
        System.out.println("First player with no cards wins.");

        while (true) {

            if (playTurn(human)) {
                System.out.println("\n" + human.getName() + " wins!");
                break;
            }

            if (playTurn(computer)) {
                System.out.println("\n" + computer.getName() + " wins!");
                break;
            }

            if (pile.isEmpty()) {
                System.out.println("\nThe deck is empty.");
                System.out.println("Game over.");
                break;
            }
        }
    }

    private boolean playTurn(Player player) {

        System.out.println("\n--------------------");
        System.out.println(player.getName() + "'s turn");
        table.printTopCard();

        Card selectedCard = player.selectCard(table.getTopCard());

        if (selectedCard != null) {

            table.playCard(selectedCard);

        } else {

            Card drawnCard = pile.drawCard();

            if (drawnCard == null) {
                return player.isDone();
            }

            player.getHand().addCard(drawnCard);

            if (player == human) {
                System.out.println("You drew: " + drawnCard);
            } else {
                System.out.println("Computer draws a card.");
            }

            if (player.getHand().canPlay(drawnCard, table.getTopCard())) {

                if (player == computer) {
                    Card cardToPlay =
                            player.getHand().removeCard(
                                    player.getHand().size() - 1
                            );

                    table.playCard(cardToPlay);

                    System.out.println(
                            "Computer immediately played " + cardToPlay
                    );
                } else {
                    System.out.println(
                            "The card you drew can be played on your next turn."
                    );
                }
            }
        }

        return player.isDone();
    }
}
