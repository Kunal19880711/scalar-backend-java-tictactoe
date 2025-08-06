package tictactoe.validations.gameValidations;

import tictactoe.exceptions.UniqueSymbolException;
import tictactoe.models.Player;

import java.util.*;
import java.util.stream.Collectors;

public class UniqueValidations {
    public static void validate(List<Player> players) {
        // Using a Set to track unique symbols
        Set<Character> uniqueSymbols = players.stream()
                .map(player -> player.getSymbol().getCharacter())
                .collect(Collectors.groupingBy(character -> character, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toSet());

        // If there are any symbols that appear more than once, throw an exception
        if (!uniqueSymbols.isEmpty()) {
            throw new UniqueSymbolException("Duplicate symbols found: " + uniqueSymbols);
        }
    }
}
