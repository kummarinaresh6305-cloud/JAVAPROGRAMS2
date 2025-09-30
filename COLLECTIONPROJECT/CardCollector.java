package COLLECTIONPROJECT;
import java.util.*;
class Card {
    private String symbol;
    private int number;
    public Card(String symbol, int number) {
        this.symbol = symbol;
        this.number = number;
    }
    public String getSymbol() {
        return symbol;
    }
    public int getNumber() {
        return number;
    }
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Card)) return false;
        Card other = (Card) obj;
        return symbol.equals(other.symbol) && number == other.number;
    }
    public int hashCode() {
        return Objects.hash(symbol, number);
    }
    public String toString() {
        return symbol + " " + number;
    }
}
public class CardCollector {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Set<Card> cardSet = new LinkedHashSet<>();
        Set<String> uniqueSymbols = new HashSet<>();

        while (uniqueSymbols.size() < 4) {
            System.out.println("Enter a card:");
            String symbol = scanner.nextLine().trim();
            int number = Integer.parseInt(scanner.nextLine().trim());

            Card card = new Card(symbol, number);
            cardSet.add(card);
            uniqueSymbols.add(symbol);
        }
        System.out.println("Four symbols gathered in " + cardSet.size() + " cards.");
        System.out.println("Cards in Set are:");
        Map<String, Card> sortedCards = new TreeMap<>();
        for (Card card : cardSet) {
            sortedCards.putIfAbsent(card.getSymbol(), card);
        }
        for (Card card : sortedCards.values()) {
            System.out.println(card);
        }
    }
}