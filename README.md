\# Crazy Eights – Java Console Game



A console-based implementation of the \*\*Crazy Eights\*\* card game developed in Java.



The project was originally created as a university exercise and was later completed and adjusted so that the game can be played from the terminal.



\## Game Rules



The game is played between a human player and the computer.



\* Each player starts with 7 cards.

\* A card can be played if it matches the number or suit of the card on the table.

\* An 8 can be played on any card.

\* If the player cannot or does not want to play a card, they can draw from the deck.

\* The first player to get rid of all their cards wins.



\## Project Structure



\* `Card.java` — represents an individual playing card

\* `Pile.java` — creates, stores and shuffles the deck

\* `Hand.java` — manages the cards held by each player

\* `Player.java` — handles human and computer player behavior

\* `Table.java` — keeps track of the current card on the table

\* `Game.java` — contains the main game loop and turn logic

\* `CrazyEights.java` — application entry point



\## Concepts Demonstrated



\* Object-Oriented Programming

\* Classes and objects

\* Encapsulation

\* Collections

\* Randomization

\* User input

\* Game-loop logic

\* Interaction between multiple objects



\## Compile and Run



From the `src` directory:



```bash

javac crazyEights/\*.java

java crazyEights.CrazyEights

```



The game will start in the terminal and display the player's hand. Select a card by entering its corresponding number, or enter `0` to draw a card.



