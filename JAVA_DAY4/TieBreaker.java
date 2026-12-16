import java.util.Arrays;
import java.util.Comparator;

public class TieBreaker {

    public static void rankPlayers(String[] players, int[] scores) {

        if (players.length != scores.length) {
            throw new IllegalArgumentException("Array lengths must match");
        }

        Integer[] indexes = new Integer[players.length];

        for (int i = 0; i < indexes.length; i++) {
            indexes[i] = i;
        }

        Arrays.sort(indexes,
            Comparator.<Integer>comparingInt(i -> scores[i])
            .reversed()
            .thenComparing((i, j) ->
                players[i].compareToIgnoreCase(players[j])
            )
        );

        String[] sorted = new String[players.length];

        for (int i = 0; i < indexes.length; i++) {
            sorted[i] = players[indexes[i]];
        }

        System.arraycopy(sorted, 0, players, 0, players.length);
    }

    public static void main(String[] args) {

        String[] players = {"Bharath", "Arun", "David", "Charlie"};
        int[] scores = {90, 95, 90, 85};

        rankPlayers(players, scores);

        System.out.println(Arrays.toString(players));
    }
}