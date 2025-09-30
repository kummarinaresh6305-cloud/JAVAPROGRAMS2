package COLLECTIONPROJECT;
import java.util.*;

class CardS {
    private String symbol;
    private int number;

    public CardS(String symbol, int number) {
        this.symbol = symbol;
        this.number = number;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getNumber() {
        return number;
    }

    public String toString() {
        return symbol + " " + number;
    }
}

public class CardGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, List<CardS>> cardMap = new TreeMap<>();

        System.out.println("Enter Number of Cards:");
        int n = Integer.parseInt(scanner.nextLine().trim());

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter card " + i + ":");
            String symbol = scanner.nextLine().trim();
            int number = Integer.parseInt(scanner.nextLine().trim());

            CardS card = new CardS(symbol, number);
            cardMap.computeIfAbsent(symbol, k -> new ArrayList<>()).add(card);
        }

        System.out.println("Distinct Symbols are:");
        for (String symbol : cardMap.keySet()) {
            System.out.print(symbol + " ");
        }
        System.out.println();

        for (String symbol : cardMap.keySet()) {
            List<CardS> cards = cardMap.get(symbol);
            System.out.println("Cards in Symbol " + symbol + ":");
            int sum = 0;
            for (CardS card : cards) {
                System.out.println(card);
                sum += card.getNumber();
            }
            System.out.println("Number of cards: " + cards.size());
            System.out.println("Sum of Numbers: " + sum);
        }
    }
}